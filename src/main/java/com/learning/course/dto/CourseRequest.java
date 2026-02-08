package com.learning.course.dto;

import com.learning.common.constants.CourseEnums.DifficultyLevel;
import com.learning.common.domain.VideoData;
import java.util.List;
import lombok.Data;

@Data
public class CourseRequest {
    private Integer businessId;
    private Integer categoryId;
    private Integer subCategoryId;
    private String instructorId;
    private String title;
    private String subtitle;
    private String description;
    private String lang;
    private DifficultyLevel difficultyLevel;
    private VideoData trailerVideo;
    private VideoData fullVideo;
    private String documentUrl;
    private Integer quizId;
    private Double price;
    private Double discountPrice;
    private Boolean isFree;
    private List<String> requirements;
    private List<String> learningOutcomes;
    private Integer totalDurationMinutes;
}
