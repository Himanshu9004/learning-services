package com.learning.user.dao.repository;

import com.learning.user.dao.entity.InstructorStats;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface InstructorStatRepository extends JpaRepository<InstructorStats, String> {
}
