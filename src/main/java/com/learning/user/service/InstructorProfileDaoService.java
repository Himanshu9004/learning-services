package com.learning.user.service;

import com.learning.user.entity.InstructorProfileEntity;
import com.learning.user.repository.InstructorProfileRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class InstructorProfileDaoService {
    @Autowired
    private InstructorProfileRepository repository;

    public InstructorProfileEntity save(InstructorProfileEntity profile) {
        return repository.save(profile);
    }

    public Optional<InstructorProfileEntity> findById(Long id) {
        return repository.findById(id).filter(p -> !Boolean.TRUE.equals(p.getDeleted()));
    }

    public Optional<InstructorProfileEntity> findByInstructorId(Long instructorId) {
        return repository.findByInstructorIdAndDeletedFalse(instructorId);
    }

    public Optional<InstructorProfileEntity> findByEmail(String email) {
        return repository.findByEmailAndDeletedFalse(email);
    }

    public Optional<InstructorProfileEntity> findByPhoneNumber(String phoneNumber) {
        return repository.findByPhoneNumberAndDeletedFalse(phoneNumber);
    }

    public List<InstructorProfileEntity> findAll() {
        return repository.findAllByDeletedFalse();
    }

    public void softDelete(Long id) {
        repository.findById(id).ifPresent(profile -> {
            profile.setDeleted(true);
            repository.save(profile);
        });
    }
}
