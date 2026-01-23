package com.learning.enrollment.repository;

import com.learning.enrollment.entity.SessionRecordingEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SessionRecordingRepository extends JpaRepository<SessionRecordingEntity, Long> {
}
