package com.example.auth.dto;

import lombok.Data;

@Data
public class LoginRequest {
    private String username;
    private String password;
    private String mid;
    private String macAddress;
    private String os;
}
