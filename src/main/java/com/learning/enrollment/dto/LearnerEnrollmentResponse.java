package com.learning.enrollment.dto;

import com.learning.enrollment.entity.LearnerEnrollmentEntity.EnrollmentType;
import com.learning.enrollment.entity.LearnerEnrollmentEntity.LearningMode;
import com.learning.enrollment.entity.LearnerEnrollmentEntity.EnrollmentStatus;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class LearnerEnrollmentResponse {
    private Integer id; // Changed from Long to Integer
    private Integer learnerId; // Changed from Long to Integer
    private EnrollmentType enrollmentType;
    private Integer courseId; // Changed from Long to Integer
    private Integer batchId; // Changed from Long to Integer
    private String instructorId;
    private LearningMode learningMode;
    private LocalDateTime enrolledAt;
    private Double completionPercentage;
    private LocalDateTime startDate;
    private LocalDateTime expiryDate;
    private EnrollmentStatus status;
    private Integer totalHoursAllocated;
    private Double hoursConsumed;
    private LocalDateTime lastAccessedAt;
}
