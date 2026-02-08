package com.learning.auth.service;

import com.learning.auth.dao.entity.UserLogin;
import com.learning.auth.dao.repository.UserLoginRepository;
import com.learning.auth.model.auth.UserAuth;
import com.learning.auth.model.auth.UserRequest;
import com.learning.auth.model.auth.UserResponse;
import com.learning.auth.security.JwtService;
import com.learning.common.utility.AuthUtility;
import com.learning.common.utility.ObjectMapperUtility;
import com.learning.common.cache.RedisService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import java.util.stream.Collectors;

@RequiredArgsConstructor
@Service
public class UserLoginService implements UserDetailsService {

  private final UserLoginRepository userRepository;
  private final JwtService jwtService;
  private final RedisService redisService;

  // User CRUD
  public UserResponse createUser(UserRequest req) {
    if (req.getPhoneNumber() == null || req.getPhoneNumber().isBlank())
      throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "mobile required");
    if (userRepository.existsByPhoneNumber(req.getPhoneNumber()))
      throw new ResponseStatusException(HttpStatus.CONFLICT, "mobile already exists");
    if (req.getEmail() != null && userRepository.existsByEmail(req.getEmail()))
      throw new ResponseStatusException(HttpStatus.CONFLICT, "email already exists");

    UserLogin userLogin = new UserLogin();
    ObjectMapperUtility.mapNonNullProperties(req, userLogin);
    userLogin.setIsActive(true);
    userLogin.setUserType("LEARNER");
    userLogin.setLastLoginAt(LocalDateTime.now());
    UserLogin saved = userRepository.save(userLogin);
    return entityToResponse(saved);
  }

  public UserAuth createUserIfMissing(String mobile, boolean whatsAppEnabled) {
    UserLogin userLogin = userRepository.findByPhoneNumber(mobile).orElse(null);
    if (Objects.nonNull(userLogin)) {
      userLogin.setLastLoginAt(LocalDateTime.now());
      userRepository.save(userLogin);
      return this.buildUserAuth(userLogin);
    }
    UserRequest userRequest =
        UserRequest.builder()
            .phoneNumber(mobile)
            .userId(AuthUtility.generateUserId(mobile))
            .whatsAppEnabled(whatsAppEnabled)
            .build();
    this.createUser(userRequest);
    return this.buildUserAuth(userRepository.findByPhoneNumber(mobile).orElse(null));
  }

  public UserResponse getUserById(String userId) {
    UserLogin userLogin =
        userRepository
            .findByUserId(userId)
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "user not found"));
    UserResponse userResponse = new UserResponse();
    BeanUtils.copyProperties(userLogin, userResponse);
    return userResponse;
  }

  public List<UserResponse> listAll() {
    return userRepository.findAll().stream()
        .map(this::entityToResponse)
        .collect(Collectors.toList());
  }

  public UserResponse updateUser(String userId, UserRequest req) {
    UserLogin userLogin =
        userRepository
            .findByUserId(userId)
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "user not found"));
    if (req.getPhoneNumber() != null && !req.getPhoneNumber().equals(userLogin.getPhoneNumber())) {
      if (userRepository.existsByPhoneNumber(req.getPhoneNumber()))
        throw new ResponseStatusException(HttpStatus.CONFLICT, "mobile already exists");
      userLogin.setPhoneNumber(req.getPhoneNumber());
    }
    if (req.getEmail() != null && !req.getEmail().equals(userLogin.getEmail())) {
      if (userRepository.existsByEmail(req.getEmail()))
        throw new ResponseStatusException(HttpStatus.CONFLICT, "email already exists");
      userLogin.setEmail(req.getEmail());
    }
    if (req.getUserType() != null) userLogin.setUserType(req.getUserType());

    userRepository.save(userLogin);
    return entityToResponse(userLogin);
  }

  public void deleteUserById(String userId) {
    UserLogin e =
        userRepository
            .findByUserId(userId)
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "user not found"));
    userRepository.delete(e);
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

  private UserResponse entityToResponse(UserLogin e) {
    UserResponse r = new UserResponse();
    BeanUtils.copyProperties(e, r);
    return r;
  }

  @Override
  public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
    // todo need to add roles and authorities
    UserLogin userLogin =
        userRepository
            .findByPhoneNumber(username)
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "user not found"));
    return buildUserAuth(userLogin);
  }

  public UserAuth buildUserAuth(UserLogin userLogin) {
    // todo need to add roles and authorities
    UserAuth userAuth = new UserAuth();
    ObjectMapperUtility.mapNonNullProperties(userLogin, userAuth);
    return userAuth;
  }
}
