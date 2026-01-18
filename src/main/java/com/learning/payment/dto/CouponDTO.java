package com.learning.payment.dto;

import lombok.Data;

import java.math.BigDecimal;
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
    private BigDecimal discountValue;
    private BigDecimal maxDiscountAmount;
    private BigDecimal minOrderAmount;
    private LocalDateTime startDate;
    private LocalDateTime expiryDate;
    private Integer usageLimitPerUser;
    private Integer totalUsageLimit;
    private Integer timesUsed;
    private Boolean isActive;
}

