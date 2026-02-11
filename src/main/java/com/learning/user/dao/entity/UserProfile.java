package com.learning.user.dao.entity;

import com.learning.common.domain.Params;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.time.LocalDateTime;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "user_profile")
public class UserProfile {

    @Id
    @Column(name = "user_id")
    private String userId;

    @Column(name = "first_name", length = 100)
    private String firstName;

    @Column(name = "last_name", length = 100)
    private String lastName;

    @Column(name = "username", length = 200)
    private String username;

    private String email;

    @Column(name = "profile_pic", columnDefinition = "TEXT")
    private String profilePic;

    @Column(name = "headline", length = 150)
    private String headline;

    @Column(name = "biography", columnDefinition = "TEXT")
    private String biography;

    private String lang;
/*
    @Column(name = "user_type", columnDefinition = "ENUM('LEARNER', 'PROFESSIONAL','INSTRUCTOR' 'OTHER') DEFAULT 'LEARNER'")
    private String userType;
*/

    @Column(name = "profile_data", columnDefinition = "JSON")
    @JdbcTypeCode(SqlTypes.JSON)
    private List<Params> profileData;

    @Column(name = "areas_of_interest", columnDefinition = "JSON")
    @JdbcTypeCode(SqlTypes.JSON)
    private List<Params> areasOfInterest;

    @Column(name = "social_links", columnDefinition = "JSON")
    @JdbcTypeCode(SqlTypes.JSON)
    private List<Params> socialLinks;

    private String city;
    private String state;

    @Column(length = 100)
    private String country;

    @Column(name = "is_active")
    private Boolean isActive;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @PrePersist
    public void prePersist() {
        this.createdAt = LocalDateTime.now();
    }

    @PreUpdate
    public void preUpdate() {
        this.updatedAt = LocalDateTime.now();
    }
}
