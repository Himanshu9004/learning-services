package com.learning.auth.service;


import com.learning.auth.dao.entity.UserAuthEntity;
import com.learning.auth.dao.service.UserAuthDaoService;
import com.learning.auth.model.User;
import com.learning.auth.utility.Utility;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
public class UserAuthService implements UserDetailsService {

  private final UserAuthDaoService userDaoService;

  public User createUser(User userRequest) {
    return userDaoService.createUser(userRequest);
  }

  public User userByPhoneNumber(String phoneNumber) {
    UserAuthEntity userAuthEntity = userDaoService.userByPhoneNumber(phoneNumber);
    if (userAuthEntity == null) return null;
    return Utility.modelMapper.map(userAuthEntity, User.class);
  }

  public User userByUserId(String userId) {
    UserAuthEntity userAuthEntity = userDaoService.userByUserId(userId);
    if (userAuthEntity == null) return null;
    return Utility.modelMapper.map(userAuthEntity, User.class);
  }

  @Override
  public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
    return userByPhoneNumber(username);
  }
}
