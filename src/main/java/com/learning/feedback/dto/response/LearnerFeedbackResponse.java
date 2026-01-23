package com.learning.feedback.dto.response;

import com.learning.common.constants.FeedbackEnum.ReviewTarget;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.sql.Timestamp;

@Data
@NoArgsConstructor
public class LearnerFeedbackResponse {

    private Integer id;
    private Integer enrollmentId;
    private Integer learnerId;
    private ReviewTarget reviewTarget;
    private Integer ratingContent;
    private Integer ratingInstructor;
    private Integer ratingPlatform;
    private String title;
    private String reviewText;
    private Boolean isPublic;
    private Boolean isFeatured;
    private Timestamp createdAt;
    private Timestamp updatedAt;
}
