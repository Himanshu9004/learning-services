package com.learning.user.dto;

import lombok.Data;

@Data
public class OtpResponse {
    private Long id;
    private Integer userId;
    private String purpose;
    private boolean isUsed;
}

