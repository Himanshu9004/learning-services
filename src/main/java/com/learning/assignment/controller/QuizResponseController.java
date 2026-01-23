package com.learning.assignment.controller;

import com.learning.assignment.dto.QuizResponseDto;
import com.learning.assignment.service.QuizResponseService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Quiz Response API", description = "API for managing quiz responses")
@RestController
@RequestMapping("/api/quiz-responses")
public class QuizResponseController {

    @Autowired
    private QuizResponseService service;

    @Operation(summary = "Create a new quiz response")
    @PostMapping
    public ResponseEntity<QuizResponseDto> createResponse(@RequestBody QuizResponseDto responseDto) {
        QuizResponseDto response = service.createResponse(responseDto);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Update an existing quiz response")
    @PutMapping("/{id}")
    public ResponseEntity<QuizResponseDto> updateResponse(@PathVariable Integer id, @RequestBody QuizResponseDto responseDto) {
        QuizResponseDto response = service.updateResponse(id, responseDto);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Get a quiz response by ID")
    @GetMapping("/{id}")
    public ResponseEntity<QuizResponseDto> getResponse(@PathVariable Integer id) {
        QuizResponseDto response = service.getResponse(id);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Get all quiz responses")
    @GetMapping
    public ResponseEntity<List<QuizResponseDto>> getAllResponses() {
        List<QuizResponseDto> responses = service.getAllResponses();
        return ResponseEntity.ok(responses);
    }

    @Operation(summary = "Delete a quiz response by ID")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteResponse(@PathVariable Integer id) {
        service.deleteResponse(id);
        return ResponseEntity.noContent().build();
    }
}
