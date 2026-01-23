package com.learning.feedback.repository;

import com.learning.feedback.entity.LearnerFeedbackEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LearnerFeedbackRepository extends JpaRepository<LearnerFeedbackEntity, Integer> {
}
