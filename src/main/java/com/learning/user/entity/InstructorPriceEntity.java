package com.learning.user.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "instructor_rates")
public class InstructorPriceEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "user_id", nullable = false)
    private String userId;

    @Column(name = "sub_category_id", nullable = false)
    private Integer subCategoryId;

    @Column(name = "hourly_rate", nullable = false)
    private Double hourlyRate;

    @Column(name = "currency", length = 10, columnDefinition = "VARCHAR(10) DEFAULT 'INR'")
    private String currency;

    @Column(name = "experience_years", columnDefinition = "INT DEFAULT 0")
    private Integer experienceYears;

    @Column(name = "description", length = 255)
    private String description;

    @Column(name = "is_active", columnDefinition = "BOOLEAN DEFAULT TRUE")
    private Boolean isActive;

    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
}
