package com.learning.user.service;

import com.learning.user.dto.InstructorProfileRequest;
import com.learning.user.dto.InstructorProfileResponse;
import com.learning.user.entity.InstructorProfileEntity;
import com.learning.user.repository.InstructorProfileRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class InstructorProfileService {

    @Autowired
    private InstructorProfileRepository repository;

    public InstructorProfileResponse createProfile(InstructorProfileRequest request) {
        if (repository.findByUserId(request.getUserId()).isPresent()) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Instructor profile already exists");
        }
        InstructorProfileEntity entity = toEntity(request);
        repository.save(entity);
        return toResponse(entity);
    }

    public InstructorProfileResponse updateProfile(String userId, InstructorProfileRequest request) {
        InstructorProfileEntity entity = repository.findByUserId(userId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Instructor profile not found"));
        updateEntity(entity, request);
        repository.save(entity);
        return toResponse(entity);
    }

    public InstructorProfileResponse getProfile(String userId) {
        InstructorProfileEntity entity = repository.findByUserId(userId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Instructor profile not found"));
        return toResponse(entity);
    }

    public List<InstructorProfileResponse> getAllProfiles() {
        return repository.findAll().stream().map(this::toResponse).collect(Collectors.toList());
    }

    public void deleteProfile(String userId) {
        InstructorProfileEntity entity = repository.findByUserId(userId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Instructor profile not found"));
        repository.delete(entity);
    }

    private InstructorProfileEntity toEntity(InstructorProfileRequest request) {
        InstructorProfileEntity entity = new InstructorProfileEntity();
        entity.setUserId(request.getUserId());
        entity.setHeadline(request.getHeadline());
        entity.setBiography(request.getBiography());
        entity.setIntroVideoUrl(request.getIntroVideoUrl());
        entity.setTotalExperienceYears(request.getTotalExperienceYears());
        entity.setQualifications(request.getQualifications());
        entity.setCurrentOrganization(request.getCurrentOrganization());
        entity.setExpertiseTags(request.getExpertiseTags());
        entity.setTeachingLanguages(request.getTeachingLanguages());
        entity.setTeachingMode(request.getTeachingMode());
        entity.setResumeUrl(request.getResumeUrl());
        entity.setLinkedinProfile(request.getLinkedinProfile());
        entity.setVerificationStatus(InstructorProfileEntity.VerificationStatus.valueOf(request.getVerificationStatus()));
        entity.setRejectionReason(request.getRejectionReason());
        entity.setIsFeatured(request.getIsFeatured());
        return entity;
    }

    private void updateEntity(InstructorProfileEntity entity, InstructorProfileRequest request) {
        if (request.getHeadline() != null) entity.setHeadline(request.getHeadline());
        if (request.getBiography() != null) entity.setBiography(request.getBiography());
        if (request.getIntroVideoUrl() != null) entity.setIntroVideoUrl(request.getIntroVideoUrl());
        if (request.getTotalExperienceYears() != null) entity.setTotalExperienceYears(request.getTotalExperienceYears());
        if (request.getQualifications() != null) entity.setQualifications(request.getQualifications());
        if (request.getCurrentOrganization() != null) entity.setCurrentOrganization(request.getCurrentOrganization());
        if (request.getExpertiseTags() != null) entity.setExpertiseTags(request.getExpertiseTags());
        if (request.getTeachingLanguages() != null) entity.setTeachingLanguages(request.getTeachingLanguages());
        if (request.getTeachingMode() != null) entity.setTeachingMode(request.getTeachingMode());
        if (request.getResumeUrl() != null) entity.setResumeUrl(request.getResumeUrl());
        if (request.getLinkedinProfile() != null) entity.setLinkedinProfile(request.getLinkedinProfile());
        if (request.getVerificationStatus() != null) entity.setVerificationStatus(InstructorProfileEntity.VerificationStatus.valueOf(request.getVerificationStatus()));
        if (request.getRejectionReason() != null) entity.setRejectionReason(request.getRejectionReason());
        if (request.getIsFeatured() != null) entity.setIsFeatured(request.getIsFeatured());
    }

    private InstructorProfileResponse toResponse(InstructorProfileEntity entity) {
        InstructorProfileResponse response = new InstructorProfileResponse();
        response.setUserId(entity.getUserId());
        response.setHeadline(entity.getHeadline());
        response.setBiography(entity.getBiography());
        response.setIntroVideoUrl(entity.getIntroVideoUrl());
        response.setTotalExperienceYears(entity.getTotalExperienceYears());
        response.setQualifications(entity.getQualifications());
        response.setCurrentOrganization(entity.getCurrentOrganization());
        response.setExpertiseTags(entity.getExpertiseTags());
        response.setTeachingLanguages(entity.getTeachingLanguages());
        response.setTeachingMode(entity.getTeachingMode());
        response.setResumeUrl(entity.getResumeUrl());
        response.setLinkedinProfile(entity.getLinkedinProfile());
        response.setVerificationStatus(entity.getVerificationStatus().name());
        response.setRejectionReason(entity.getRejectionReason());
        response.setIsFeatured(entity.getIsFeatured());
        return response;
    }
}
