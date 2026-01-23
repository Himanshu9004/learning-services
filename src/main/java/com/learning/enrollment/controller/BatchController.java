package com.learning.enrollment.controller;

import com.learning.enrollment.dto.BatchDto;
import com.learning.enrollment.service.BatchService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Batch API", description = "API for managing batches")
@RestController
@RequestMapping("/api/batches")
public class BatchController {

    @Autowired
    private BatchService service;

    @Operation(summary = "Create a new batch")
    @PostMapping
    public ResponseEntity<BatchDto> createBatch(@RequestBody BatchDto batchDto) {
        BatchDto responseDto = service.createBatch(batchDto);
        return ResponseEntity.ok(responseDto);
    }

    @Operation(summary = "Update an existing batch")
    @PutMapping("/{id}")
    public ResponseEntity<BatchDto> updateBatch(@PathVariable Long id, @RequestBody BatchDto batchDto) {
        BatchDto responseDto = service.updateBatch(id, batchDto);
        return ResponseEntity.ok(responseDto);
    }

    @Operation(summary = "Get a batch by ID")
    @GetMapping("/{id}")
    public ResponseEntity<BatchDto> getBatch(@PathVariable Long id) {
        BatchDto responseDto = service.getBatch(id);
        return ResponseEntity.ok(responseDto);
    }

    @Operation(summary = "Get all batches")
    @GetMapping
    public ResponseEntity<List<BatchDto>> getAllBatches() {
        List<BatchDto> responseDtos = service.getAllBatches();
        return ResponseEntity.ok(responseDtos);
    }

    @Operation(summary = "Delete a batch by ID")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBatch(@PathVariable Long id) {
        service.deleteBatch(id);
        return ResponseEntity.noContent().build();
    }
}
