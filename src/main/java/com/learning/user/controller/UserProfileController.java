package com.learning.user.controller;

import com.learning.user.dto.UserProfileRequest;
import com.learning.user.dto.UserProfileResponse;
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
    //todo email -. emailId
    public UserProfileResponse createOrUpdateProfile(@RequestBody UserProfileRequest request) throws Exception {
        return userProfileService.createOrUpdateProfile(request);
    }

    @Operation(summary = "Get a user profile by user ID")
    @GetMapping("/{userId}")
    public UserProfileResponse getProfile(@PathVariable String userId) throws Exception {
        return userProfileService.getProfile(userId);
    }

    @Operation(summary = "update user profile pic by user ID")
    @PutMapping("/{userId}/profile-pic")
    public ResponseEntity<String> updateProfilePic(@PathVariable String userId,String filePath) throws Exception {
        return ResponseEntity.ok(userProfileService.updateProfilePic(userId, filePath));
    }

    @Operation(summary = "Delete a user profile by user ID")
    @DeleteMapping("/{userId}")
    public ResponseEntity<Void> deleteProfile(@PathVariable String userId) {
        userProfileService.deleteProfile(userId);
        return ResponseEntity.noContent().build();
    }
}
