package com.learning.user.controller.learner;

import com.learning.user.dto.LearnerProfileRequest;
import com.learning.user.service.LearnerProfileService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@Tag(name = "Learner Profile API", description = "API for managing learner profiles")
@RestController
@RequestMapping("/api/learners")
public class LearnerProfileController {

    @Autowired
    private LearnerProfileService learnerProfileService;

    @Operation(summary = "Create a new learner profile")
    @PostMapping
    public ResponseEntity<?> createLearnerProfile(@RequestBody LearnerProfileRequest request) {
        return ResponseEntity.ok(learnerProfileService.createLearnerProfile(request));
    }

    @Operation(summary = "Get a learner profile by ID")
    @GetMapping("/{id}")
    public ResponseEntity<?> getLearnerProfile(@PathVariable Long id) {
        return ResponseEntity.ok(learnerProfileService.getLearnerProfile(id));
    }

    @Operation(summary = "Update a learner profile by ID")
    @PutMapping("/{id}")
    public ResponseEntity<?> updateLearnerProfile(@PathVariable Long id, @RequestBody LearnerProfileRequest request) {
        return ResponseEntity.ok(learnerProfileService.updateLearnerProfile(id, request));
    }

    @Operation(summary = "Delete a learner profile by ID")
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteLearnerProfile(@PathVariable Long id) {
        learnerProfileService.deleteLearnerProfile(id);
        return ResponseEntity.ok("Learner profile deleted successfully");
    }

    @Operation(summary = "Update the active status of a learner profile")
    @PutMapping("/{id}/status")
    public ResponseEntity<?> updateLearnerProfileStatus(@PathVariable Long id, @RequestParam boolean isActive) {
        learnerProfileService.setLearnerProfileActiveStatus(id, isActive);
        String status = isActive ? "activated" : "deactivated";
        return ResponseEntity.ok("Learner profile " + status + " successfully");
    }
}
