package com.learning.payment.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class OrderDto {
    private Integer id; // Changed from Long to Integer
    private String userId;
    private String learnerId;
    private Integer totalAmount; // Changed from BigDecimal to Integer
    private Integer discountAmount; // Changed from BigDecimal to Integer
    private Integer finalAmount; // Changed from BigDecimal to Integer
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
