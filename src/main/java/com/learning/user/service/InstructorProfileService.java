package com.learning.user.service;

import com.learning.auth.security.AuthTokenService;
import com.learning.user.dto.InstructorProfileRequest;
import com.learning.user.dto.InstructorProfileResponse;
import com.learning.user.dao.entity.InstructorProfile;
import com.learning.user.dao.repository.InstructorProfileRepository;
import com.learning.common.utility.ObjectMapperUtility;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.stream.Collectors;

@RequiredArgsConstructor
@Service
public class InstructorProfileService {

  private final InstructorProfileRepository repository;
  private final AuthTokenService authTokenService;

  public InstructorProfileResponse createProfile(InstructorProfileRequest request) {
    if (repository.findByUserId(authTokenService.getUserId()).isPresent()) {
      throw new ResponseStatusException(HttpStatus.CONFLICT, "Instructor profile already exists");
    }
    InstructorProfile entity = toEntity(request);
    repository.save(entity);
    return toResponse(entity);
  }

  public InstructorProfileResponse updateProfile(String userId, InstructorProfileRequest request) {
    InstructorProfile entity =
        repository
            .findByUserId(userId)
            .orElseThrow(
                () ->
                    new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Instructor profile not found"));
    updateEntity(entity, request);
    repository.save(entity);
    return toResponse(entity);
  }

  public InstructorProfileResponse getProfile(String userId) {
    InstructorProfile entity =
        repository
            .findByUserId(userId)
            .orElseThrow(
                () ->
                    new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Instructor profile not found"));
    return toResponse(entity);
  }

  public List<InstructorProfileResponse> getAllProfiles() {
    return repository.findAll().stream().map(this::toResponse).collect(Collectors.toList());
  }

  public void deleteProfile(String userId) {
    InstructorProfile entity =
        repository
            .findByUserId(userId)
            .orElseThrow(
                () ->
                    new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Instructor profile not found"));
    repository.delete(entity);
  }

  private InstructorProfile toEntity(InstructorProfileRequest request) {
    InstructorProfile entity = new InstructorProfile();
    ObjectMapperUtility.mapNonNullProperties(request, entity);
    return entity;
  }

  private void updateEntity(InstructorProfile entity, InstructorProfileRequest request) {
    ObjectMapperUtility.mapNonNullProperties(request, entity);
  }

  private InstructorProfileResponse toResponse(InstructorProfile entity) {
    InstructorProfileResponse response = new InstructorProfileResponse();
    ObjectMapperUtility.mapNonNullProperties(entity, response);
    return response;
  }
}
