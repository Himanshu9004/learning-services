package com.learning.user.controller.instructor;

import com.learning.user.dto.InstructorProfileRequest;
import com.learning.user.dto.InstructorProfileResponse;
import com.learning.user.service.InstructorProfileService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Instructor Profile API", description = "API for managing instructor profiles")
@RestController
@RequestMapping("/api/instructors/profiles")
public class InstructorProfileController {

    @Autowired
    private InstructorProfileService service;

    @Operation(summary = "Create a new instructor profile")
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public InstructorProfileResponse createProfile(@RequestBody InstructorProfileRequest request) {
        return service.createProfile(request);
    }

    @Operation(summary = "Update an existing instructor profile")
    @PutMapping("/{userId}")
    public InstructorProfileResponse updateProfile(@PathVariable String userId, @RequestBody InstructorProfileRequest request) {
        return service.updateProfile(userId, request);
    }

    @Operation(summary = "Get an instructor profile by user ID")
    @GetMapping("/{userId}")
    public InstructorProfileResponse getProfile(@PathVariable String userId) {
        return service.getProfile(userId);
    }

    @Operation(summary = "Get all instructor profiles")
    @GetMapping
    public List<InstructorProfileResponse> getAllProfiles() {
        return service.getAllProfiles();
    }

    @DeleteMapping("/{userId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteProfile(@PathVariable String userId) {
        service.deleteProfile(userId);
    }
}
