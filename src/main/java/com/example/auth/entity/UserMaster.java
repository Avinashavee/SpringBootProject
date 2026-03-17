package com.example.auth.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "user_master")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserMaster {

    @Id
    @Column(name = "user_id", length = 50)
    private String userId;

    @Column(unique = true, nullable = false, length = 50)
    private String username;

    @Column(nullable = false, length = 255)
    private String password;

    @Column(name = "m_number")
    private Long mobileNumber;

    @Column(unique = true, nullable = false, length = 100)
    private String email;
}
