package com.learning.payment.dto;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CreateOrderRequest {
    private String userId;
    private Integer totalAmount; // Changed from BigDecimal to Integer
}
