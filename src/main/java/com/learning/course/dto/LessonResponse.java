package com.learning.course.dto;

import com.learning.common.domain.VideoData;
import com.learning.common.constants.CourseEnums.ContentType;
import com.learning.common.constants.CourseEnums.Status;
import lombok.Data;

@Data
public class LessonResponse {
    private Integer id;
    private Integer sectionId;
    private Integer courseId;
    private String title;
    private Integer quizId;
    private ContentType contentType;
    private VideoData videoData;
    private Integer durationSeconds;
    private Status status;
    private Boolean isPreview;
    private Boolean isActive;
}
