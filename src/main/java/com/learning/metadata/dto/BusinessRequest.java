package com.learning.configure.dto;

import lombok.Data;

@Data
public class BusinessRequest {
    private String name;
    private String label;
    private String imageUrl;
    private String description;
    private Boolean isActive;
    private String lang;
    private String region;
    private String type;
}
