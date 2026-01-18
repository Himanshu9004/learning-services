package com.learning.auth.dao.repository;

import com.learning.auth.dao.entity.UserAuthEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserAuthRepository extends JpaRepository<UserAuthEntity,String> {
  //UserAuthEntity findByToken(String a uthToken);

  UserAuthEntity findByPhoneNumber(String phoneNumber);

  UserAuthEntity findByUserId(String userId);
}
