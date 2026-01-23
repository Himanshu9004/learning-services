package com.learning.user.dto;

import lombok.Data;

@Data
public class InstructorPriceRequest {
    private String userId;
    private Integer subCategoryId;
    private Double hourlyRate;
    private String currency;
    private Integer experienceYears;
    private String description;
    private Boolean isActive;
    private String region; // Added new field for region
}
