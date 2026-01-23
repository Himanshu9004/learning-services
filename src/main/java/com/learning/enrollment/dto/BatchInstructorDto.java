package com.learning.enrollment.dto;

import lombok.Data;

@Data
public class BatchInstructorDto {
    private Integer id; // Changed from Long to Integer
    private Integer batchId; // Changed from Long to Integer
    private String instructorId;
    private String role;
    private Boolean isVisible;
}
