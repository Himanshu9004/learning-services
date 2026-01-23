package com.learning.payment.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "orders")
public class OrderEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id; // Changed from Long to Integer

    @Column(name = "user_id", nullable = false)
    private String userId;

    @Column(name = "learner_id", nullable = false)
    private String learnerId;

    @Column(name = "order_reference_id", nullable = false)
    private String orderReferenceId;

    @Column(name = "order_type", nullable = false)
    private String orderType;

    @Column(name = "total_amount", nullable = false)
    private Integer totalAmount; // Changed from BigDecimal to Integer

    @Column(name = "discount_amount")
    private Integer discountAmount; // Changed from BigDecimal to Integer

    @Column(name = "final_amount", nullable = false)
    private Integer finalAmount; // Changed from BigDecimal to Integer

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
