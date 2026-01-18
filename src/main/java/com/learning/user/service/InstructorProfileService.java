package com.learning.user.service;

import com.learning.user.entity.InstructorProfileEntity;
import com.learning.auth.dao.entity.UserAuthEntity;
import com.learning.auth.dao.repository.UserAuthRepository;
import com.learning.common.domain.instructor.InstructorProfileData;
import com.learning.common.utility.ObjectMapperUtility;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

@Service
public class InstructorProfileService {
    @Autowired
    private InstructorProfileDaoService daoService;
    @Autowired
    private UserAuthRepository userAuthRepository;

    public InstructorProfileData createOrUpdateProfile(InstructorProfileData dto) {
        // Step 1: Validate instructorId and phone number in userAuth
        UserAuthEntity userAuth = userAuthRepository.findByUserId(String.valueOf(dto.getInstructorId()));
        if (userAuth == null || !userAuth.getPhoneNumber().equals(dto.getPhoneNumber())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "InstructorId and phone number must exist and match in userAuth");
        }

        // Step 2: Check if instructor profile exists by instructorId and phone number
        Optional<InstructorProfileEntity> existingProfile = daoService.findByInstructorId(dto.getInstructorId())
            .filter(profile -> profile.getPhoneNumber().equals(dto.getPhoneNumber()));

        InstructorProfileEntity profile;
        if (existingProfile.isEmpty()) {
            // Step 3: Create new instructor profile and update userAuth
            profile = toEntity(dto);
            // Uniqueness checks (merged with OR statement)
            boolean emailExists = daoService.findByEmail(profile.getEmail()).isPresent();
            boolean phoneExists = daoService.findByPhoneNumber(profile.getPhoneNumber()).isPresent();
            if (emailExists || phoneExists) {
                throw new ResponseStatusException(HttpStatus.CONFLICT, emailExists ? "Email already exists" : "Phone number already exists");
            }
        } else {
            // Step 3: Update existing instructor profile and userAuth
            profile = existingProfile.get();
            ObjectMapperUtility.copyNonNullProperties(dto, profile);
        }
        InstructorProfileEntity saved = daoService.save(profile);
        // Update userauth
        userAuth.setName(saved.getDisplayName());
        userAuth.setPhoneNumber(saved.getPhoneNumber());
        userAuth.setEmail(saved.getEmail());
        userAuthRepository.save(userAuth);
        return toDTO(saved);
    }

    public List<InstructorProfileData> getAllProfiles() {
        return daoService.findAll().stream().map(this::toDTO).toList();
    }

    public Optional<InstructorProfileData> getProfileById(Long id) {
        return daoService.findById(id).map(this::toDTO);
    }

    public void softDeleteProfile(Long id) {
        daoService.softDelete(id);
    }

    private InstructorProfileEntity toEntity(InstructorProfileData dto) {
        InstructorProfileEntity entity = new InstructorProfileEntity();
        ObjectMapperUtility.copyNonNullProperties(dto, entity);
        return entity;
    }

    private InstructorProfileData toDTO(InstructorProfileEntity entity) {
        InstructorProfileData dto = new InstructorProfileData();
        ObjectMapperUtility.copyNonNullProperties(entity, dto);
        return dto;
    }
}
