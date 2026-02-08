package com.learning.course.dto;

import com.learning.common.constants.CourseEnums.DifficultyLevel;
import com.learning.common.constants.CourseEnums.Status;
import lombok.Data;

import java.sql.Timestamp;
import java.time.ZonedDateTime;
import java.util.List;

@Data
public class CourseResponse {
    private Integer id;
    private Integer businessId;
    private Integer categoryId;
    private Integer subCategoryId;
    private String instructorId;
    private String title;
    private String subtitle;
    private String description;
    private String language;
    private Integer quizId;
    private DifficultyLevel difficultyLevel;
    private String thumbnailUrl;
    private String trailerVideoUrl;
    private Double price;
    private Double discountPrice;
    private String currency;
    private Boolean isFree;
    private List<String> requirements;
    private List<String> learningOutcomes;
    private Status status;
    private Timestamp approvedAt;
    private Long approvedBy;
    private String approvalRemark;
    private Integer totalDurationMinutes;
}
