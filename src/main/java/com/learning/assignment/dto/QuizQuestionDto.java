package com.learning.assignment.dto;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class QuizQuestionDto {

    private Integer id;
    private Integer quizId;
    private Integer questionId;
    private Integer marks;
    private Integer sortOrder;

}
