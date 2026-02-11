package com.learning.user.dao.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;

@Data
@Entity
@Table(name = "user_cohorts")
public class UserCohort {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "user_id", nullable = false, length = 255)
    private String userId;

    @Column(name = "cohort_category_id", nullable = false)
    private Long cohortCategoryId;

    @Column(name = "cohort_subcategory_id", nullable = false)
    private Long cohortSubcategoryId;

    private Long slug;

    @Column(name = "is_primary")
    private Boolean isPrimary = false;

    @CreationTimestamp
    @Column(name = "selected_at")
    private LocalDateTime selectedAt;
}

