package com.learning.auth.controller;

import com.learning.auth.model.auth.LoginResponse;
import com.learning.auth.model.otp.OtpApiResponse;
import com.learning.common.domain.ApiResponse;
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
    responses = {
      @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "OTP sent successfully"),
      @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "400", description = "Invalid phone number")
    })
  @PostMapping("/send")
  public ApiResponse<OtpApiResponse> sendOtp(
      @RequestHeader(value = "phone_number") String phoneNumber,
      @RequestHeader(value = "source", required = false, defaultValue = "") String apiSource) {
    return otpService.sendOTP(phoneNumber);
  }

  @Operation(summary = "Verify OTP and Login", description = "Verifies the OTP and logs in the user.",
    responses = {
      @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "OTP verified and user logged in"),
      @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "401", description = "Invalid OTP or login failed")
    })
  @PostMapping("/verify")
  public ApiResponse<LoginResponse> verifyOtpAndLogin(
      @RequestBody VerifyOtpRequest verifyOtpRequest,
      @RequestHeader(value = "source", required = false, defaultValue = "") String apiSource) {
    return otpService.verifyOTP(verifyOtpRequest);
  }
}
