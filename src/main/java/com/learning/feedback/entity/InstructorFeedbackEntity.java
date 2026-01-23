package com.learning.feedback.entity;

import com.learning.common.Feedback;
import com.learning.common.constants.FeedbackEnum.Sentiment;
import com.learning.common.converter.FeedbackConverter;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.sql.Timestamp;

@Data
@NoArgsConstructor
@Entity
@Table(name = "instructor_feedback")
public class InstructorFeedbackEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "submission_id", nullable = false)
    private Integer submissionId;

    @Column(name = "instructor_id", nullable = false)
    private String instructorId;

    @Column(name = "score_awarded", precision = 5)
    private Double scoreAwarded;

    @Column(name = "max_score", precision = 5)
    private Double maxScore;

    @Lob
    private String remarks;

    @Lob
    @Column(name = "private_notes")
    private String privateNotes;

    @Enumerated(EnumType.STRING)
    @Column(name = "sentiment", columnDefinition = "ENUM('POSITIVE', 'NEUTRAL', 'NEGATIVE', 'CRITICAL') DEFAULT 'NEUTRAL'")
    private Sentiment sentiment;

    @Convert(converter = FeedbackConverter.class)
    @Lob
    @Column(name = "feedback", columnDefinition = "JSON")
    private Feedback feedback;

    @Column(name = "created_at", updatable = false)
    private Timestamp createdAt;
}
