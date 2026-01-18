package com.learning.configure.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class BusinessResponse {
    private Integer id;
    private String name;
    private String label;
    private String imageUrl;
    private String description;
    private Boolean isActive;
    private String lang;
    private String region;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}

