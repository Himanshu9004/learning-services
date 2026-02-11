package com.learning.user.dao.repository;

import com.learning.user.dao.entity.UserCohort;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserCohortRepository extends JpaRepository<UserCohort, Long> {
    List<UserCohort> findByUserId(String userId);
    Optional<UserCohort> findByUserIdAndIsPrimary(String userId, Boolean isPrimary);
}

