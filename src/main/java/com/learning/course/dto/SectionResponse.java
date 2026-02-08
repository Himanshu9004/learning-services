package com.learning.course.dto;

import com.learning.common.constants.CourseEnums.Status;
import lombok.Data;

@Data
public class SectionResponse {
    private Integer id;
    private Integer courseId;
    private String title;
    private Integer quizId;
    private String description;
    private Integer sortOrder;
    private Status status;
    private Boolean isActive;
}
