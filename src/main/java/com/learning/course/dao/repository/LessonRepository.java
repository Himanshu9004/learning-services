package com.learning.course.dao.repository;

import com.learning.course.dao.entity.CourseLesson;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LessonRepository extends JpaRepository<CourseLesson, Integer> {
}
