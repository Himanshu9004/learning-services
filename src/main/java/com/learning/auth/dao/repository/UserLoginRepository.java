package com.learning.auth.dao.repository;

import com.learning.auth.dao.entity.UserLogin;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserLoginRepository extends JpaRepository<UserLogin, Integer> {
    Optional<UserLogin> findByUserId(String userId);
    boolean existsByUserId(String userId);
    Optional<UserLogin> findByPhoneNumber(String mobile);
    boolean existsByPhoneNumber(String mobile);
    boolean existsByEmail(String email);
}
