package com.learning.assignment.dto;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class QuizResponseDto {

    private Integer id;
    private Integer submissionId;
    private Integer questionId;
    private String selectedOption;
    private String textAnswer;
    private String instructorFeedback;
    private Boolean isCorrect;
    private Double marksAwarded;

}
