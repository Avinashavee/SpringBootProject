package com.example.auth.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

@Service
public class EmailOtpService {

    @Autowired
    private JavaMailSender mailSender;

    @Async
    public void shareOtpToUser(String userEmailAddress, String generatedOtp) {
        SimpleMailMessage message = new SimpleMailMessage();
        
        message.setTo(userEmailAddress);
        message.setSubject("Your Secure Login OTP");
        message.setText("Hello,\n\nYour secure login OTP is: " + generatedOtp + 
                        "\n\nPlease do not share this with anyone.\n\nThank you!");

        mailSender.send(message); 
    }
}
