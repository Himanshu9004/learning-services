package com.learning.user.repository;

import com.learning.user.entity.InstructorStatEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface InstructorStatRepository extends JpaRepository<InstructorStatEntity, String> {
}
