package com.learning.auth;

import com.learning.auth.service.AuthOtpService;
import com.learning.auth.service.UserLoginService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

@SpringBootTest
@ActiveProfiles("test")
public class AuthE2ETest {

    @Autowired
    private UserLoginService userLoginService;

    @Autowired
    private AuthOtpService otpService;

    @Test
    void createUserAndVerifyOtpFlow() {

    }
}
