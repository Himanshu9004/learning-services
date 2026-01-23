package com.learning.auth.security.filter;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.concurrent.TimeUnit;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Component;

@RequiredArgsConstructor
@Component
public class RateLimitingFilter implements Filter {

  private static final int MAX_ATTEMPTS = 5;
  private static final long TIME_WINDOW = 60;

  private final RedisTemplate<String, String> redisTemplate;

  @Override
  public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
      throws IOException, ServletException {
    if (redisTemplate == null) {
      chain.doFilter(request, response);
      return;
    }
    HttpServletRequest req = (HttpServletRequest) request;
    String path = req.getRequestURI();
    if (path.equals("/login") || path.equals("/otp")) {
      String clientIp = req.getRemoteAddr();
      String key = "rl:" + path + ":" + clientIp;
      Long attempts = redisTemplate.opsForValue().increment(key);
      if (attempts == 1) {
        redisTemplate.expire(key, TIME_WINDOW, TimeUnit.SECONDS);
      }
      if (attempts > MAX_ATTEMPTS) {
        ((HttpServletResponse) response).setStatus(HttpServletResponse.SC_FORBIDDEN);
        response.getWriter().write("Too many attempts. Please try again later.");
        return;
      }
    }
    chain.doFilter(request, response);
  }
}
