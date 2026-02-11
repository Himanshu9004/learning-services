package com.learning.user.dao.repository;

import com.learning.user.dao.entity.LearnerProfile;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LearnerProfileRepository extends JpaRepository<LearnerProfile, Integer> {
}
