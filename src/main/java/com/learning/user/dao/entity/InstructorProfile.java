package com.learning.user.dao.entity;

import com.learning.common.domain.VideoData;
import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.time.LocalDateTime;
import java.util.List;

@Data
@Entity
@Table(name = "instructor_profiles")
public class InstructorProfile {

    @Id
    @Column(name = "user_id", nullable = false)
    private String userId;

    //@Convert(converter = VideoDataJsonConverter.class)
    @Column(name = "intro_video_url", columnDefinition = "JSON")
    @JdbcTypeCode(SqlTypes.JSON)
    private VideoData introVideoUrl;

    @Column(name = "total_experience_years", columnDefinition = "INT DEFAULT 0")
    private Integer totalExperienceYears;

    @Column(name = "expertise_tags", columnDefinition = "JSON")
    @JdbcTypeCode(SqlTypes.JSON)
    private List<String> expertiseTags;

    @Column(name = "teaching_languages", columnDefinition = "JSON")
    @JdbcTypeCode(SqlTypes.JSON)
    private List<String> teachingLanguages;

    @Column(name = "teaching_mode", columnDefinition = "JSON")
    @JdbcTypeCode(SqlTypes.JSON)
    private List<String> teachingMode;

    @Enumerated(EnumType.STRING)
    @Column(name = "verification_status", columnDefinition = "ENUM('PENDING', 'VERIFIED', 'REJECTED') DEFAULT 'PENDING'")
    private VerificationStatus verificationStatus;

    @Column(name = "rejection_reason", columnDefinition = "TEXT")
    private String rejectionReason;

    @Column(name = "is_featured", columnDefinition = "BOOLEAN DEFAULT FALSE")
    private Boolean isFeatured;

    @Column(name = "action_at", columnDefinition = "TIMESTAMP")
    private LocalDateTime actionAt;

    @Column(name = "action_by", columnDefinition = "TIMESTAMP")
    private LocalDateTime actionBy;

    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    public enum VerificationStatus {
        PENDING, VERIFIED, REJECTED
    }
}
