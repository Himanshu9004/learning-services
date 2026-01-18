package com.learning.auth;

import com.learning.auth.dao.service.UserAuthDaoService;
import com.learning.auth.model.LoginResponse;
import com.learning.auth.model.Response;
import com.learning.auth.model.VerifyOtpRequest;
import com.learning.auth.service.OTPService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@ActiveProfiles("test")
public class AuthE2ETest {

    @Autowired
    private UserAuthDaoService userAuthDaoService;

    @Autowired
    private OTPService otpService;

    @Test
    void createUserAndVerifyOtpFlow() {
        // Create user via DAO service
        var u = new com.learning.auth.model.User();
        u.setPhoneNumber("9990001111");
        var created = userAuthDaoService.createUser(u);
        assertNotNull(created);
        assertNotNull(created.getPhoneNumber());

        // Build VerifyOtpRequest and call the real OTPService.verifyOTP
        VerifyOtpRequest req = new VerifyOtpRequest();
        req.setPhoneNumber(created.getPhoneNumber());
        // OTP content isn't validated by the current OTPService implementation, so any value works
        req.setOtp("000000".toCharArray());

        Response<LoginResponse> resp = otpService.verifyOTP(req);
        assertNotNull(resp);
        assertNotNull(resp.getResponsePayload());
        LoginResponse lr = resp.getResponsePayload();
        assertNotNull(lr.getJwtToken(), "JWT token should be present in the login response");
    }
}
