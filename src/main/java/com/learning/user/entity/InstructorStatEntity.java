package com.learning.user.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "instructor_stats")
public class InstructorStatEntity {

    @Id
    @Column(name = "user_id", nullable = false)
    private String userId;

    @Column(name = "rating_avg", columnDefinition = "DECIMAL(3, 2) DEFAULT 0.00")
    private Double ratingAvg;

    @Column(name = "review_count", columnDefinition = "INT DEFAULT 0")
    private Integer reviewCount;

    @Column(name = "students_taught_count", columnDefinition = "INT DEFAULT 0")
    private Integer studentsTaughtCount;

    @Column(name = "courses_count", columnDefinition = "INT DEFAULT 0")
    private Integer coursesCount;

    @Column(name = "profile_views", columnDefinition = "INT DEFAULT 0")
    private Integer profileViews;

    @Column(name = "response_time_minutes", columnDefinition = "INT DEFAULT 0")
    private Integer responseTimeMinutes;

    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
}
