package com.learning.user.entity;

import com.learning.common.converter.VideoDataJsonConverter;
import com.learning.common.domain.VideoData;
import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;
import java.util.List;

@Data
@Entity
@Table(name = "instructor_profiles")
public class InstructorProfileEntity {

    @Id
    @Column(name = "user_id", nullable = false)
    private String userId;

    @Column(name = "headline", length = 150)
    private String headline;

    @Column(name = "biography", columnDefinition = "TEXT")
    private String biography;

    @Convert(converter = VideoDataJsonConverter.class)
    @Column(name = "intro_video_url", columnDefinition = "JSON")
    private VideoData introVideoUrl;

    @Column(name = "total_experience_years", columnDefinition = "INT DEFAULT 0")
    private Integer totalExperienceYears;

    @Column(name = "qualifications", columnDefinition = "TEXT")
    private String qualifications;

    @Column(name = "current_organization", length = 255)
    private String currentOrganization;

    @Column(name = "expertise_tags", columnDefinition = "JSON")
    private List<String> expertiseTags;

    @Column(name = "teaching_languages", columnDefinition = "JSON")
    private List<String> teachingLanguages;

    @Column(name = "teaching_mode", columnDefinition = "JSON")
    private List<String> teachingMode;

    @Column(name = "resume_url", length = 255)
    private String resumeUrl;

    @Column(name = "linkedin_profile", length = 255)
    private String linkedinProfile;

    @Enumerated(EnumType.STRING)
    @Column(name = "verification_status", columnDefinition = "ENUM('PENDING', 'VERIFIED', 'REJECTED') DEFAULT 'PENDING'")
    private VerificationStatus verificationStatus;

    @Column(name = "rejection_reason", columnDefinition = "TEXT")
    private String rejectionReason;

    @Column(name = "is_featured", columnDefinition = "BOOLEAN DEFAULT FALSE")
    private Boolean isFeatured;

    @Column(name = "action_at")
    private LocalDateTime actionAt;

    @Column(name = "action_by")
    private LocalDateTime actionBy;

    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    public enum VerificationStatus {
        PENDING, VERIFIED, REJECTED
    }
}
