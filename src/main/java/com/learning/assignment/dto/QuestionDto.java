package com.learning.assignment.dto;

import java.time.LocalDateTime;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class QuestionDto {

    private Integer id;
    private String instructorId;
    private Integer subCategoryId;
    private String difficultyLevel;
    private String topicTag;
    private String questionType;
    private String questionText;
    private String questionImageUrl;
    private String options;
    private String explanationText;
    private Integer defaultMarks;
    private String status;
    private LocalDateTime approvedAt;
    private String approvedBy;
    private String approvalRemark;
    private LocalDateTime createdAt;

}
