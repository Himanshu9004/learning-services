package com.learning.user.controller.learner;

import com.learning.user.dto.LearnerStatsRequest;
import com.learning.user.service.LearnerStatsService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@Tag(name = "Learner Stats API", description = "API for managing learner statistics")
@RestController
@RequestMapping("/api/learner-stats")
public class LearnerStatsController {

    @Autowired
    private LearnerStatsService learnerStatsService;

    @Operation(summary = "Get learner stats by learner ID")
    @GetMapping("/{learnerId}")
    public ResponseEntity<?> getLearnerStats(@PathVariable Long learnerId) {
        return ResponseEntity.ok(learnerStatsService.getLearnerStats(learnerId));
    }

    @Operation(summary = "Create learner stats")
    @PostMapping
    public ResponseEntity<?> createLearnerStats(@RequestBody LearnerStatsRequest request) {
        return ResponseEntity.ok(learnerStatsService.createLearnerStats(request));
    }

    @Operation(summary = "Update learner stats by learner ID")
    @PutMapping("/{learnerId}")
    public ResponseEntity<?> updateLearnerStats(@PathVariable Long learnerId, @RequestBody LearnerStatsRequest request) {
        return ResponseEntity.ok(learnerStatsService.updateLearnerStats(learnerId, request));
    }

    @Operation(summary = "Delete learner stats by learner ID")
    @DeleteMapping("/{learnerId}")
    public ResponseEntity<?> deleteLearnerStats(@PathVariable Long learnerId) {
        learnerStatsService.deleteLearnerStats(learnerId);
        return ResponseEntity.ok("Learner stats deleted successfully");
    }
}
