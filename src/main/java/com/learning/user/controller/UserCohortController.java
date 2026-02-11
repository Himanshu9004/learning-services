package com.learning.user.controller;

import com.learning.user.dto.UserCohortRequest;
import com.learning.user.dto.UserCohortResponse;
import com.learning.user.service.UserCohortService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "User Cohort API", description = "API for managing user cohorts")
@RestController
@RequestMapping("/api/user-cohorts")
@RequiredArgsConstructor
public class UserCohortController {

    private final UserCohortService userCohortService;

    @Operation(summary = "Create a new user cohort")
    @PostMapping
    public ResponseEntity<UserCohortResponse> createUserCohort(@RequestBody UserCohortRequest request) {
        UserCohortResponse response = userCohortService.createUserCohort(request);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @Operation(summary = "Get all user cohorts")
    @GetMapping
    public ResponseEntity<List<UserCohortResponse>> getAllUserCohorts() {
        List<UserCohortResponse> userCohorts = userCohortService.getAllUserCohorts();
        return new ResponseEntity<>(userCohorts, HttpStatus.OK);
    }

    @Operation(summary = "Get user cohort by ID")
    @GetMapping("/{id}")
    public ResponseEntity<UserCohortResponse> getUserCohortById(@PathVariable Long id) {
        UserCohortResponse userCohort = userCohortService.getUserCohortById(id);
        return new ResponseEntity<>(userCohort, HttpStatus.OK);
    }

    @Operation(summary = "Update user cohort by ID")
    @PutMapping("/{id}")
    public ResponseEntity<UserCohortResponse> updateUserCohort(@PathVariable Long id, @RequestBody UserCohortRequest request) {
        UserCohortResponse updatedUserCohort = userCohortService.updateUserCohort(id, request);
        return new ResponseEntity<>(updatedUserCohort, HttpStatus.OK);
    }

    @Operation(summary = "Delete user cohort by ID")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUserCohort(@PathVariable Long id) {
        userCohortService.deleteUserCohort(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @Operation(summary = "Get all cohorts for a specific user")
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<UserCohortResponse>> getUserCohortsByUserId(@PathVariable String userId) {
        List<UserCohortResponse> userCohorts = userCohortService.getUserCohortsByUserId(userId);
        return new ResponseEntity<>(userCohorts, HttpStatus.OK);
    }

    @Operation(summary = "Get primary cohort for a user")
    @GetMapping("/user/{userId}/primary")
    public ResponseEntity<UserCohortResponse> getPrimaryUserCohort(@PathVariable String userId) {
        UserCohortResponse primaryCohort = userCohortService.getPrimaryUserCohort(userId);
        return new ResponseEntity<>(primaryCohort, HttpStatus.OK);
    }

    @Operation(summary = "Set primary cohort for a user")
    @PutMapping("/user/{userId}/primary/{cohortId}")
    public ResponseEntity<Void> setPrimaryUserCohort(@PathVariable String userId, @PathVariable Long cohortId) {
        userCohortService.setPrimaryUserCohort(userId, cohortId);
        return new ResponseEntity<>(HttpStatus.OK);
    }
}

