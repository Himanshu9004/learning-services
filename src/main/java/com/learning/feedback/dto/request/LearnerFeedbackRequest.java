package com.learning.feedback.dto.request;

import com.learning.common.constants.FeedbackEnum.ReviewTarget;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class LearnerFeedbackRequest {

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
}
