package com.learning.payment.dto;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class OrderDto {
    private Integer id;
    private Integer userId;
    private Integer learnerId;
    private BigDecimal totalAmount;
    private BigDecimal discountAmount;
    private BigDecimal finalAmount;
    private String currency;
    private Integer couponId;
    private String status;
    private String billingName;
    private String billingAddress;
    private String taxInvoiceNumber;
    private String taxInvoicePdfUrl;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

}

