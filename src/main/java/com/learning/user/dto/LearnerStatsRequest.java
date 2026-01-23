package com.learning.user.dto;

import lombok.Data;

@Data
public class LearnerStatsRequest {
    private Integer learnerId; // Changed from Long to Integer
    private String statsData;
    private String additionalInfo;
}
