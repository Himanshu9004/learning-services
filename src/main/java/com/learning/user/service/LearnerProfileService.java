package com.learning.user.service;

import com.learning.user.dto.LearnerProfileRequest;
import com.learning.user.entity.LearnerProfile;
import com.learning.user.repository.LearnerProfileRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

@Service
public class LearnerProfileService {

    @Autowired
    private LearnerProfileRepository learnerProfileRepository;

    public LearnerProfile createLearnerProfile(LearnerProfileRequest request) {
        LearnerProfile learnerProfile = new LearnerProfile();
        if (StringUtils.hasText(request.getUserId())) {
            learnerProfile.setUserId(request.getUserId());
        }
        if (StringUtils.hasText(request.getProfileTag())) {
            learnerProfile.setProfileTag(request.getProfileTag());
        }
        if (StringUtils.hasText(request.getName())) {
            learnerProfile.setName(request.getName());
        }
        // Map other fields similarly
        return learnerProfileRepository.save(learnerProfile);
    }

    public LearnerProfile getLearnerProfile(Long id) {
        return learnerProfileRepository.findById(id).orElseThrow(() -> new RuntimeException("Learner profile not found"));
    }

    public LearnerProfile updateLearnerProfile(Long id, LearnerProfileRequest request) {
        LearnerProfile learnerProfile = getLearnerProfile(id);
        if (StringUtils.hasText(request.getProfileTag())) {
            learnerProfile.setProfileTag(request.getProfileTag());
        }
        if (StringUtils.hasText(request.getName())) {
            learnerProfile.setName(request.getName());
        }
        // Map other fields similarly
        return learnerProfileRepository.save(learnerProfile);
    }

    public void deleteLearnerProfile(Long id) {
        learnerProfileRepository.deleteById(id);
    }

    public void setLearnerProfileActiveStatus(Long id, boolean isActive) {
        LearnerProfile learnerProfile = getLearnerProfile(id);
        learnerProfile.setIsActive(isActive);
        learnerProfileRepository.save(learnerProfile);
    }
}
