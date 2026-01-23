package com.learning.user.repository;

import com.learning.user.entity.LearnerStats;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LearnerStatsRepository extends JpaRepository<LearnerStats, Long> {
}
