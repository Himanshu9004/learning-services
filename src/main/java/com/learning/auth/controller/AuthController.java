package com.learning.auth.controller;

import com.learning.auth.service.LoginAuthService;
import com.learning.auth.service.OTPService;
import com.learning.auth.model.VerifyOtpRequest;
import com.learning.auth.model.LoginResponse;
import com.learning.auth.model.Response;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final OTPService otpService;
    private final LoginAuthService loginAuthService;

    public AuthController(OTPService otpService, LoginAuthService loginAuthService) {
        this.otpService = otpService;
        this.loginAuthService = loginAuthService;
    }

    @PostMapping("/login/verify")
    public Response<LoginResponse> verifyOtpAndLogin(@RequestBody VerifyOtpRequest req) {
        // Use existing OTPService.verifyOTP which returns Response<LoginResponse>
        return otpService.verifyOTP(req);
    }

    @PostMapping("/logout")
    public ResponseEntity<String> logout(@RequestHeader("Authorization") String token) {
        // Delegate to LoginAuthService.logoutUser which handles blacklist via Redis
        return ResponseEntity.ok(loginAuthService.logoutUser(token));
    }
}
