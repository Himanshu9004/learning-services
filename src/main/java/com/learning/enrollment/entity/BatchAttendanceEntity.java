package com.learning.enrollment.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "batch_attendance")
public class BatchAttendanceEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "batch_id", nullable = false)
    private Integer batchId;

    @Column(name = "learner_id", nullable = false)
    private Integer learnerId;

    @Column(name = "class_date", nullable = false)
    private LocalDate classDate;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", columnDefinition = "ENUM('PRESENT', 'ABSENT', 'LATE', 'EXCUSED') DEFAULT 'ABSENT'")
    private AttendanceStatus status;

    @Column(name = "join_time")
    private LocalDateTime joinTime;

    @Column(name = "leave_time")
    private LocalDateTime leaveTime;

    @Column(name = "duration_minutes", columnDefinition = "INT DEFAULT 0")
    private Integer durationMinutes;

    @Column(name = "marked_by")
    private Long markedBy;

    @Column(name = "remarks", length = 255)
    private String remarks;

    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    public enum AttendanceStatus {
        PRESENT, ABSENT, LATE, EXCUSED
    }
}
