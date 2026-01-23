package com.learning.enrollment.controller;

import com.learning.enrollment.dto.BatchInstructorDto;
import com.learning.enrollment.service.BatchInstructorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/batch-instructors")
public class BatchInstructorController {

    @Autowired
    private BatchInstructorService service;

    @PostMapping
    public ResponseEntity<BatchInstructorDto> createBatchInstructor(@RequestBody BatchInstructorDto batchInstructorDto) {
        BatchInstructorDto responseDto = service.createBatchInstructor(batchInstructorDto);
        return ResponseEntity.ok(responseDto);
    }

    @PutMapping("/{id}")
    public ResponseEntity<BatchInstructorDto> updateBatchInstructor(@PathVariable Long id, @RequestBody BatchInstructorDto batchInstructorDto) {
        BatchInstructorDto responseDto = service.updateBatchInstructor(id, batchInstructorDto);
        return ResponseEntity.ok(responseDto);
    }

    @GetMapping("/{id}")
    public ResponseEntity<BatchInstructorDto> getBatchInstructor(@PathVariable Long id) {
        BatchInstructorDto responseDto = service.getBatchInstructor(id);
        return ResponseEntity.ok(responseDto);
    }

    @GetMapping
    public ResponseEntity<List<BatchInstructorDto>> getAllBatchInstructors() {
        List<BatchInstructorDto> responseDtos = service.getAllBatchInstructors();
        return ResponseEntity.ok(responseDtos);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBatchInstructor(@PathVariable Long id) {
        service.deleteBatchInstructor(id);
        return ResponseEntity.noContent().build();
    }
}
