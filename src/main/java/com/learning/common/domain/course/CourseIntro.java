package com.learning.common.domain.course;

import lombok.Data;
import java.util.List;

@Data
public class CourseIntro {
    private String thumbnail; // URL to thumbnail image
    private String shortVideoUrl; // URL to short intro video
    private List<String> tags; // e.g., "new", "free", "incoming"
}

