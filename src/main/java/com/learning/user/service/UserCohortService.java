package com.learning.user.service;

import com.learning.common.utility.ObjectMapperUtility;
import com.learning.user.dao.entity.UserCohort;
import com.learning.user.dao.repository.UserCohortRepository;
import com.learning.user.dto.UserCohortRequest;
import com.learning.user.dto.UserCohortResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@RequiredArgsConstructor
@Service
public class UserCohortService {

    private final UserCohortRepository userCohortRepository;

    public UserCohortResponse createUserCohort(UserCohortRequest request) {
        UserCohort userCohort = ObjectMapperUtility.mapNonNullProperties(request, UserCohort.class);
        UserCohort savedUserCohort = userCohortRepository.save(userCohort);
        return mapToResponse(savedUserCohort);
    }

    public List<UserCohortResponse> getAllUserCohorts() {
        return userCohortRepository.findAll().stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public UserCohortResponse getUserCohortById(Long id) {
        UserCohort userCohort = userCohortRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User Cohort not found with id: " + id));
        return mapToResponse(userCohort);
    }

    public UserCohortResponse updateUserCohort(Long id, UserCohortRequest request) {
        UserCohort userCohort = userCohortRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User Cohort not found with id: " + id));
        ObjectMapperUtility.mapNonNullProperties(request, userCohort);
        UserCohort updatedUserCohort = userCohortRepository.save(userCohort);
        return mapToResponse(updatedUserCohort);
    }

    public void deleteUserCohort(Long id) {
        if (!userCohortRepository.existsById(id)) {
            throw new RuntimeException("User Cohort not found with id: " + id);
        }
        userCohortRepository.deleteById(id);
    }

    public List<UserCohortResponse> getUserCohortsByUserId(String userId) {
        return userCohortRepository.findByUserId(userId).stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public UserCohortResponse getPrimaryUserCohort(String userId) {
        UserCohort userCohort = userCohortRepository.findByUserIdAndIsPrimary(userId, true)
                .orElseThrow(() -> new RuntimeException("Primary cohort not found for user: " + userId));
        return mapToResponse(userCohort);
    }

    public void setPrimaryUserCohort(String userId, Long cohortId) {
        // Remove primary status from any existing primary cohorts
        List<UserCohort> userCohorts = userCohortRepository.findByUserId(userId);
        userCohorts.stream()
                .filter(uc -> uc.getIsPrimary() != null && uc.getIsPrimary())
                .forEach(uc -> {
                    uc.setIsPrimary(false);
                    userCohortRepository.save(uc);
                });

        // Set the new primary cohort
        UserCohort userCohort = userCohortRepository.findById(cohortId)
                .orElseThrow(() -> new RuntimeException("User Cohort not found with id: " + cohortId));
        if (!userCohort.getUserId().equals(userId)) {
            throw new RuntimeException("User Cohort does not belong to this user");
        }
        userCohort.setIsPrimary(true);
        userCohortRepository.save(userCohort);
    }

    private UserCohortResponse mapToResponse(UserCohort userCohort) {
        return ObjectMapperUtility.mapNonNullProperties(userCohort, UserCohortResponse.class);
    }
}

