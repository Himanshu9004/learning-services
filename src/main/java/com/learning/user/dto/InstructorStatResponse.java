package com.learning.user.dto;

import lombok.Data;

@Data
public class InstructorStatResponse {
    private String userId;
    private Double ratingAvg;
    private Integer reviewCount;
    private Integer studentsTaughtCount;
    private Integer coursesCount;
    private Integer profileViews;
    private Integer responseTimeMinutes;
}
