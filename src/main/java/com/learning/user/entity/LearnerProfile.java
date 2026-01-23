package com.learning.user.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "learner_profiles")
public class LearnerProfile {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "user_id", nullable = false, length = 100)
    private String userId;

    @Column(name = "profile_tag", nullable = false, length = 100)
    private String profileTag;

    @Column(nullable = false, length = 100)
    private String name;

    @Column(name = "profile_pic", length = 255)
    private String profilePic;

    @Column(length = 150)
    private String headline;

    @Column(name = "profile_type", columnDefinition = "ENUM('STUDENT', 'PROFESSIONAL', 'OTHER') DEFAULT 'STUDENT'")
    private String profileType;

    @Column(name = "profile_data", columnDefinition = "JSON")
    private String profileData;

    @Column(name = "interests", columnDefinition = "JSON")
    private String interests;

    @Column(name = "preferred_lang", length = 10, nullable = false)
    private String preferredLang = "en";

    @Column(name = "is_active")
    private Boolean isActive = true;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
}
