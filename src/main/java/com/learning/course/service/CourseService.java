package com.learning.course.service;

import com.learning.course.dao.entity.Course;
import com.learning.course.dao.repository.CourseRepository;
import com.learning.course.dto.CourseRequest;
import com.learning.course.dto.CourseResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.sql.Timestamp;
import java.time.Instant;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class CourseService {

    private final CourseRepository courseRepository;

    @Autowired
    public CourseService(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    public CourseResponse createCourse(CourseRequest courseRequest) {
        Course course = mapToEntity(courseRequest);
        Course savedCourse = courseRepository.save(course);
        return mapToResponse(savedCourse);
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
        updateEntity(course, courseRequest);
        Course updatedCourse = courseRepository.save(course);
        return mapToResponse(updatedCourse);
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

    private Course mapToEntity(CourseRequest request) {
        Course course = new Course();
        course.setBusinessId(request.getBusinessId());
        course.setCategoryId(request.getCategoryId());
        course.setSubCategoryId(request.getSubCategoryId());
        course.setInstructorId(request.getInstructorId());
        course.setTitle(request.getTitle());
        course.setSubtitle(request.getSubtitle());
        course.setDescription(request.getDescription());
        course.setLanguage(request.getLanguage());
        course.setDifficultyLevel(request.getDifficultyLevel());
        course.setThumbnailUrl(request.getThumbnailUrl());
        course.setTrailerVideoUrl(request.getTrailerVideoUrl());
        course.setPrice(request.getPrice());
        course.setDiscountPrice(request.getDiscountPrice());
        course.setCurrency(request.getCurrency());
        course.setIsFree(request.getIsFree());
        course.setRequirements(request.getRequirements());
        course.setLearningOutcomes(request.getLearningOutcomes());
        course.setStatus(request.getStatus());
        course.setApprovedAt(Timestamp.from(Instant.now()));
        course.setApprovedBy(request.getApprovedBy());
        course.setApprovalRemark(request.getApprovalRemark());
        course.setTotalDurationMinutes(request.getTotalDurationMinutes());
        return course;
    }

    private CourseResponse mapToResponse(Course course) {
        CourseResponse response = new CourseResponse();
        response.setId(course.getId());
        response.setBusinessId(course.getBusinessId());
        response.setCategoryId(course.getCategoryId());
        response.setSubCategoryId(course.getSubCategoryId());
        response.setInstructorId(course.getInstructorId());
        response.setTitle(course.getTitle());
        response.setSubtitle(course.getSubtitle());
        response.setDescription(course.getDescription());
        response.setLanguage(course.getLanguage());
        response.setDifficultyLevel(course.getDifficultyLevel());
        response.setThumbnailUrl(course.getThumbnailUrl());
        response.setTrailerVideoUrl(course.getTrailerVideoUrl());
        response.setPrice(course.getPrice());
        response.setDiscountPrice(course.getDiscountPrice());
        response.setCurrency(course.getCurrency());
        response.setIsFree(course.getIsFree());
        response.setRequirements(course.getRequirements());
        response.setLearningOutcomes(course.getLearningOutcomes());
        response.setStatus(course.getStatus());
        response.setApprovedAt(course.getApprovedAt());
        response.setApprovedBy(course.getApprovedBy());
        response.setApprovalRemark(course.getApprovalRemark());
        response.setTotalDurationMinutes(course.getTotalDurationMinutes());
        return response;
    }

    private void updateEntity(Course course, CourseRequest request) {
        course.setBusinessId(request.getBusinessId());
        course.setCategoryId(request.getCategoryId());
        course.setSubCategoryId(request.getSubCategoryId());
        course.setInstructorId(request.getInstructorId());
        course.setTitle(request.getTitle());
        course.setSubtitle(request.getSubtitle());
        course.setDescription(request.getDescription());
        course.setLanguage(request.getLanguage());
        course.setDifficultyLevel(request.getDifficultyLevel());
        course.setThumbnailUrl(request.getThumbnailUrl());
        course.setTrailerVideoUrl(request.getTrailerVideoUrl());
        course.setPrice(request.getPrice());
        course.setDiscountPrice(request.getDiscountPrice());
        course.setCurrency(request.getCurrency());
        course.setIsFree(request.getIsFree());
        course.setRequirements(request.getRequirements());
        course.setLearningOutcomes(request.getLearningOutcomes());
        course.setStatus(request.getStatus());
        course.setApprovedAt(Timestamp.from(Instant.now()));
        course.setApprovedBy(request.getApprovedBy());
        course.setApprovalRemark(request.getApprovalRemark());
        course.setTotalDurationMinutes(request.getTotalDurationMinutes());
    }
}
