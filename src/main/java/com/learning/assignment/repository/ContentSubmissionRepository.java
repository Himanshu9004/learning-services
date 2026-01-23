package com.learning.assignment.repository;

import com.learning.assignment.entity.ContentSubmissionEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ContentSubmissionRepository extends JpaRepository<ContentSubmissionEntity, Integer> {
}
