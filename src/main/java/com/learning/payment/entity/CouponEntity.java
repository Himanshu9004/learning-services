package com.learning.payment.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "coupons")
public class CouponEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false, unique = true)
    private String code;

    @Column(nullable = false)
    private String scope; // use String for ENUM mapping to avoid coupling

    private Integer businessId;
    private Integer categoryId;
    private Integer subCategoryId;
    private Integer courseId;
    private Integer batchId;

    @Column(nullable = false)
    private String discountType;

    @Column(nullable = false, precision = 10)
    private Integer discountValue; // Changed from BigDecimal to Integer

    @Column(precision = 10)
    private Integer maxDiscountAmount; // Changed from BigDecimal to Integer

    @Column(precision = 10)
    private Integer minOrderAmount; // Changed from BigDecimal to Integer

    private LocalDateTime startDate;
    private LocalDateTime expiryDate;

    private Integer usageLimitPerUser;
    private Integer totalUsageLimit;
    private Integer timesUsed;

    @Column(name = "is_active")
    private Boolean isActive;

    private LocalDateTime createdAt;

}
