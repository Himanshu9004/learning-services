package com.learning.auth.dao.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "user_login")
public class UserLogin {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false, unique = true, length = 100)
    private String userId;

    @Column(nullable = false, unique = true, length = 15)
    private String phoneNumber;

    @Column(unique = true, length = 100)
    private String email;

    @Column(name = "user_type", columnDefinition = "ENUM('LEARNER', 'PROFESSIONAL','INSTRUCTOR', 'OTHER') DEFAULT 'LEARNER'")
    private String userType;

    private Boolean whatsAppEnabled = false;

    private Boolean isEmailVerified = false;

    private Boolean isActive = true;

    @Column(name = "last_login_at", columnDefinition = "TIMESTAMP")
    @UpdateTimestamp
    private LocalDateTime lastLoginAt;
}
