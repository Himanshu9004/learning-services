package com.learning.assignment.controller;

import com.learning.assignment.dto.QuizQuestionDto;
import com.learning.assignment.service.QuizQuestionService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Quiz Question API", description = "API for managing quiz questions")
@RestController
@RequestMapping("/api/quiz-questions")
public class QuizQuestionController {

    @Autowired
    private QuizQuestionService service;

    @Operation(summary = "Create a new quiz question")
    @PostMapping
    public ResponseEntity<QuizQuestionDto> createQuizQuestion(@RequestBody QuizQuestionDto quizQuestionDto) {
        QuizQuestionDto responseDto = service.createQuizQuestion(quizQuestionDto);
        return ResponseEntity.ok(responseDto);
    }

    @Operation(summary = "Update an existing quiz question")
    @PutMapping("/{id}")
    public ResponseEntity<QuizQuestionDto> updateQuizQuestion(@PathVariable Integer id, @RequestBody QuizQuestionDto quizQuestionDto) {
        QuizQuestionDto responseDto = service.updateQuizQuestion(id, quizQuestionDto);
        return ResponseEntity.ok(responseDto);
    }

    @Operation(summary = "Get a quiz question by ID")
    @GetMapping("/{id}")
    public ResponseEntity<QuizQuestionDto> getQuizQuestion(@PathVariable Integer id) {
        QuizQuestionDto responseDto = service.getQuizQuestion(id);
        return ResponseEntity.ok(responseDto);
    }

    @Operation(summary = "Get all quiz questions")
    @GetMapping
    public ResponseEntity<List<QuizQuestionDto>> getAllQuizQuestions() {
        List<QuizQuestionDto> responseDtos = service.getAllQuizQuestions();
        return ResponseEntity.ok(responseDtos);
    }

    @Operation(summary = "Delete a quiz question by ID")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteQuizQuestion(@PathVariable Integer id) {
        service.deleteQuizQuestion(id);
        return ResponseEntity.noContent().build();
    }
}
