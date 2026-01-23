package com.learning.assignment.repository;

import com.learning.assignment.entity.QuizResponseEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface QuizResponseRepository extends JpaRepository<QuizResponseEntity, Integer> {
}
