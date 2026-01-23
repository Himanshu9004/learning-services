package com.learning.auth.security.filter;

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

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

@Component
public class JwtAuthFilter extends OncePerRequestFilter {

  @Autowired private JwtService jwtService;

  @Autowired private UserLoginService userLoginService;

  @Autowired private RedisService redisService; // Inject RedisService to check blacklist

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
    String authHeader = request.getHeader("Authorization");
    String token = null;
    String username = null;

    // Check if Authorization header exists and starts with "Bearer "
    if (authHeader != null && authHeader.startsWith("Bearer ")) {
      token = authHeader.substring(7); // Extract the actual token
      try {
        username = jwtService.extractUsername(token); // Extract username from token
      } catch (Exception e) {
        // Log token parsing errors (e.g., malformed token, expired token)
        logger.error("Error parsing JWT token: " + e.getMessage());
        // Do not throw, let Spring Security handle unauthorized access later if needed
      }
    }

    // If username is extracted and no authentication is currently set in SecurityContext
    if (username != null && SecurityContextHolder.getContext().getAuthentication() == null) {
      // Load user details from the database (or cache)
      UserAuth user = (UserAuth) userLoginService.loadUserByUsername(username);

      // Validate the token: check against user details and ensure it's not blacklisted
      if (jwtService.validateToken(token, user.getUsername())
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
        logger.warn("JWT token validation failed or token is blacklisted for user: " + username);
      }
    }
    // Continue with the filter chain
    filterChain.doFilter(request, response);
  }
}
