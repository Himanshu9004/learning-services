package com.learning.payment.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "transactions")
public class TransactionEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "order_id", nullable = false)
    private Integer orderId;

    private String gatewayName;
    private String gatewayPaymentId;
    private String gatewayOrderId;
    private String paymentMode;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal amount;

    private String status;
    private String failureReason;

    @Column(columnDefinition = "JSON")
    private String gatewayResponseJson;

    private LocalDateTime transactionDate;
}

