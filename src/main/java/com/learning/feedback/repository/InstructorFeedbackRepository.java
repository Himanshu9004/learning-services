package com.learning.feedback.repository;

import com.learning.feedback.entity.InstructorFeedbackEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface InstructorFeedbackRepository extends JpaRepository<InstructorFeedbackEntity, Integer> {
}
