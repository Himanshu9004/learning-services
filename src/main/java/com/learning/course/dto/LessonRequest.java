package com.learning.course.dto;

import com.learning.common.domain.VideoData;
import com.learning.common.constants.CourseEnums.ContentType;
import lombok.Data;

@Data
public class LessonRequest {
    private Integer courseId;
    private Integer sectionId;
    private Integer quizId;
    private String title;
    private ContentType contentType;
    private VideoData fullVideo;
    private Integer durationSeconds;
}
