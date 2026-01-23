package com.learning.feedback.entity;

import com.learning.common.constants.FeedbackEnum.ReviewTarget;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.sql.Timestamp;

@Data
@NoArgsConstructor
@Entity
@Table(name = "learner_feedback")
public class LearnerFeedbackEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "enrollment_id", nullable = false)
    private Integer enrollmentId;

    @Column(name = "learner_id", nullable = false)
    private Integer learnerId;

    @Enumerated(EnumType.STRING)
    @Column(name = "review_target", nullable = false)
    private ReviewTarget reviewTarget;

    @Column(name = "rating_content")
    private Integer ratingContent;

    @Column(name = "rating_instructor")
    private Integer ratingInstructor;

    @Column(name = "rating_platform")
    private Integer ratingPlatform;

    private String title;

    @Lob
    @Column(name = "review_text")
    private String reviewText;

    @Column(name = "is_public", columnDefinition = "BOOLEAN DEFAULT TRUE")
    private Boolean isPublic;

    @Column(name = "is_featured", columnDefinition = "BOOLEAN DEFAULT FALSE")
    private Boolean isFeatured;

    @Column(name = "created_at", updatable = false)
    private Timestamp createdAt;

    @Column(name = "updated_at")
    private Timestamp updatedAt;
}
