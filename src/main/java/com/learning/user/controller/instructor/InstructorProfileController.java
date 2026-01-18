package com.learning.user.controller.instructor;

import com.learning.common.domain.instructor.InstructorProfileData;
import com.learning.user.service.InstructorProfileService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/instructor-profile")
public class InstructorProfileController {
    @Autowired
    private InstructorProfileService service;

    @PostMapping
    public ResponseEntity<InstructorProfileData> createOrUpdate(@RequestBody InstructorProfileData dto) {
        InstructorProfileData saved = service.createOrUpdateProfile(dto);
        return new ResponseEntity<>(saved, HttpStatus.OK);
    }

    @GetMapping
    public ResponseEntity<List<InstructorProfileData>> getAll() {
        return ResponseEntity.ok(service.getAllProfiles());
    }

    @GetMapping("/{id}")
    public ResponseEntity<InstructorProfileData> getById(@PathVariable Long id) {
        return service.getProfileById(id)
            .map(ResponseEntity::ok)
            .orElseGet(() -> ResponseEntity.status(HttpStatus.NOT_FOUND).build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> softDelete(@PathVariable Long id) {
        service.softDeleteProfile(id);
        return ResponseEntity.noContent().build();
    }
}
