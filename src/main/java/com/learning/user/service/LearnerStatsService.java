package com.learning.user.service;

import com.learning.user.dto.LearnerStatsRequest;
import com.learning.user.dao.entity.LearnerStats;
import com.learning.user.dao.repository.LearnerStatsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class LearnerStatsService {

    @Autowired
    private LearnerStatsRepository learnerStatsRepository;

    public LearnerStats getLearnerStats(Long learnerId) {
        return learnerStatsRepository.findById(learnerId).orElseThrow(() -> new RuntimeException("Learner stats not found"));
    }

    public LearnerStats createLearnerStats(LearnerStatsRequest request) {
        LearnerStats learnerStats = new LearnerStats();
        // Map fields from request to entity
        return learnerStatsRepository.save(learnerStats);
    }

    public LearnerStats updateLearnerStats(Long learnerId, LearnerStatsRequest request) {
        LearnerStats learnerStats = getLearnerStats(learnerId);
        // Update fields from request to entity
        return learnerStatsRepository.save(learnerStats);
    }

    public void deleteLearnerStats(Long learnerId) {
        learnerStatsRepository.deleteById(learnerId);
    }
}
