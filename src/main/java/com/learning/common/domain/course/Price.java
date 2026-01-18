package com.learning.common.domain.course;

import lombok.Data;

@Data
public class Price {
    private Double amount;
    private String currency;
    private Boolean isFree;
}

