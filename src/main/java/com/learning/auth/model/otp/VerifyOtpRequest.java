package com.learning.auth.model.otp;

import lombok.Data;

@Data
public class VerifyOtpRequest {
    private String phoneNumber;
    private String otp;
    private boolean whatsAppEnabled;
}