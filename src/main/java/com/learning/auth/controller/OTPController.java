package com.learning.auth.controller;

import com.learning.auth.model.LoginResponse;
import com.learning.auth.model.OtpApiResponse;
import com.learning.auth.model.Response;
import com.learning.auth.model.VerifyOtpRequest;
import com.learning.auth.service.OTPService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth/login/otp")
@RequiredArgsConstructor
@Tag(name = "OTP API", description = "Endpoints for OTP generation and verification")
public class OTPController {

  private final OTPService otpService;

  @Operation(summary = "Generate OTP", description = "Generates an OTP for the given phone number.",
    responses = {
      @ApiResponse(responseCode = "200", description = "OTP sent successfully"),
      @ApiResponse(responseCode = "400", description = "Invalid phone number")
    })
  @PostMapping("/send")
  public Response<OtpApiResponse> sendOtp(
      @RequestHeader(value = "phone_number") String phoneNumber,
      @RequestHeader(value = "source", required = false, defaultValue = "") String apiSource) {
    return otpService.sendOTP(phoneNumber);
  }

  @Operation(summary = "Verify OTP and Login", description = "Verifies the OTP and logs in the user.",
    responses = {
      @ApiResponse(responseCode = "200", description = "OTP verified and user logged in"),
      @ApiResponse(responseCode = "401", description = "Invalid OTP or login failed")
    })
  @PostMapping("/verify")
  public Response<LoginResponse> verifyOtpAndLogin(
      @RequestBody VerifyOtpRequest verifyOtpRequest,
      @RequestHeader(value = "source", required = false, defaultValue = "") String apiSource) {
    return otpService.verifyOTP(verifyOtpRequest);
  }

  @PostMapping("/logout")
  public ResponseEntity<String> logoutUser(@RequestHeader("Authorization") String token) {
    return ResponseEntity.ok().body(otpService.logoutUser(token));
  }
}
