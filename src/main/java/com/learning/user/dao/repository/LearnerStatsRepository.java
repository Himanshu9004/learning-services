package com.learning.user.dao.repository;

import com.learning.user.dao.entity.LearnerStats;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LearnerStatsRepository extends JpaRepository<LearnerStats, Long> {
}
