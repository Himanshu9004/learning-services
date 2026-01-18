package com.learning.auth.service;
import com.learning.auth.model.*;
import com.learning.auth.model.constant.Constants;
import com.learning.auth.security.JwtService;
import com.learning.common.cache.RedisService;
import java.util.Objects;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestHeader;

/**
 * The OTPService Implementation
 *
 * @author Mohd Nadeem
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class OTPService {

  private final UserAuthService userService;
  private final JwtService jwtService;
  private final RedisService redisService;


  public Response<OtpApiResponse> sendOTP(String phoneNumber) {
    return this.buildSendApiResponse(new OneTimePassword(phoneNumber, "5500".toCharArray()));
	//todo need to implement message sender integration
  }

  //todo need to implement message sender integration
  // In a real implementation, you would check the OTP against a stored value.
  // For now, we assume the OTP is always valid for demonstration purposes.
  public Response<LoginResponse> verifyOTP(VerifyOtpRequest verifyOtpRequest) {
    log.debug("Verify OTP Request {}", verifyOtpRequest);
    long phoneNumber = Long.parseLong(verifyOtpRequest.getPhoneNumber());
   return checkUserAndCreateResponse(verifyOtpRequest, "web");
  }


  public Response<LoginResponse> checkUserAndCreateResponse(
          VerifyOtpRequest verifyOtpRequest,String origin) {
    User user = createUserIfMissing(verifyOtpRequest);
    String token = jwtService.generateToken(user);
    UserSession userSession = UserSession.builder().jwtToken(token).user(user).build();
    return this.buildLoginResponse(userSession);
  }


  public User createUserIfMissing(VerifyOtpRequest verifyOtpRequest) {
    String phoneNumber = verifyOtpRequest.getPhoneNumber();
    User user = userService.userByPhoneNumber(phoneNumber);

    if (Objects.nonNull(user)) return user;
    User usr = User.builder().phoneNumber(phoneNumber).userId(UUID.randomUUID().toString()).build();
    return userService.createUser(usr);
  }

  public Response<OtpApiResponse> buildSendApiResponse(OneTimePassword oneTimePassword) {
    OtpApiResponse otpApiResponse =
        OtpApiResponse.builder().phoneNumber(oneTimePassword.getPhoneNumber()).message("OTP send successfully").build();
    return Response.<OtpApiResponse>builder()
        .resultCode(Constants.API_RESULT_SUCCESS)
        .responsePayload(otpApiResponse)
        .build();
  }

  public Response<LoginResponse> buildLoginResponse(
         UserSession userSession) {
    LoginResponse loginResponse =
            LoginResponse.builder()
                    .user(User.builder().userId(userSession.getUser().getUserId()).build())
                    .build();
    loginResponse.setToken(userSession.getJwtToken());
    return Response.<LoginResponse>builder()
            .responsePayload(loginResponse)
            .resultCode(Constants.API_RESULT_SUCCESS)
            .build();
  }

  public String logoutUser(@RequestHeader("Authorization") String token) {
    if (token != null && token.startsWith("Bearer ")) {
      String jwt = token.substring(7);
      // Add the token to the blacklist in Redis
      // The expiration of the blacklist entry should match the token's original expiration
      long expiration = jwtService.extractExpiration(jwt).getTime() - System.currentTimeMillis();
      if (expiration > 0) {
        redisService.addTokenToBlacklist(jwt, expiration);
        return "Logged out successfully. Token blacklisted.";
      } else {
        return "Token is already expired or invalid.";
      }
    }
    return "Invalid token format.";
  }
}
