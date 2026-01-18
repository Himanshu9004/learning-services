package com.learning.common.utility;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Component
public class SmsSender {
    private static final Logger log = LoggerFactory.getLogger(SmsSender.class);

    // keep last OTP per mobile for tests/debug
    private final Map<String, String> lastOtp = new ConcurrentHashMap<>();
    private static final Pattern DIGITS = Pattern.compile("(\\d{4,8})");

    // In production you'd call an SMS gateway here. For now just log and capture OTP.
    public void sendOtp(String mobile, String message) {
        log.info("[SMS] to={} message={}", mobile, message);
        // try to extract OTP digits from message and store them for tests
        if (mobile != null && message != null) {
            Matcher m = DIGITS.matcher(message);
            if (m.find()) {
                String otp = m.group(1);
                lastOtp.put(mobile, otp);
            }
        }
    }

    /**
     * Return the last OTP sent to the given mobile (or null).
     * This is intended for tests only.
     */
    public String getLastOtp(String mobile) {
        return mobile == null ? null : lastOtp.get(mobile);
    }

    public void clearLastOtp(String mobile) {
        if (mobile != null) lastOtp.remove(mobile);
    }
}
