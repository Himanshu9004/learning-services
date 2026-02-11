package com.learning.user.service;

import com.learning.common.utility.ObjectMapperUtility;
import com.learning.user.dto.LearnerProfileRequest;
import com.learning.user.dto.LearnerProfileResponse;
import com.learning.user.dao.entity.LearnerProfile;
import com.learning.user.dao.repository.LearnerProfileRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class LearnerProfileService {

  @Autowired private LearnerProfileRepository learnerProfileRepository;

  public LearnerProfileResponse createLearnerProfile(LearnerProfileRequest request) {
    LearnerProfile learnerProfile = new LearnerProfile();
    ObjectMapperUtility.mapNonNullProperties(request, learnerProfile);
    learnerProfile = learnerProfileRepository.save(learnerProfile);
    LearnerProfileResponse learnerProfileResponse = new LearnerProfileResponse();
    ObjectMapperUtility.mapNonNullProperties(learnerProfile, learnerProfileResponse);
    return learnerProfileResponse;
  }

  public LearnerProfileResponse getLearnerProfile(Integer id) {
      LearnerProfile learnerProfile= learnerProfileRepository
        .findById(id)
        .orElseThrow(() -> new RuntimeException("Learner profile not found"));

      LearnerProfileResponse learnerProfileResponse = new LearnerProfileResponse();
      ObjectMapperUtility.mapNonNullProperties(learnerProfile, learnerProfileResponse);
      return learnerProfileResponse;
  }

  public LearnerProfileResponse updateLearnerProfile(Integer id, LearnerProfileRequest request) {
     LearnerProfile learnerProfile= learnerProfileRepository
              .findById(id)
              .orElseThrow(() -> new RuntimeException("Learner profile not found"));

      ObjectMapperUtility.mapNonNullProperties(request, learnerProfile);
    learnerProfile = learnerProfileRepository.save(learnerProfile);
    LearnerProfileResponse response = new LearnerProfileResponse();
    ObjectMapperUtility.mapNonNullProperties(learnerProfile, response);
    return response;
  }
}
