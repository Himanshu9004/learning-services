package com.learning.auth.service;

import com.learning.auth.dao.entity.UserLoginEntity;
import com.learning.auth.dao.repository.UserLoginRepository;
import com.learning.auth.model.auth.UserAuth;
import com.learning.auth.model.auth.UserRequest;
import com.learning.auth.model.auth.UserResponse;
import com.learning.auth.security.JwtService;
import com.learning.auth.utility.Utility;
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
        if (req.getMobile() == null || req.getMobile().isBlank()) throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "mobile required");
        if (userRepository.existsByMobile(req.getMobile())) throw new ResponseStatusException(HttpStatus.CONFLICT, "mobile already exists");
        if (req.getEmail() != null && userRepository.existsByEmail(req.getEmail())) throw new ResponseStatusException(HttpStatus.CONFLICT, "email already exists");

        UserLoginEntity e = new UserLoginEntity();
        BeanUtils.copyProperties(req, e);
        e.setIsActive(true);
        UserLoginEntity saved = userRepository.save(e);
        return entityToResponse(saved);
    }


    public UserAuth createUserIfMissing(String mobile) {
        UserLoginEntity userLoginEntity = userRepository.findByMobile(mobile).orElse(null);
        if (Objects.nonNull(userLoginEntity)) return this.buildUserAuth(userLoginEntity);
        UserRequest userRequest = UserRequest.builder().mobile(mobile).userId(UUID.randomUUID().toString()).build();
         this.createUser(userRequest);
        return this.buildUserAuth(userRepository.findByMobile(mobile).get());
    }

    public UserResponse getUserById(String userId) {
        UserLoginEntity userLoginEntity = userRepository.findByUserId(userId).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "user not found"));
        UserResponse userResponse = new UserResponse();
        BeanUtils.copyProperties(userLoginEntity, userResponse);
        return userResponse;
    }

    public List<UserResponse> listAll() {
        return userRepository.findAll().stream().map(this::entityToResponse).collect(Collectors.toList());
    }

    public UserResponse updateUser(String userId, UserRequest req) {
        UserLoginEntity e = userRepository.findByUserId(userId).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "user not found"));
        if (req.getMobile() != null && !req.getMobile().equals(e.getMobile())) {
            if (userRepository.existsByMobile(req.getMobile())) throw new ResponseStatusException(HttpStatus.CONFLICT, "mobile already exists");
            e.setMobile(req.getMobile());
        }
        if (req.getEmail() != null && !req.getEmail().equals(e.getEmail())) {
            if (userRepository.existsByEmail(req.getEmail())) throw new ResponseStatusException(HttpStatus.CONFLICT, "email already exists");
            e.setEmail(req.getEmail());
        }
        e.setUpdatedAt(LocalDateTime.now());
        UserLoginEntity saved = userRepository.save(e);
        return entityToResponse(saved);
    }

  public void deleteUserById(String userId) {
    UserLoginEntity e =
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

    private UserResponse entityToResponse(UserLoginEntity e) {
        UserResponse r = new UserResponse();
        BeanUtils.copyProperties(e, r);
        return r;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        // todo need to add roles and authorities
        UserLoginEntity userEntity = userRepository.findByMobile(username).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "user not found"));
        return buildUserAuth(userEntity);
    }

    public UserAuth buildUserAuth(UserLoginEntity userEntity){
        // todo need to add roles and authorities
       return Utility.modelMapper.map(userEntity, UserAuth.class);
    }
}
