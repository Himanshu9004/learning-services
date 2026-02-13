package com.learning.configure.dto;

import lombok.Data;

@Data
public class CategoryRequest {
    private Integer businessId;
    private String name;
    private String label;
    private String imageUrl;
    private String description;
    private String lang;
    private Boolean isActive;
    private Integer displayOrder;
    private String region;
    private String type;
}
