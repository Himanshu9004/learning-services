package com.learning.feedback.controller;

import com.learning.feedback.dto.request.LearnerFeedbackRequest;
import com.learning.feedback.dto.response.LearnerFeedbackResponse;
import com.learning.feedback.service.LearnerFeedbackService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Learner Feedback API", description = "API for managing learner feedback")
@RestController
@RequestMapping("/api/feedback/learner")
public class LearnerFeedbackController {

    @Autowired
    private LearnerFeedbackService learnerFeedbackService;

    @Operation(summary = "Create learner feedback")
    @PostMapping
    public ResponseEntity<LearnerFeedbackResponse> createFeedback(@RequestBody LearnerFeedbackRequest request) {
        LearnerFeedbackResponse response = learnerFeedbackService.createFeedback(request);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Get learner feedback by ID")
    @GetMapping("/{id}")
    public ResponseEntity<LearnerFeedbackResponse> getFeedbackById(@PathVariable Integer id) {
        LearnerFeedbackResponse feedback = learnerFeedbackService.getFeedbackById(id);
        return ResponseEntity.ok(feedback);
    }

    @Operation(summary = "Get all learner feedback")
    @GetMapping
    public ResponseEntity<List<LearnerFeedbackResponse>> getAllFeedbacks() {
        List<LearnerFeedbackResponse> feedbacks = learnerFeedbackService.getAllFeedbacks();
        return ResponseEntity.ok(feedbacks);
    }

    @Operation(summary = "Update learner feedback by ID")
    @PutMapping("/{id}")
    public ResponseEntity<LearnerFeedbackResponse> updateFeedback(@PathVariable Integer id, @RequestBody LearnerFeedbackRequest request) {
        LearnerFeedbackResponse response = learnerFeedbackService.updateFeedback(id, request);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Delete learner feedback by ID")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteFeedback(@PathVariable Integer id) {
        learnerFeedbackService.deleteFeedback(id);
        return ResponseEntity.noContent().build();
    }
}
