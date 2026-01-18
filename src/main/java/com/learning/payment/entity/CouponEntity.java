package com.learning.payment.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.math.BigDecimal;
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

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal discountValue;

    @Column(precision = 10, scale = 2)
    private BigDecimal maxDiscountAmount;

    @Column(precision = 10, scale = 2)
    private BigDecimal minOrderAmount;

    private LocalDateTime startDate;
    private LocalDateTime expiryDate;

    private Integer usageLimitPerUser;
    private Integer totalUsageLimit;
    private Integer timesUsed;

    @Column(name = "is_active")
    private Boolean isActive;

    private LocalDateTime createdAt;

}

