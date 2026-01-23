package com.learning.assignment.controller;

import com.learning.assignment.dto.ContentSubmissionDto;
import com.learning.assignment.service.ContentSubmissionService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Content Submission API", description = "API for managing content submissions")
@RestController
@RequestMapping("/api/learner-submissions")
public class ContentSubmissionController {

    @Autowired
    private ContentSubmissionService service;

    @Operation(summary = "Create a new content submission")
    @PostMapping
    public ResponseEntity<ContentSubmissionDto> createSubmission(@RequestBody ContentSubmissionDto submissionDto) {
        ContentSubmissionDto responseDto = service.createSubmission(submissionDto);
        return ResponseEntity.ok(responseDto);
    }

    @Operation(summary = "Update an existing content submission")
    @PutMapping("/{id}")
    public ResponseEntity<ContentSubmissionDto> updateSubmission(@PathVariable Integer id, @RequestBody ContentSubmissionDto submissionDto) {
        ContentSubmissionDto responseDto = service.updateSubmission(id, submissionDto);
        return ResponseEntity.ok(responseDto);
    }

    @Operation(summary = "Get a content submission by ID")
    @GetMapping("/{id}")
    public ResponseEntity<ContentSubmissionDto> getSubmission(@PathVariable Integer id) {
        ContentSubmissionDto responseDto = service.getSubmission(id);
        return ResponseEntity.ok(responseDto);
    }

    @Operation(summary = "Get all content submissions")
    @GetMapping
    public ResponseEntity<List<ContentSubmissionDto>> getAllSubmissions() {
        List<ContentSubmissionDto> responseDtos = service.getAllSubmissions();
        return ResponseEntity.ok(responseDtos);
    }

    @Operation(summary = "Delete a content submission by ID")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteSubmission(@PathVariable Integer id) {
        service.deleteSubmission(id);
        return ResponseEntity.noContent().build();
    }
}
