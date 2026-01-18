package com.learning.payment.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "orders")
public class OrderEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "user_id", nullable = false)
    private Integer userId;

    @Column(name = "learner_id", nullable = false)
    private Integer learnerId;

    @Column(name = "order_reference_id", nullable = false)
    private String orderReferenceId;

    @Column(name = "order_type", nullable = false)
    private String orderType;

    @Column(name = "total_amount", nullable = false, precision = 10, scale = 2)
    private BigDecimal totalAmount;

    @Column(name = "discount_amount", precision = 10, scale = 2)
    private BigDecimal discountAmount;

    @Column(name = "final_amount", nullable = false, precision = 10, scale = 2)
    private BigDecimal finalAmount;

    private String currency;

    @Column(name = "coupon_id")
    private Integer couponId;

    private String status;

    private String billingName;

    @Column(columnDefinition = "TEXT")
    private String billingAddress;

    private String taxInvoiceNumber;
    private String taxInvoicePdfUrl;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

}

