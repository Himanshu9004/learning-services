package com.learning.auth.service;

import com.learning.common.cache.RedisService;
import com.learning.auth.dao.entity.UserAuthEntity;
import com.learning.auth.dao.service.UserAuthDaoService;
import com.learning.auth.model.AuthRequest;
import com.learning.auth.model.AuthResponse;
import com.learning.auth.model.User;
import com.learning.auth.security.JwtService;
import com.learning.auth.security.providers.CustomAuthenticationProvider;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;

import java.util.Objects;

@Service
@RequiredArgsConstructor
public class LoginAuthService {

  private final UserAuthDaoService userAuthDaoService;
  private final JwtService jwtService;
  private final RedisService redisService;
  private final CustomAuthenticationProvider customAuthenticationProvider;

  public ResponseEntity<String> registerUser(@RequestBody AuthRequest authRequest) {
    if (Objects.nonNull(userAuthDaoService.userByUserId(authRequest.getUsername()))) {
      return ResponseEntity.status(HttpStatus.CONFLICT).body("Username already exists!");
    }
    UserAuthEntity newUser = new UserAuthEntity();
    newUser.setPhoneNumber(authRequest.getUsername());
 //   newUser.setPhoneNumber(passwordEncoder.encode(authRequest.getPassword()));
    //newUser.setRoles("USER"); // Default role
   // userAuthDaoService.(newUser);
    return ResponseEntity.ok("User registered successfully!");
  }

  public AuthResponse authenticateAndGetToken(@RequestBody User user) {
    return customAuthenticationProvider.authenticateAndGenerateToken(user);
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

  public String welcome() {
    return "Welcome to the protected endpoint!";
  }

  public String adminOnly() {
    return "Welcome, Admin! This is an admin-only area.";
  }
}
