package com.learning.enrollment.repository;

import com.learning.enrollment.entity.LearnerEnrollmentEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LearnerEnrollmentRepository extends JpaRepository<LearnerEnrollmentEntity, Long> {
}
