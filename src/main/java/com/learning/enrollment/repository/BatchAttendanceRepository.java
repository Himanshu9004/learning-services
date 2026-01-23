package com.learning.enrollment.repository;

import com.learning.enrollment.entity.BatchAttendanceEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BatchAttendanceRepository extends JpaRepository<BatchAttendanceEntity, Long> {
}
