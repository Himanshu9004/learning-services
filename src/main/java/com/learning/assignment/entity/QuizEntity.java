package com.learning.assignment.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@Entity
@Table(name = "quizzes")
public class QuizEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "instructor_id", nullable = false)
    private String instructorId;

    @Column(nullable = false)
    private String title;

    private String description;

    @Column(name = "time_limit_minutes", columnDefinition = "INT DEFAULT 0")
    private Integer timeLimitMinutes;

    @Column(name = "passing_percentage", columnDefinition = "INT DEFAULT 40")
    private Integer passingPercentage;

    @Column(name = "max_attempts", columnDefinition = "INT DEFAULT 1")
    private Integer maxAttempts;

    @Column(name = "is_shuffle_questions", columnDefinition = "BOOLEAN DEFAULT FALSE")
    private Boolean isShuffleQuestions;

    @Column(name = "show_answers_after_submit", columnDefinition = "BOOLEAN DEFAULT TRUE")
    private Boolean showAnswersAfterSubmit;

    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

}
