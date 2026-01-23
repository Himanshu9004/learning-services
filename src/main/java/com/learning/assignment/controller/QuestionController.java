package com.learning.assignment.controller;

import com.learning.assignment.dto.QuestionDto;
import com.learning.assignment.service.QuestionService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Question API", description = "API for managing questions")
@RestController
@RequestMapping("/api/questions")
public class QuestionController {

    @Autowired
    private QuestionService service;

    @Operation(summary = "Create a new question")
    @PostMapping
    public ResponseEntity<QuestionDto> createQuestion(@RequestBody QuestionDto questionDto) {
        QuestionDto responseDto = service.createQuestion(questionDto);
        return ResponseEntity.ok(responseDto);
    }

    @Operation(summary = "Update an existing question")
    @PutMapping("/{id}")
    public ResponseEntity<QuestionDto> updateQuestion(@PathVariable Integer id, @RequestBody QuestionDto questionDto) {
        QuestionDto responseDto = service.updateQuestion(id, questionDto);
        return ResponseEntity.ok(responseDto);
    }

    @Operation(summary = "Get a question by ID")
    @GetMapping("/{id}")
    public ResponseEntity<QuestionDto> getQuestion(@PathVariable Integer id) {
        QuestionDto responseDto = service.getQuestion(id);
        return ResponseEntity.ok(responseDto);
    }

    @Operation(summary = "Get all questions")
    @GetMapping
    public ResponseEntity<List<QuestionDto>> getAllQuestions() {
        List<QuestionDto> responseDtos = service.getAllQuestions();
        return ResponseEntity.ok(responseDtos);
    }

    @Operation(summary = "Delete a question by ID")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteQuestion(@PathVariable Integer id) {
        service.deleteQuestion(id);
        return ResponseEntity.noContent().build();
    }
}
