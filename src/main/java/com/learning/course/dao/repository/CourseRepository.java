package com.learning.course.dao.repository;

import com.learning.course.dao.entity.Course;
import java.util.List;
import java.util.Optional;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CourseRepository extends MongoRepository<Course, String> {
    Optional<Course> findByName(String name);
    List<Course> findByCategoryIdsContaining(String categoryId);
    List<Course> findBySubCategoryIdsContaining(String subCategoryId);
    List<Course> findBySkillLevel(String skillLevel);
}