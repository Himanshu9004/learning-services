package com.learning.auth.model.auth;

import lombok.Data;
import org.springframework.security.core.GrantedAuthority;

import java.util.List;

@Data
public class AuthData {
    private String userId;
    private String phoneNumber;
    private String username;
    private boolean whatsAppEnabled;
    private String email;
    private String userType;
    private List<GrantedAuthority> authorities;
}
