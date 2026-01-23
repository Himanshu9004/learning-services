package com.learning.feedback.controller;

import com.learning.feedback.dto.request.InstructorFeedbackRequest;
import com.learning.feedback.dto.response.InstructorFeedbackResponse;
import com.learning.feedback.service.InstructorFeedbackService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Instructor Feedback API", description = "API for managing instructor feedback")
@RestController
@RequestMapping("/api/feedback/instructor")
public class InstructorFeedbackController {

    @Autowired
    private InstructorFeedbackService instructorFeedbackService;

    @Operation(summary = "Create instructor feedback")
    @PostMapping
    public ResponseEntity<InstructorFeedbackResponse> createFeedback(@RequestBody InstructorFeedbackRequest request) {
        InstructorFeedbackResponse response = instructorFeedbackService.createFeedback(request);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Get instructor feedback by ID")
    @GetMapping("/{id}")
    public ResponseEntity<InstructorFeedbackResponse> getFeedbackById(@PathVariable Integer id) {
        InstructorFeedbackResponse feedback = instructorFeedbackService.getFeedbackById(id);
        return ResponseEntity.ok(feedback);
    }

    @Operation(summary = "Get all instructor feedback")
    @GetMapping
    public ResponseEntity<List<InstructorFeedbackResponse>> getAllFeedbacks() {
        List<InstructorFeedbackResponse> feedbacks = instructorFeedbackService.getAllFeedbacks();
        return ResponseEntity.ok(feedbacks);
    }

    @Operation(summary = "Update instructor feedback by ID")
    @PutMapping("/{id}")
    public ResponseEntity<InstructorFeedbackResponse> updateFeedback(@PathVariable Integer id, @RequestBody InstructorFeedbackRequest request) {
        InstructorFeedbackResponse response = instructorFeedbackService.updateFeedback(id, request);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Delete instructor feedback by ID")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteFeedback(@PathVariable Integer id) {
        instructorFeedbackService.deleteFeedback(id);
        return ResponseEntity.noContent().build();
    }
}
