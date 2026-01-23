package com.learning.user.service;

import com.learning.user.dto.ProfileRequest;
import com.learning.user.dto.ProfileResponse;
import com.learning.user.entity.UserProfileEntity;
import com.learning.user.repository.UserProfileRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@RequiredArgsConstructor
@Service
public class UserProfileService {

    private final UserProfileRepository profileRepository;

    public ProfileResponse createOrUpdateProfile(ProfileRequest request) {
        UserProfileEntity entity = profileRepository.findByUserId(request.getUserId()).orElseGet(UserProfileEntity::new);
        BeanUtils.copyProperties(request, entity);
        UserProfileEntity savedEntity = profileRepository.save(entity);
        ProfileResponse response = new ProfileResponse();
        BeanUtils.copyProperties(savedEntity, response);
        return response;
    }

    public ProfileResponse getProfile(String userId) {
        UserProfileEntity entity = profileRepository.findByUserId(userId).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Profile not found"));
        ProfileResponse response = new ProfileResponse();
        BeanUtils.copyProperties(entity, response);
        return response;
    }

    public void deleteProfile(String userId) {
        UserProfileEntity entity = profileRepository.findByUserId(userId).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Profile not found"));
        profileRepository.delete(entity);
    }
}