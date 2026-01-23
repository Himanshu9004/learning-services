package com.learning.enrollment.repository;

import com.learning.enrollment.entity.BatchInstructorEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BatchInstructorRepository extends JpaRepository<BatchInstructorEntity, Long> {
}
