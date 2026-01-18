package com.learning.common.cache;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.util.concurrent.TimeUnit;

@Service
public class RedisService {

    @Autowired
    private RedisTemplate<String, String> redisTemplate;

    private static final String JWT_BLACKLIST_PREFIX = "jwt:blacklist:";

    /**
     * Adds a JWT token to the blacklist in Redis.
     * The token will be stored with an expiration time matching its original JWT expiration.
     * @param token The JWT token to blacklist.
     * @param expirationMillis The remaining time until the token expires, in milliseconds.
     */
    public void addTokenToBlacklist(String token, long expirationMillis) {
        // Use the token itself or its unique ID (JTI) as the key
        // For simplicity, using the full token here. In production, consider JTI.
        redisTemplate.opsForValue().set(JWT_BLACKLIST_PREFIX + token, "blacklisted", expirationMillis, TimeUnit.MILLISECONDS);
    }

    /**
     * Checks if a JWT token is present in the blacklist.
     * @param token The JWT token to check.
     * @return True if the token is blacklisted, false otherwise.
     */
    public boolean isTokenBlacklisted(String token) {
        return redisTemplate.hasKey(JWT_BLACKLIST_PREFIX + token);
    }

    // You can add more methods for OTP storage, refresh token storage, etc.
    /**
     * Stores an OTP in Redis with a given expiration.
     * @param phoneNumber The phone number associated with the OTP.
     * @param otp The OTP value.
     * @param expirySeconds The expiration time for the OTP in seconds.
     */
    public void storeOtp(String phoneNumber, String otp, long expirySeconds) {
        redisTemplate.opsForValue().set("otp:" + phoneNumber, otp, expirySeconds, TimeUnit.SECONDS);
    }

    /**
     * Retrieves an OTP from Redis for a given phone number.
     * @param phoneNumber The phone number.
     * @return The OTP string if found, null otherwise.
     */
    public String getOtp(String phoneNumber) {
        return redisTemplate.opsForValue().get("otp:" + phoneNumber);
    }

    /**
     * Deletes an OTP from Redis after successful verification.
     * @param phoneNumber The phone number.
     */
    public void deleteOtp(String phoneNumber) {
        redisTemplate.delete("otp:" + phoneNumber);
    }
}
