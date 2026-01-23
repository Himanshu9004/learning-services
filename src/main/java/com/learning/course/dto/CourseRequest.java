package com.learning.course.dto;

import com.learning.common.constants.CourseEnums.DifficultyLevel;
import com.learning.common.constants.CourseEnums.Status;
import lombok.Data;

import java.util.List;

@Data
public class CourseRequest {
    private Integer businessId;
    private Integer categoryId;
    private Integer subCategoryId;
    private Integer instructorId;
    private String title;
    private String subtitle;
    private String description;
    private String language;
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
    private String approvedAt;
    private Long approvedBy;
    private String approvalRemark;
    private Integer totalDurationMinutes;
}
