package com.learning.assignment.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@Entity
@Table(name = "content_submissions")
public class ContentSubmissionEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "enrollment_id", nullable = false)
    private Integer enrollmentId;

    @Column(name = "learner_id", nullable = false)
    private Integer learnerId;

    @Enumerated(EnumType.STRING)
    @Column(name = "content_type", columnDefinition = "ENUM('QUIZ', 'ASSIGNMENT', 'PROJECT') NOT NULL")
    private ContentType contentType;

    @Column(name = "reference_id", nullable = false)
    private String referenceId;

    @Column(name = "submission_url")
    private String submissionUrl;

    @Column(name = "quiz_score", precision = 5)
    private Double quizScore;

    @Column(name = "percentage", precision = 5)
    private Double percentage;

    @Column(name = "started_at")
    private LocalDateTime startedAt;

    @Column(name = "submitted_at")
    private LocalDateTime submittedAt;

    @Column(name = "time_taken_seconds")
    private Integer timeTakenSeconds;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", columnDefinition = "ENUM('PENDING', 'GRADED', 'RESUBMIT') DEFAULT 'PENDING'")
    private SubmissionStatus status;

    public enum ContentType {
        QUIZ, ASSIGNMENT, PROJECT
    }

    public enum SubmissionStatus {
        PENDING, GRADED, RESUBMIT
    }
}
