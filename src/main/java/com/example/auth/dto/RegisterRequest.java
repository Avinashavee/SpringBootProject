package com.example.auth.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class RegisterRequest {
    private String userId;
    private String username;
    private String password;
    @JsonProperty("mNumber")
    private Long mobileNumber;
    private String email;
}
