package com.learning.user.repository;

import com.learning.user.entity.InstructorProfileEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface InstructorProfileRepository extends JpaRepository<InstructorProfileEntity, Long> {
    Optional<InstructorProfileEntity> findByEmailAndDeletedFalse(String email);
    Optional<InstructorProfileEntity> findByPhoneNumberAndDeletedFalse(String phoneNumber);
    Optional<InstructorProfileEntity> findByInstructorIdAndDeletedFalse(Long instructorId);
    List<InstructorProfileEntity> findAllByDeletedFalse();
}

