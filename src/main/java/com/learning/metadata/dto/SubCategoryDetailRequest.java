package com.learning.configure.dto;

import lombok.Data;

@Data
public class SubCategoryDetailRequest {
    private Integer subCategoryId;
    private String name;
    private String label;
    private String description;
    private String params; // JSON string
    private Boolean isActive;
    private String region;
}
