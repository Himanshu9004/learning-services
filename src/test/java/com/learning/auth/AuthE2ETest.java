package com.learning.auth;

import static org.junit.jupiter.api.Assertions.*;

import com.learning.auth.model.auth.LoginResponse;
import com.learning.auth.model.auth.UserRequest;
import com.learning.auth.model.otp.VerifyOtpRequest;
import com.learning.auth.service.AuthOtpService;
import com.learning.auth.service.UserLoginService;
import com.learning.common.domain.ApiResponse;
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
        // Create user via DAO service
        var u = new UserRequest();
        u.setMobile("9990001111");
        var created = userLoginService.createUser(u);
        assertNotNull(created);
        assertNotNull(created.getMobile());

        // Build VerifyOtpRequest and call the real OTPService.verifyOTP
        VerifyOtpRequest req = new VerifyOtpRequest();
        req.setPhoneNumber(created.getMobile());
        // OTP content isn't validated by the current OTPService implementation, so any value works
        req.setOtp("000000".toCharArray());

        ApiResponse<LoginResponse> resp = otpService.verifyOTP(req);
        assertNotNull(resp);
        assertNotNull(resp.getResponsePayload());
        LoginResponse lr = resp.getResponsePayload();
        assertNotNull(lr.getJwtToken(), "JWT token should be present in the login response");
    }
}
