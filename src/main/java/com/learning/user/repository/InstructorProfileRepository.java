package com.learning.user.repository;

import com.learning.user.entity.InstructorProfile;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface InstructorProfileRepository extends JpaRepository<InstructorProfile, String> {

    Optional<InstructorProfile> findByUserId(String userId);

}
