package com.learning.course.dto;

import com.learning.common.domain.VideoData;
import lombok.Data;

@Data
public class SectionRequest {
    private Integer courseId;
    private Integer quizId;
    private String title;
    private String description;
    private VideoData fullVideo;
    private String documentUrl;
    private String contentText;
    private Integer durationSeconds;
}
