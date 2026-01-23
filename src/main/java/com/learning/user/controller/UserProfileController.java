package com.learning.user.controller;

import com.learning.user.dto.ProfileRequest;
import com.learning.user.dto.ProfileResponse;
import com.learning.user.service.UserProfileService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@Tag(name = "User Profile API", description = "API for managing user profiles")
@RestController
@RequestMapping("/api/user/profile")
@RequiredArgsConstructor
public class UserProfileController {

    private final UserProfileService userProfileService;

    @Operation(summary = "Create or update a user profile")
    @PostMapping
    public ResponseEntity<ProfileResponse> createOrUpdateProfile(@RequestBody ProfileRequest request) {
        return ResponseEntity.ok(userProfileService.createOrUpdateProfile(request));
    }

    @Operation(summary = "Get a user profile by user ID")
    @GetMapping("/{userId}")
    public ResponseEntity<ProfileResponse> getProfile(@PathVariable String userId) {
        return ResponseEntity.ok(userProfileService.getProfile(userId));
    }

    @Operation(summary = "Delete a user profile by user ID")
    @DeleteMapping("/{userId}")
    public ResponseEntity<Void> deleteProfile(@PathVariable String userId) {
        userProfileService.deleteProfile(userId);
        return ResponseEntity.noContent().build();
    }
}
