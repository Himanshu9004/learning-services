package com.learning.assignment.dto;

import java.time.LocalDateTime;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class ContentSubmissionDto {

    private Integer id; // Changed from Long to Integer
    private Integer enrollmentId; // Changed from Long to Integer
    private Integer learnerId; // Changed from Long to Integer
    private String contentType;
    private String referenceId;
    private String submissionUrl;
    private Double quizScore;
    private Double percentage;
    private LocalDateTime startedAt;
    private LocalDateTime submittedAt;
    private Integer timeTakenSeconds;
    private String status;
}
