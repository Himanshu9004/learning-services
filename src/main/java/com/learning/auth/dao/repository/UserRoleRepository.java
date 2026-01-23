package com.learning.auth.dao.repository;

import com.learning.auth.dao.entity.UserRoleEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRoleRepository extends JpaRepository<UserRoleEntity, Integer> {
    List<UserRoleEntity> findByUserId(String userId);
    Optional<UserRoleEntity> findByUserIdAndRoleId(String userId, Integer roleId);
}
