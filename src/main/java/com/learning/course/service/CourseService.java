package com.learning.course.service;

import com.learning.common.domain.CourseDetails;
import com.learning.common.utility.ObjectMapperUtility;
import com.learning.course.dao.entity.Course;
import com.learning.course.dao.repository.CourseRepository;
import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class CourseService {

    private final CourseRepository courseRepository;

    @Autowired
    public CourseService(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    public CourseDetails createCourse(CourseDetails courseDetails) {
        Course course = toCourse(courseDetails);
        if (courseRepository.findByName(course.getName()).isPresent()) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Course with name '" + course.getName() + "' already exists.");
        }
        Course saved = courseRepository.save(course);
        return toCourseDetails(saved);
    }

    public List<CourseDetails> getAllCourses() {
        return courseRepository.findAll().stream()
                .map(this::toCourseDetails)
                .toList();
    }

    public Optional<CourseDetails> getCourseById(String id) {
        return courseRepository.findById(id).map(this::toCourseDetails);
    }

    public CourseDetails updateCourse(String id, CourseDetails courseDetails) {
        Course course = courseRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Course not found with id " + id));
        ObjectMapperUtility.copyNonNullProperties(courseDetails, course);
        Course updated = courseRepository.save(course);
        return toCourseDetails(updated);
    }

    public void deleteCourse(String id) {
        if (!courseRepository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Course not found with id " + id);
        }
        courseRepository.deleteById(id);
    }

    public List<CourseDetails> getCoursesByCategoryId(String categoryId) {
        return courseRepository.findByCategoryIdsContaining(categoryId)
                .stream()
                .map(this::toCourseDetails)
                .toList();
    }

    public List<CourseDetails> getCoursesBySubCategoryId(String subCategoryId) {
        return courseRepository.findBySubCategoryIdsContaining(subCategoryId)
                .stream()
                .map(this::toCourseDetails)
                .toList();
    }

    public List<CourseDetails> getCoursesBySkillLevel(String skillLevel) {
        return courseRepository.findBySkillLevel(skillLevel)
                .stream()
                .map(this::toCourseDetails)
                .toList();
    }

    private Course toCourse(CourseDetails details) {
        Course course = new Course();
        ObjectMapperUtility.copyNonNullProperties(details, course);
        return course;
    }

    private CourseDetails toCourseDetails(Course course) {
        CourseDetails details = new CourseDetails();
        ObjectMapperUtility.copyNonNullProperties(course, details);
        return details;
    }
}
