package com.learning.user.dao.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "learner_stats")
public class LearnerStats {

    @Id
    private Integer learnerId;

    @Column(name = "total_watch_time_minutes")
    private Integer totalWatchTimeMinutes = 0;

    @Column(name = "lessons_completed_count")
    private Integer lessonsCompletedCount = 0;

    @Column(name = "login_streak_days")
    private Integer loginStreakDays = 0;

    @Column(name = "max_streak_days")
    private Integer maxStreakDays = 0;

    @Column(name = "last_activity_at")
    private LocalDateTime lastActivityAt;

    @Column(name = "total_assignments_submitted")
    private Integer totalAssignmentsSubmitted = 0;

    @Column(name = "avg_quiz_score", precision = 5)
    private Double avgQuizScore = 0.00;

    @Column(name = "certificates_earned")
    private Integer certificatesEarned = 0;

    @Column(name = "xp_points")
    private Integer xpPoints = 0;

    @Column(name = "current_level")
    private Integer currentLevel = 1;

    @Column(name = "badges_earned", columnDefinition = "JSON")
    private String badgesEarned;

    @Column(name = "strong_courses", columnDefinition = "JSON")
    private String strongCourses;

    @Column(name = "weak_courses", columnDefinition = "JSON")
    private String weakCourses;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
}
