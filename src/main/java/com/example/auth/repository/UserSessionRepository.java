package com.example.auth.repository;

import com.example.auth.entity.UserSession;
import com.example.auth.entity.UserMaster;
import com.example.auth.entity.MasterFields;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface UserSessionRepository extends JpaRepository<UserSession, Long> {
    Optional<UserSession> findByUserAndDevice(UserMaster user, MasterFields device);
}
