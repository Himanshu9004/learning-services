package com.learning.user.repository;

import com.learning.user.entity.InstructorProfileEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface InstructorProfileRepository extends JpaRepository<InstructorProfileEntity, String> {

    Optional<InstructorProfileEntity> findByUserId(String userId);

}
