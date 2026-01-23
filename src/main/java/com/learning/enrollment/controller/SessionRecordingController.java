package com.learning.enrollment.controller;

import com.learning.enrollment.entity.SessionRecordingEntity;
import com.learning.enrollment.service.SessionRecordingService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Session Recording API", description = "API for managing session recordings")
@RestController
@RequestMapping("/api/session-recordings")
public class SessionRecordingController {

    @Autowired
    private SessionRecordingService service;

    @Operation(summary = "Create a new session recording")
    @PostMapping
    public ResponseEntity<SessionRecordingEntity> createRecording(@RequestBody SessionRecordingEntity recording) {
        return ResponseEntity.ok(service.createRecording(recording));
    }

    @Operation(summary = "Update an existing session recording")
    @PutMapping("/{id}")
    public ResponseEntity<SessionRecordingEntity> updateRecording(@PathVariable Long id, @RequestBody SessionRecordingEntity recording) {
        return ResponseEntity.ok(service.updateRecording(id, recording));
    }

    @Operation(summary = "Get a session recording by ID")
    @GetMapping("/{id}")
    public ResponseEntity<SessionRecordingEntity> getRecording(@PathVariable Long id) {
        return ResponseEntity.ok(service.getRecording(id));
    }

    @Operation(summary = "Get all session recordings")
    @GetMapping
    public ResponseEntity<List<SessionRecordingEntity>> getAllRecordings() {
        return ResponseEntity.ok(service.getAllRecordings());
    }

    @Operation(summary = "Delete a session recording by ID")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteRecording(@PathVariable Long id) {
        service.deleteRecording(id);
        return ResponseEntity.noContent().build();
    }
}
