package com.learning.auth.dao.repository;

import com.learning.auth.dao.entity.UserLoginEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserLoginRepository extends JpaRepository<UserLoginEntity, Integer> {
    Optional<UserLoginEntity> findByUserId(String userId);
    boolean existsByUserId(String userId);
    Optional<UserLoginEntity> findByMobile(String mobile);
    boolean existsByMobile(String mobile);
    boolean existsByEmail(String email);
}
