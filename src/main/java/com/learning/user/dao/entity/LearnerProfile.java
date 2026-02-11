package com.learning.user.dao.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.time.LocalDateTime;
import java.util.List;
import java.util.prefs.Preferences;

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

    @Column(name = "interests", columnDefinition = "JSON")
    @JdbcTypeCode(SqlTypes.JSON)
    private List<String> interests;

    @Column(name = "lerner_level", columnDefinition = "JSON")
    @JdbcTypeCode(SqlTypes.JSON)
    private List<String> lernerLevel;

    @Column(name = "is_active")
    private Boolean isActive = true;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
}
