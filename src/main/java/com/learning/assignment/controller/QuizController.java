package com.learning.assignment.controller;

import com.learning.assignment.dto.QuizDto;
import com.learning.assignment.service.QuizService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Quiz API", description = "API for managing quizzes")
@RestController
@RequestMapping("/api/quizzes")
public class QuizController {

    @Autowired
    private QuizService service;

    @Operation(summary = "Create a new quiz")
    @PostMapping
    public ResponseEntity<QuizDto> createQuiz(@RequestBody QuizDto quizDto) {
        QuizDto responseDto = service.createQuiz(quizDto);
        return ResponseEntity.ok(responseDto);
    }

    @Operation(summary = "Update an existing quiz")
    @PutMapping("/{id}")
    public ResponseEntity<QuizDto> updateQuiz(@PathVariable Integer id, @RequestBody QuizDto quizDto) {
        QuizDto responseDto = service.updateQuiz(id, quizDto);
        return ResponseEntity.ok(responseDto);
    }

    @Operation(summary = "Get a quiz by ID")
    @GetMapping("/{id}")
    public ResponseEntity<QuizDto> getQuiz(@PathVariable Integer id) {
        QuizDto responseDto = service.getQuiz(id);
        return ResponseEntity.ok(responseDto);
    }

    @Operation(summary = "Get all quizzes")
    @GetMapping
    public ResponseEntity<List<QuizDto>> getAllQuizzes() {
        List<QuizDto> responseDtos = service.getAllQuizzes();
        return ResponseEntity.ok(responseDtos);
    }

    @Operation(summary = "Delete a quiz by ID")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteQuiz(@PathVariable Integer id) {
        service.deleteQuiz(id);
        return ResponseEntity.noContent().build();
    }
}
