package com.learning.user.repository;

import com.learning.user.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<UserEntity, Integer> {
    Optional<UserEntity> findByMobile(String mobile);
    Optional<UserEntity> findByEmail(String email);
    boolean existsByMobile(String mobile);
    boolean existsByEmail(String email);
}

