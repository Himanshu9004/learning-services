package com.learning.user.service;

import com.learning.auth.security.AuthTokenService;
import com.learning.common.utility.ObjectMapperUtility;
import com.learning.configure.service.FileUploaderService;
import com.learning.user.dto.UserProfileRequest;
import com.learning.user.dto.UserProfileResponse;
import com.learning.user.dao.entity.UserProfile;
import com.learning.user.dao.repository.UserProfileRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import org.springframework.web.server.ResponseStatusException;

@RequiredArgsConstructor
@Service
public class UserProfileService {

  private final AuthTokenService authTokenService;

  private final UserProfileRepository profileRepository;
  private final FileUploaderService fileUploaderService;

  public UserProfileResponse createOrUpdateProfile(UserProfileRequest request) throws Exception {
    UserProfile entity =
        profileRepository.findById(authTokenService.getUserId()).orElseGet(UserProfile::new);
    request.setUsername(request.getFirstName() + " " + request.getLastName());
    if (!StringUtils.hasText(entity.getUserId())) entity.setUserId(authTokenService.getUserId());
    // Use a mapper utility to copy non-null properties
    ObjectMapperUtility.mapNonNullProperties(request, entity);

    UserProfile savedEntity = profileRepository.save(entity);
    UserProfileResponse response = new UserProfileResponse();
    BeanUtils.copyProperties(savedEntity, response);
      if (StringUtils.hasLength(response.getProfilePic()))
          response.setProfilePic(
                  fileUploaderService.generatePresignedUrl(response.getProfilePic(), 7 * 24 * 60));
    return response;
  }

  public String updateProfilePic(String userId, String filePath) throws Exception {
    UserProfile userProfile =
        profileRepository
            .findById(userId)
            .orElseThrow(
                () -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Profile not found"));

    userProfile.setProfilePic(filePath);
    profileRepository.save(userProfile);
    return "Profile picture updated successfully";
  }

  public UserProfileResponse getProfile(String userId) throws Exception {
    UserProfile entity =
        profileRepository
            .findById(userId)
            .orElseThrow(
                () -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Profile not found"));
    UserProfileResponse response = new UserProfileResponse();
    BeanUtils.copyProperties(entity, response);
    if (StringUtils.hasLength(response.getProfilePic()))
      response.setProfilePic(
          fileUploaderService.generatePresignedUrl(response.getProfilePic(), 7 * 24 * 60));

    return response;
  }

  public void deleteProfile(String userId) {
    UserProfile entity =
        profileRepository
            .findById(userId)
            .orElseThrow(
                () -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Profile not found"));
    profileRepository.delete(entity);
  }
}
