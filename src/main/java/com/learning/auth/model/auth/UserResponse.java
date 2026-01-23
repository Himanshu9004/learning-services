package com.learning.auth.model.auth;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class UserResponse {
    private String userId;
    private String mobile;
    private String email;
    private LocalDateTime lastLoginAt;
}
