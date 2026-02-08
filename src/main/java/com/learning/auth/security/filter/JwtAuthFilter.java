package com.learning.auth.security.filter;

import com.learning.auth.security.AuthTokenService;
import com.learning.auth.service.UserLoginService;
import com.learning.common.cache.RedisService;
import com.learning.auth.model.auth.UserAuth;
import com.learning.auth.security.JwtService;
import jakarta.annotation.Nonnull;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

@Component
@RequiredArgsConstructor
public class JwtAuthFilter extends OncePerRequestFilter {

  private final AuthTokenService authTokenService; // Inject RedisService to check blacklist

  /**
   * This filter intercepts incoming requests to validate JWT tokens. It extracts the token,
   * validates it, and sets the authentication context.
   */
  @Override
  protected void doFilterInternal(
      HttpServletRequest request,
      @Nonnull HttpServletResponse response,
      @Nonnull FilterChain filterChain)
      throws ServletException, IOException {

    authTokenService.validateToken(request);
    // Continue with the filter chain
    filterChain.doFilter(request, response);
  }
}
