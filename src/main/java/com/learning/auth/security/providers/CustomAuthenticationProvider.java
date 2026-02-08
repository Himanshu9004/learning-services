package com.learning.auth.security.providers;

import com.learning.auth.model.auth.AuthResponse;
import com.learning.auth.model.auth.UserAuth;
import com.learning.auth.security.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class CustomAuthenticationProvider {

  private final AuthenticationManager authenticationManager;
  private final JwtService jwtService;

  public AuthResponse authenticateAndGenerateToken(UserAuth user) {
    Authentication authentication =
        authenticationManager.authenticate(
            new UsernamePasswordAuthenticationToken(
                    user.getPhoneNumber(), user.getPhoneNumber()));

    if (authentication.isAuthenticated()) {
      String token = jwtService.generateToken(user);
      return new AuthResponse(token, "Login successful!");
    } else {
      throw new UsernameNotFoundException("Invalid user request!");
    }
  }
}

