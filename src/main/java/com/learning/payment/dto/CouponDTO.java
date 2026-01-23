package com.learning.payment.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class CouponDTO {
    private Integer id;
    private String code;
    private String scope;
    private Integer businessId;
    private Integer categoryId;
    private Integer subCategoryId;
    private Integer courseId;
    private Integer batchId;
    private String discountType;
    private Integer discountValue; // Changed from BigDecimal to Integer
    private Integer maxDiscountAmount; // Changed from BigDecimal to Integer
    private Integer minOrderAmount; // Changed from BigDecimal to Integer
    private LocalDateTime startDate;
    private LocalDateTime expiryDate;
    private Integer usageLimitPerUser;
    private Integer totalUsageLimit;
    private Integer timesUsed;
    private Boolean isActive;
}
