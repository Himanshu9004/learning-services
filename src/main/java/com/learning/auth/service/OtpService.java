package com.learning.auth.service;

import com.learning.clients.sms.SmsSenderService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.security.SecureRandom;

@Slf4j
@RequiredArgsConstructor
@Service
public class OtpService {

    private final SmsSenderService smsSenderService;
    public void sendOtp(String phoneNumber, String otp) {
        // Logic to send OTP to the given phone number
        log.info("Sending OTP: {} to phone number: {}", otp, phoneNumber);
        smsSenderService.sendOtp(phoneNumber,otp);
    }

    public String generateOtp() {
        SecureRandom random = new SecureRandom();
        int otp = 1000 + random.nextInt(9000); // Generates a 4-digit OTP
        return String.valueOf(otp);
    }

}
