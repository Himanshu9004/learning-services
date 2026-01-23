package com.learning.enrollment.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "learner_enrollments")
public class LearnerEnrollmentEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "learner_id", nullable = false)
    private Integer learnerId;

    @Enumerated(EnumType.STRING)
    @Column(name = "enrollment_type", nullable = false)
    private EnrollmentType enrollmentType;

    @Column(name = "course_id")
    private Integer courseId;

    @Column(name = "batch_id")
    private Integer batchId;

    @Column(name = "instructor_id")
    private String instructorId;

    @Enumerated(EnumType.STRING)
    @Column(name = "learning_mode", nullable = false)
    private LearningMode learningMode;

    @Column(name = "enrolled_at", nullable = false)
    private LocalDateTime enrolledAt;

    @Column(name = "completion_percentage")
    private Double completionPercentage;

    @Column(name = "start_date")
    private LocalDateTime startDate;

    @Column(name = "expiry_date")
    private LocalDateTime expiryDate;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    private EnrollmentStatus status;

    @Column(name = "total_hours_allocated")
    private Integer totalHoursAllocated;

    @Column(name = "hours_consumed")
    private Double hoursConsumed;

    @Column(name = "last_accessed_at")
    private LocalDateTime lastAccessedAt;

    public enum EnrollmentType {
        COURSE, BATCH, ONE_TO_ONE, WEBINAR
    }

    public enum LearningMode {
        ONLINE, OFFLINE, HYBRID
    }

    public enum EnrollmentStatus {
        ACTIVE, EXPIRED, COMPLETED, CANCELLED
    }
}
