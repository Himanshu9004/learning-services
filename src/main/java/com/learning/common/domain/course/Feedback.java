package com.learning.common.domain.course;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class Feedback {
    private String userId;
    private String comment;
    private int rating;
    private LocalDateTime date;
}

