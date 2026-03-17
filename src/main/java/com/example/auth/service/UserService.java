package com.example.auth.service;

import com.example.auth.dto.*;
import com.example.auth.entity.*;
import com.example.auth.repository.*;
import com.example.auth.util.OtpUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.ZonedDateTime;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserMasterRepository userMasterRepository;
    private final MasterFieldsRepository masterFieldsRepository;
    private final UserSessionRepository userSessionRepository;
    private final KjpdfAnnotationRepository kjpdfAnnotationRepository;
    private final AnnotationTransactionRepository annotationTransactionRepository;
    private final OtpUtil otpUtil;
    private final BCryptPasswordEncoder passwordEncoder;
    private final EmailOtpService emailOtpService;

    @Transactional
    public ApiResponse registerUser(RegisterRequest request) {
        if (userMasterRepository.existsByUsername(request.getUsername()) || 
            userMasterRepository.existsByUserId(request.getUserId())) {
            return new ApiResponse(false, "Username or User ID already exists");
        }

        UserMaster user = new UserMaster();
        user.setUserId(request.getUserId());
        user.setUsername(request.getUsername());
        user.setPassword(passwordEncoder.encode(request.getPassword())); // BCrypt Hashing
        user.setMobileNumber(request.getMobileNumber());
        user.setEmail(request.getEmail());

        userMasterRepository.save(user);
        return new ApiResponse(true, "User registered successfully");
    }

    @Transactional
    public LoginResponse loginUser(LoginRequest request) {
        // The frontend sends the user's ID inside the "username" JSON field.
        Optional<UserMaster> userOpt = userMasterRepository.findByUserId(request.getUsername());

        // Validate Credentials
        if (userOpt.isPresent() && passwordEncoder.matches(request.getPassword(), userOpt.get().getPassword())) {
            UserMaster user = userOpt.get();
            
            // Handle Device Registration (master_fields)
            MasterFields device = masterFieldsRepository.findById(request.getMid())
                .orElseGet(() -> {
                    MasterFields newDevice = new MasterFields();
                    newDevice.setMid(request.getMid());
                    newDevice.setMacAddress(request.getMacAddress());
                    newDevice.setOs(request.getOs());
                    newDevice.setInstallationDate(LocalDate.now());
                    return masterFieldsRepository.save(newDevice);
                });

            // Handle Session & OTP (users table)
            String otp = otpUtil.generateOtp();
            System.out.println("Generated OTP for " + user.getUsername() + " on device " + device.getMid() + ": " + otp);
            
            // Send OTP to user's email asynchronously
            if (user.getEmail() != null && !user.getEmail().isEmpty()) {
                emailOtpService.shareOtpToUser(user.getEmail(), otp);
            } else {
                System.out.println("User does not have an email registered. Skipping email OTP.");
            }

            UserSession session = userSessionRepository.findByUserAndDevice(user, device)
                .orElse(new UserSession());
            
            session.setUser(user);
            session.setDevice(device);
            session.setOtp(otp);
            session.setCreatedAt(ZonedDateTime.now());
            userSessionRepository.save(session);

            return new LoginResponse(true, "Login successful. OTP generated", user.getUsername(), otp);
        }

        return new LoginResponse(false, "Invalid username or password", null, null);
    }

    @Transactional
    public ApiResponse syncAnnotations(SyncRequest request) {
        // Find user by userId (preferred) or username
        UserMaster user = userMasterRepository.findByUserId(request.getUsername())
                .or(() -> userMasterRepository.findByUsername(request.getUsername()))
                .orElseThrow(() -> new RuntimeException("User not found: " + request.getUsername()));

        // 1. Create or Update the Annotation Header (KjpdfAnnotation)
        KjpdfAnnotation header = kjpdfAnnotationRepository.findById(request.getAnnotationId())
                .orElseGet(() -> {
                    KjpdfAnnotation newHeader = new KjpdfAnnotation();
                    newHeader.setAnnotationId(request.getAnnotationId());
                    newHeader.setUser(user);
                    newHeader.setSdmsFileName(request.getFileName());
                    return kjpdfAnnotationRepository.save(newHeader);
                });

        // 2. Clear existing transactions for this header to avoid duplicates (Replace-All strategy for sync)
        annotationTransactionRepository.deleteByAnnotation(header);

        // 3. Save individual annotation transactions
        if (request.getAnnotations() != null) {
            for (SyncRequest.AnnotationDto dto : request.getAnnotations()) {
                AnnotationTransaction tx = new AnnotationTransaction();
                tx.setAnnotationUuid(dto.getId());
                tx.setAnnotation(header);
                tx.setPageNumber(dto.getPageNumber());
                tx.setX(dto.getX());
                tx.setY(dto.getY());
                tx.setX1(dto.getX1());
                tx.setY1(dto.getY1());
                tx.setX2(dto.getX2());
                tx.setY2(dto.getY2());
                tx.setWidth(dto.getWidth());
                tx.setHeight(dto.getHeight());
                tx.setColor(dto.getColor());
                tx.setType(dto.getType());
                tx.setStrokeWidth(dto.getStrokeWidth());
                tx.setComment(dto.getComment());
                tx.setPoints(dto.getPoints());
                tx.setContent(dto.getContent());
                annotationTransactionRepository.save(tx);
            }
        }

        return new ApiResponse(true, "Annotations synced successfully for " + request.getFileName());
    }

    @Transactional(readOnly = true)
    public java.util.List<SyncRequest.AnnotationDto> fetchAnnotations(String annotationId) {
        KjpdfAnnotation header = kjpdfAnnotationRepository.findById(annotationId)
                .orElseThrow(() -> new RuntimeException("Annotation header not found: " + annotationId));

        java.util.List<AnnotationTransaction> transactions = annotationTransactionRepository.findByAnnotation(header);

        return transactions.stream().map(tx -> {
            SyncRequest.AnnotationDto dto = new SyncRequest.AnnotationDto();
            dto.setId(tx.getAnnotationUuid());
            dto.setPageNumber(tx.getPageNumber());
            dto.setX(tx.getX());
            dto.setY(tx.getY());
            dto.setX1(tx.getX1());
            dto.setY1(tx.getY1());
            dto.setX2(tx.getX2());
            dto.setY2(tx.getY2());
            dto.setWidth(tx.getWidth());
            dto.setHeight(tx.getHeight());
            dto.setColor(tx.getColor());
            dto.setType(tx.getType());
            dto.setStrokeWidth(tx.getStrokeWidth());
            dto.setComment(tx.getComment());
            dto.setPoints(tx.getPoints());
            dto.setContent(tx.getContent());
            return dto;
        }).collect(java.util.stream.Collectors.toList());
    }
}
