package com.learning.common.domain.course;

import lombok.Data;

@Data
public class CurriculumItem {
    private String id;
    private String title;
    private String description;
    private String type; // e.g., "video", "quiz", "assignment"
    private String resourceUrl;
    private int order;
}

