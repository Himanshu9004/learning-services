package com.learning.common.utility;

import org.springframework.util.StringUtils;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.Base64;

public class AuthUtility {

  private static final String ALPHA_NUMERIC = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
  private static final SecureRandom random = new SecureRandom();

  public static String generateNumericOtp(int digits) {
    int bound = (int) Math.pow(10, digits);
    int num = random.nextInt(bound - (bound / 10)) + (bound / 10); // ensure leading digit non-zero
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

  public static String generateUserId(String mobile) {
    String mobilePart;
    if (StringUtils.hasLength(mobile)) {
      mobilePart = mobile.substring(mobile.length() - 4);
    } else {
      mobilePart = "ADMIN";
    }
    StringBuilder randomPart = new StringBuilder(6);
    for (int i = 0; i < 6; i++) {
      int index = random.nextInt(ALPHA_NUMERIC.length());
      randomPart.append(ALPHA_NUMERIC.charAt(index));
    }
    return mobilePart + randomPart;
  }
}
