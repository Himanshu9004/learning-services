package com.learning.common.utility;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.Base64;

public final class OtpUtil {
    private static final SecureRandom random = new SecureRandom();

    private OtpUtil() {}

    public static String generateNumericOtp(int digits) {
        int bound = (int) Math.pow(10, digits);
        int num = random.nextInt(bound - (bound/10)) + (bound/10); // ensure leading digit non-zero
        return String.format("%0" + digits + "d", num);
    }

    public static String sha256Hash(String input) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] digest = md.digest(input.getBytes(StandardCharsets.UTF_8));
            return Base64.getEncoder().encodeToString(digest);
        } catch (Exception ex) {
            throw new RuntimeException(ex);
        }
    }
}

