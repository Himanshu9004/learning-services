package com.learning.auth.dao.service;

import com.learning.auth.dao.entity.UserAuthEntity;
import com.learning.auth.dao.repository.UserAuthRepository;
import com.learning.auth.exception.UsersExceptions;
import com.learning.auth.model.User;
import com.learning.auth.utility.Utility;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import java.util.UUID;

@RequiredArgsConstructor
@Service
public class UserAuthDaoService {

   private final UserAuthRepository userRepository;
   private final Utility utility;

  public User createUser(User user) throws UsersExceptions {
    if(!StringUtils.hasText(user.getUserId())) {
      user.setUserId(UUID.randomUUID().toString());
    }
    UserAuthEntity userAuthEntity = Utility.modelMapper.map(user, UserAuthEntity.class);
    return updateUserAuthEntityAndSave(userAuthEntity);
  }


  public UserAuthEntity userByPhoneNumber(String phoneNumber) throws UsersExceptions {
    // Logic to retrieve a user by phone number
    return userRepository.findByPhoneNumber(phoneNumber);

  }

  public UserAuthEntity userByUserId(String userId) throws UsersExceptions {
    return userRepository.findByUserId(userId);

  }

  @Transactional
  private User updateUserAuthEntityAndSave(UserAuthEntity userAuthEntity) {
    UserAuthEntity dbUserAuthEntity =
        userRepository.findByPhoneNumber(userAuthEntity.getPhoneNumber());
    dbUserAuthEntity=dbUserAuthEntity == null? userAuthEntity: utility.copyNonNullProperties(userAuthEntity, dbUserAuthEntity,null);

    dbUserAuthEntity.setCreatedBy(dbUserAuthEntity.getPhoneNumber());
    dbUserAuthEntity=userRepository.save(dbUserAuthEntity);
    return Utility.modelMapper.map(dbUserAuthEntity, User.class);
  }
}
