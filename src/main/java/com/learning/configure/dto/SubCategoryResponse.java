package com.learning.configure.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class SubCategoryResponse {
    private Integer id;
    private Integer businessId;
    private Integer categoryId;
    private String name;
    private String label;
    private String imageUrl;
    private String description;
    private String lang;
    private Boolean isActive;
    private Integer displayOrder;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private String region;
}
