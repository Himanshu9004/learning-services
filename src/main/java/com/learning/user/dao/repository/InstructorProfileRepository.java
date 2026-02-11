package com.learning.user.dao.repository;

import com.learning.user.dao.entity.InstructorProfile;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface InstructorProfileRepository extends JpaRepository<InstructorProfile, String> {

    Optional<InstructorProfile> findByUserId(String userId);

}
