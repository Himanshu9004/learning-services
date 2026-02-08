package com.learning.auth.security;

import com.learning.auth.model.auth.UserAuth;
import com.learning.auth.service.UserLoginService;
import com.learning.common.cache.RedisService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Service;

import java.util.Objects;

@Slf4j
@Service
@RequiredArgsConstructor
public class AuthTokenService {

  private final JwtService jwtService;
  private final UserLoginService userLoginService;
  private final RedisService redisService; // Inject RedisService to check blacklist

  /** Retrieves the UserAuth object based on the authentication token in the request header. */
  public void validateToken(HttpServletRequest request) {
      String authHeader = request.getHeader("Authorization");
    String token = null;
    String username = null;
    // Check if Authorization header exists and starts with "Bearer "
    if (authHeader != null && authHeader.startsWith("Bearer ")) {
      token = authHeader.substring(7); // Extract the actual token
      try {
        username = jwtService.extractPhoneNumber(token); // Extract username from token
      } catch (Exception e) {
        // Log token parsing errors (e.g., malformed token, expired token)
        log.error("Error parsing JWT token: {}", e.getMessage());
        // Do not throw, let Spring Security handle unauthorized access later if needed
      }
    }

    // If username is extracted and no authentication is currently set in SecurityContext
    if (username != null && SecurityContextHolder.getContext().getAuthentication() == null) {
      // Load user details from the database (or cache)
      UserAuth user = (UserAuth) userLoginService.loadUserByUsername(username);

      // Validate the token: check against user details and ensure it's not blacklisted
      if (jwtService.validateToken(token, user.getPhoneNumber())
          && !redisService.isTokenBlacklisted(token)) {
        // Create an authentication token
        UsernamePasswordAuthenticationToken authToken =
            new UsernamePasswordAuthenticationToken(
                user, null, user.getAuthorities()); // Assuming USER role, adjust as necessary
        // Set authentication details from the request
        authToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
        // Set the authentication in the SecurityContextHolder
        SecurityContextHolder.getContext().setAuthentication(authToken);
      } else {
        log.warn("JWT token validation failed or token is blacklisted for user: " + username);
      }
    }
  }

  public UserAuth userAuthDetails() {
    UserAuth user = null;
    try {
      Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
      user = (UserAuth) authentication.getPrincipal();
    } catch (Exception exception) {
      log.error("Error retrieving user from SecurityContext: {}", exception.getMessage());
    }
    return user;
  }

    public String getUserId() {
        UserAuth user = userAuthDetails();
        if(Objects.nonNull(user)) return user.getUserId();
        return null;
    }

    public String getUserMobile() {
        UserAuth user = userAuthDetails();
        if(Objects.nonNull(user)) return user.getPhoneNumber();
        return null;
    }
}
