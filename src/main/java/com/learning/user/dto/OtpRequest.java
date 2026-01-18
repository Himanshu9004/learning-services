package com.learning.user.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class OtpRequest {
    @NotNull
    private Integer userId;

    @Size(min = 4, max = 10)
    private String otpCode;

    private String purpose;
}

