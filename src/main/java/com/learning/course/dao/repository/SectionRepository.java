package com.learning.course.dao.repository;

import com.learning.course.dao.entity.CourseSection;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SectionRepository extends JpaRepository<CourseSection, Integer> {
}
