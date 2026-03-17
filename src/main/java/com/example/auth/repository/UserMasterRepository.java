package com.example.auth.repository;

import com.example.auth.entity.UserMaster;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface UserMasterRepository extends JpaRepository<UserMaster, String> {
    Optional<UserMaster> findByUserId(String userId);
    Optional<UserMaster> findByUsername(String username);
    boolean existsByUsername(String username);
    boolean existsByUserId(String userId);
}
