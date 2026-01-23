package com.learning.auth.service;
import com.learning.auth.model.auth.LoginResponse;
import com.learning.auth.model.auth.UserAuth;
import com.learning.auth.model.auth.UserSession;
import com.learning.common.domain.ApiResponse;
import com.learning.common.constant.Constants;
import com.learning.auth.model.otp.OneTimePassword;
import com.learning.auth.model.otp.OtpApiResponse;
import com.learning.auth.model.otp.VerifyOtpRequest;
import com.learning.auth.security.JwtService;
import com.learning.common.cache.RedisService;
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
  private final RedisService redisService;


  public ApiResponse<OtpApiResponse> sendOTP(String phoneNumber) {
    return this.buildSendApiResponse(new OneTimePassword(phoneNumber, "5500".toCharArray()));
	//todo need to implement message sender integration
  }

  //todo need to implement message sender integration
  // In a real implementation, you would check the OTP against a stored value.
  // For now, we assume the OTP is always valid for demonstration purposes.
  public ApiResponse<LoginResponse> verifyOTP(VerifyOtpRequest verifyOtpRequest) {
    log.debug("Verify OTP Request {}", verifyOtpRequest);
    long phoneNumber = Long.parseLong(verifyOtpRequest.getPhoneNumber());
   return checkUserAndCreateResponse(verifyOtpRequest, "web");
  }


  public ApiResponse<LoginResponse> checkUserAndCreateResponse(
          VerifyOtpRequest verifyOtpRequest,String origin) {
    UserAuth userAuth = userService.createUserIfMissing(verifyOtpRequest.getPhoneNumber());
    String token = jwtService.generateToken(userAuth);
    UserSession userSession = UserSession.builder().jwtToken(token).user(userAuth).build();
    return this.buildLoginResponse(userSession);
  }

  public ApiResponse<OtpApiResponse> buildSendApiResponse(OneTimePassword oneTimePassword) {
    OtpApiResponse otpApiResponse =
        OtpApiResponse.builder().phoneNumber(oneTimePassword.getPhoneNumber()).message("OTP send successfully").build();
    return ApiResponse.<OtpApiResponse>builder()
        .resultCode(Constants.API_RESULT_SUCCESS)
        .responsePayload(otpApiResponse)
        .build();
  }

  public ApiResponse<LoginResponse> buildLoginResponse(
         UserSession userSession) {
    LoginResponse loginResponse =
            LoginResponse.builder()
                    .user(UserAuth.builder().userId(userSession.getUser().getUserId()).build())
                    .build();
    loginResponse.setToken(userSession.getJwtToken());
    return ApiResponse.<LoginResponse>builder()
            .responsePayload(loginResponse)
            .resultCode(Constants.API_RESULT_SUCCESS)
            .build();
  }
}
