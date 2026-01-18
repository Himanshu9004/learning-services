package com.learning.course.controller;

import com.learning.common.domain.CourseDetails;
import com.learning.course.service.CourseService;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/courses") // Base path for all course endpoints
public class CourseController {

    private final CourseService courseService;

    @Autowired
    public CourseController(CourseService courseService) {
        this.courseService = courseService;
    }

    @PostMapping
    public ResponseEntity<CourseDetails> createCourse(@RequestBody CourseDetails courseDetails) {
        CourseDetails createdCourse = courseService.createCourse(courseDetails);
        return new ResponseEntity<>(createdCourse, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<CourseDetails>> getAllCourses() {
        List<CourseDetails> courses = courseService.getAllCourses();
        return new ResponseEntity<>(courses, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<CourseDetails> getCourseById(@PathVariable String id) {
        return courseService.getCourseById(id)
                .map(course -> new ResponseEntity<>(course, HttpStatus.OK))
                .orElseGet(() -> new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @PutMapping("/{id}")
    public ResponseEntity<CourseDetails> updateCourse(@PathVariable String id, @RequestBody CourseDetails courseDetails) {
        CourseDetails updatedCourse = courseService.updateCourse(id, courseDetails);
        return new ResponseEntity<>(updatedCourse, HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCourse(@PathVariable String id) {
        courseService.deleteCourse(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @GetMapping("/by-category/{categoryId}")
    public ResponseEntity<List<CourseDetails>> getCoursesByCategoryId(@PathVariable String categoryId) {
        List<CourseDetails> courses = courseService.getCoursesByCategoryId(categoryId);
        return new ResponseEntity<>(courses, HttpStatus.OK);
    }

    @GetMapping("/by-subcategory/{subcategoryId}")
    public ResponseEntity<List<CourseDetails>> getCoursesBySubCategoryId(@PathVariable String subcategoryId) {
        List<CourseDetails> courses = courseService.getCoursesBySubCategoryId(subcategoryId);
        return new ResponseEntity<>(courses, HttpStatus.OK);
    }

    @GetMapping("/by-skill-level/{skillLevel}")
    public ResponseEntity<List<CourseDetails>> getCoursesBySkillLevel(@PathVariable String skillLevel) {
        List<CourseDetails> courses = courseService.getCoursesBySkillLevel(skillLevel);
        return new ResponseEntity<>(courses, HttpStatus.OK);
    }
}
