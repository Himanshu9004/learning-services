package com.learning.common;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class Feedback {
    private String userId;
    private String remark;
    private int rating;
    private LocalDateTime date;
    private String text;
    private String videoUrl;
    private String imageUrl;
    private String documentUrl;
}
