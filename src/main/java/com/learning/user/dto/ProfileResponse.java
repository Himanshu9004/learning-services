package com.learning.user.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class ProfileResponse {
    private Integer userId;
    private String firstName;
    private String lastName;
    private String displayName;
    private String profilePic;
    private String bio;
    private String params;
    private String city;
    private String state;
    private String country;
    private LocalDateTime updatedAt;
}

