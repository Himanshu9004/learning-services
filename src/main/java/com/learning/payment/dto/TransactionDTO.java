package com.learning.payment.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import lombok.Data;

@Data
public class TransactionDTO {
    private Integer id; // Changed from Long to Integer
    private Integer orderId;
    private String gatewayName;
    private String gatewayPaymentId;
    private String gatewayOrderId;
    private String paymentMode;
    private BigDecimal amount;
    private String status;
    private String failureReason;
    private String gatewayResponseJson;
    private LocalDateTime transactionDate;
}
