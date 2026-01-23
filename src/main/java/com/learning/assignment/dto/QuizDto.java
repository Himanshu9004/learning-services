package com.learning.assignment.dto;

import java.time.LocalDateTime;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class QuizDto {

    private Integer id;
    private String instructorId;
    private String title;
    private String description;
    private Integer timeLimitMinutes;
    private Integer passingPercentage;
    private Integer maxAttempts;
    private Boolean isShuffleQuestions;
    private Boolean showAnswersAfterSubmit;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

}
