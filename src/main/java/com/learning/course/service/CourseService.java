package com.learning.course.service;

import com.learning.common.utility.ObjectMapperUtility;
import com.learning.course.dao.entity.Course;
import com.learning.course.dao.repository.CourseRepository;
import com.learning.course.dto.CourseRequest;
import com.learning.course.dto.CourseResponse;
import java.sql.Timestamp;
import java.time.Instant;
import java.util.List;
import java.util.stream.Collectors;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
public class CourseService {

    private final CourseRepository courseRepository;

    public CourseResponse createCourse(CourseRequest courseRequest) {
        Course course = ObjectMapperUtility.mapNonNullProperties(courseRequest, Course.class);
        Course savedCourse = courseRepository.save(course);
       return ObjectMapperUtility.mapNonNullProperties(savedCourse, CourseResponse.class);
    }

    public List<CourseResponse> getAllCourses() {
        return courseRepository.findAll().stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public CourseResponse getCourseById(Integer id) {
        Course course = courseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Course not found"));
        return mapToResponse(course);
    }

    public CourseResponse updateCourse(Integer id, CourseRequest courseRequest) {
        Course course = courseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Course not found"));
        ObjectMapperUtility.mapNonNullProperties(courseRequest, course);
        Course updatedCourse = courseRepository.save(course);
        return ObjectMapperUtility.mapNonNullProperties(updatedCourse, CourseResponse.class);
    }

    public void deleteCourse(Integer id) {
        courseRepository.deleteById(id);
    }

    public void approveCourse(Integer courseId) {
        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new RuntimeException("Course not found"));
        course.setApprovedAt(Timestamp.from(Instant.now()));
        courseRepository.save(course);
    }

    private CourseResponse mapToResponse(Course course) {
        return ObjectMapperUtility.mapNonNullProperties(course,CourseResponse.class);
    }
}
