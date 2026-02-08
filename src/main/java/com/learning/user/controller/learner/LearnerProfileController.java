package com.learning.user.controller.learner;

import com.learning.user.dto.LearnerProfileRequest;
import com.learning.user.dto.LearnerProfileResponse;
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
    public LearnerProfileResponse createLearnerProfile(@RequestBody LearnerProfileRequest request) {
        return learnerProfileService.createLearnerProfile(request);
    }

    @Operation(summary = "Get a learner profile by ID")
    @GetMapping("/{id}")
    public LearnerProfileResponse getLearnerProfile(@PathVariable Integer id) {
        return learnerProfileService.getLearnerProfile(id);
    }

    @Operation(summary = "Update a learner profile by ID")
    @PutMapping("/{id}")
    public LearnerProfileResponse updateLearnerProfile(@PathVariable Integer id, @RequestBody LearnerProfileRequest request) {
        return learnerProfileService.updateLearnerProfile(id, request);
    }
}
