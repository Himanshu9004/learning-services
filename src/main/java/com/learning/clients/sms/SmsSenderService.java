package com.learning.clients.sms;

import java.security.SecureRandom;

import org.springframework.stereotype.Service;

@Service
public class SmsSenderService {

    public void sendOtp(String phoneNumber, String otp) {
        // Logic to send OTP to the given phone number
        System.out.println("Sending OTP: " + otp + " to phone number: " + phoneNumber);
    }

    public String generateOtp() {
        SecureRandom random = new SecureRandom();
        int otp = 1000 + random.nextInt(9000); // Generates a 4-digit OTP
        return String.valueOf(otp);
    }
}
