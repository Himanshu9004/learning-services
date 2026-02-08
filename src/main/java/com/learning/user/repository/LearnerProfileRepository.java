package com.learning.user.repository;

import com.learning.user.entity.LearnerProfile;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LearnerProfileRepository extends JpaRepository<LearnerProfile, Integer> {
}
