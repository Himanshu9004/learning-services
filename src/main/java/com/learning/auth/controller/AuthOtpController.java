package com.learning.auth.controller;

import com.learning.auth.model.auth.LoginResponse;
import com.learning.auth.model.otp.OtpApiResponse;
import com.learning.auth.model.otp.VerifyOtpRequest;
import com.learning.auth.service.AuthOtpService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/auth/otp")
@RequiredArgsConstructor
@Tag(name = "Auth OTP API", description = "API for managing authentication OTPs")
public class AuthOtpController {

  private final AuthOtpService otpService;

  @Operation(summary = "Generate OTP", description = "Generates an OTP for the given phone number.",
    security = {},
    responses = {
      @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "OTP sent successfully"),
      @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "400", description = "Invalid phone number")
    })
  @PostMapping("/send")
  public OtpApiResponse sendOtp(
      @RequestHeader(value = "phoneNumber") String phoneNumber,
      @RequestHeader(value = "source", required = false, defaultValue = "") String source) {
    return otpService.sendOTP(phoneNumber, source);
  }

  @Operation(summary = "Verify OTP and Login", description = "Verifies the OTP and logs in the user.",
    security = {},
    responses = {
      @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "OTP verified and user logged in"),
      @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "401", description = "Invalid OTP or login failed")
    })
  @PostMapping("/verify")
  public LoginResponse verifyOtpAndLogin(
      @RequestBody VerifyOtpRequest verifyOtpRequest,
      @RequestHeader(value = "source", required = false, defaultValue = "") String apiSource) {
    return otpService.verifyOtp(verifyOtpRequest);
  }

 /* @Operation(summary = "Refresh Token", description = "Regenerate a new token if the current token is expired.",
    security = {})
  @PostMapping("/refresh-token")
  public ApiResponse<LoginResponse> refreshToken(@RequestHeader("Authorization") String expiredToken) {
      LoginResponse loginResponse = authService.refreshToken(expiredToken);
      return new ApiResponse<>(loginResponse);
  }*/
}
