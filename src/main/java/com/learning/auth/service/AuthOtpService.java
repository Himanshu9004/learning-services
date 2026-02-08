package com.learning.auth.service;

import com.learning.auth.dao.entity.AuthOtp;
import com.learning.auth.dao.repository.AuthOtpRepository;
import com.learning.auth.model.auth.AuthData;
import com.learning.auth.model.auth.LoginResponse;
import com.learning.auth.model.auth.UserAuth;
import com.learning.auth.model.auth.UserSession;
import com.learning.auth.model.otp.OtpApiResponse;
import com.learning.auth.model.otp.VerifyOtpRequest;
import com.learning.auth.security.JwtService;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.chrono.ChronoLocalDateTime;
import java.util.Optional;

import com.learning.common.utility.ObjectMapperUtility;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

/**
 * The OTPService Implementation
 *
 * @author Mohd Nadeem
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class AuthOtpService {

  private final UserLoginService userService;
  private final JwtService jwtService;
  private final AuthOtpRepository authOtpRepository;
  private final OtpService otpService;

  public OtpApiResponse sendOTP(String phoneNumber, String source) {
    this.checkAndGenerateOtp(phoneNumber, source);
    return OtpApiResponse.builder()
        .phoneNumber(phoneNumber)
        .message("OTP send successfully")
        .build();
  }

  // todo need to implement message sender integration
  // In a real implementation, you would check the OTP against a stored value.
  // For now, we assume the OTP is always valid for demonstration purposes.
  public LoginResponse verifyOtp(VerifyOtpRequest verifyOtpRequest) {
    log.debug("Verify OTP Request {}", verifyOtpRequest);
    // Step 1: Check if OTP exists for the given mobile number
    AuthOtp authOtp =
        authOtpRepository
            .findTopByPhoneNumberOrderByCreatedAtDesc(verifyOtpRequest.getPhoneNumber())
            .orElseThrow(() -> new RuntimeException("OTP not found for the given mobile number"));
    if (authOtp.getExpiresAt().isBefore(LocalDateTime.now().minusHours(5).plusMinutes(30))) {
      throw new RuntimeException("OTP has expired");
    }
    if (!authOtp.getOtpCode().equals(verifyOtpRequest.getOtp())) {
      throw new RuntimeException("Invalid OTP");
    }

    UserAuth userAuth =
        userService.createUserIfMissing(
            verifyOtpRequest.getPhoneNumber(), verifyOtpRequest.isWhatsAppEnabled());
    String token = jwtService.generateToken(userAuth);
    UserSession userSession = UserSession.builder().jwtToken(token).user(userAuth).build();
    return this.buildLoginResponse(userSession);
  }

  public LoginResponse buildLoginResponse(UserSession userSession) {

    AuthData authData = new AuthData();
    ObjectMapperUtility.mapNonNullProperties(userSession.getUser(), authData);
    LoginResponse loginResponse = LoginResponse.builder().user(authData).build();
    loginResponse.setAuthToken(userSession.getJwtToken());
    return loginResponse;
  }

  public void checkAndGenerateOtp(String phoneNumber, String source) {
    // Fetch OTP entry from the database
    Optional<AuthOtp> existingOtp =
        authOtpRepository.findTopByPhoneNumberOrderByCreatedAtDesc(phoneNumber);

    if (existingOtp.isPresent() && existingOtp.get().getExpiresAt().isAfter(LocalDateTime.now())) {
      otpService.sendOtp(phoneNumber, existingOtp.get().getOtpCode());
      return;
    }
    // Send the same OTP if not expired
    AuthOtp authOtp = buildAuthOtpEntity(phoneNumber, source);
    authOtpRepository.save(authOtp);
    otpService.sendOtp(phoneNumber, authOtp.getOtpCode());
  }

  private AuthOtp buildAuthOtpEntity(String phoneNumber, String source) {
    return AuthOtp.builder()
        .phoneNumber(phoneNumber)
        .otpCode("5555")
        // .otpCode(otpService.generateOtp())
        .expiresAt(LocalDateTime.now().plusMinutes(30))
        .isUsed(false)
        .purpose("LOGIN")
        .source(source)
        .isUsed(false)
        .build();
  }

  public LoginResponse refreshToken(String expiredToken) {
    // Validate the expired token
    /* if (!jwtService.validateToken(expiredToken)) {
            throw new InvalidTokenException("Invalid or expired token");
        }

        // Extract user details from the expired token
        String userId = jwtService.getUserIdFromToken(expiredToken);
        UserAuth userAuth = userService.findById(userId)
                .orElseThrow(() -> new UnauthorizedAccessException("User not found"));

        // Generate a new token
        String newToken = jwtService.generateToken(userAuth);
    */
    // Prepare the response
    LoginResponse response = new LoginResponse();
    /* response.setToken(newToken);
        response.setUserId(userId);
        response.setExpiresAt(jwtService.getExpirationDateFromToken(newToken));
    */
    return response;
  }
}
