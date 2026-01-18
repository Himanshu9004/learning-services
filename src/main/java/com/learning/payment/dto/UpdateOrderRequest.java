package com.learning.payment.dto;

import com.learning.payment.common.OrderStatus;
import lombok.*;
import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UpdateOrderRequest {
    private OrderStatus status;
    private BigDecimal totalAmount;
}

