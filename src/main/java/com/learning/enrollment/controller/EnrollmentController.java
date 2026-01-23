package com.learning.enrollment.controller;

import com.learning.enrollment.dto.LearnerEnrollmentRequest;
import com.learning.enrollment.dto.LearnerEnrollmentResponse;
import com.learning.enrollment.service.LearnerEnrollmentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Enrollment API", description = "API for managing enrollments")
@RestController
@RequestMapping("/api/enrollments")
public class EnrollmentController {

    @Autowired
    private LearnerEnrollmentService service;

    @Operation(summary = "Create a new enrollment")
    @PostMapping
    public ResponseEntity<LearnerEnrollmentResponse> createEnrollment(@RequestBody LearnerEnrollmentRequest request) {
        return ResponseEntity.ok(service.createEnrollment(request));
    }

    @Operation(summary = "Update an existing enrollment")
    @PutMapping("/{id}")
    public ResponseEntity<LearnerEnrollmentResponse> updateEnrollment(@PathVariable Long id, @RequestBody LearnerEnrollmentRequest request) {
        return ResponseEntity.ok(service.updateEnrollment(id, request));
    }

    @Operation(summary = "Get an enrollment by ID")
    @GetMapping("/{id}")
    public ResponseEntity<LearnerEnrollmentResponse> getEnrollment(@PathVariable Long id) {
        return ResponseEntity.ok(service.getEnrollment(id));
    }

    @Operation(summary = "Get all enrollments")
    @GetMapping
    public ResponseEntity<List<LearnerEnrollmentResponse>> getAllEnrollments() {
        return ResponseEntity.ok(service.getAllEnrollments());
    }

    @Operation(summary = "Delete an enrollment by ID")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEnrollment(@PathVariable Long id) {
        service.deleteEnrollment(id);
        return ResponseEntity.noContent().build();
    }
}
