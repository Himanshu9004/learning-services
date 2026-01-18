package com.learning.user.repository;

import com.learning.user.entity.UserRoleEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRoleRepository extends JpaRepository<UserRoleEntity, Integer> {
    List<UserRoleEntity> findByUserId(Integer userId);
    Optional<UserRoleEntity> findByUserIdAndRoleId(Integer userId, Integer roleId);
}

