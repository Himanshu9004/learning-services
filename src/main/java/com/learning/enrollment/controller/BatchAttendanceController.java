package com.learning.enrollment.controller;

import com.learning.enrollment.entity.BatchAttendanceEntity;
import com.learning.enrollment.service.BatchAttendanceService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Batch Attendance API", description = "API for managing batch attendance")
@RestController
@RequestMapping("/api/batch-attendance")
public class BatchAttendanceController {

    @Autowired
    private BatchAttendanceService service;

    @Operation(summary = "Create a new batch attendance record")
    @PostMapping
    public ResponseEntity<BatchAttendanceEntity> createAttendance(@RequestBody BatchAttendanceEntity attendance) {
        return ResponseEntity.ok(service.createAttendance(attendance));
    }

    @Operation(summary = "Update an existing batch attendance record")
    @PutMapping("/{id}")
    public ResponseEntity<BatchAttendanceEntity> updateAttendance(@PathVariable Long id, @RequestBody BatchAttendanceEntity attendance) {
        return ResponseEntity.ok(service.updateAttendance(id, attendance));
    }

    @Operation(summary = "Get a batch attendance record by ID")
    @GetMapping("/{id}")
    public ResponseEntity<BatchAttendanceEntity> getAttendance(@PathVariable Long id) {
        return ResponseEntity.ok(service.getAttendance(id));
    }

    @Operation(summary = "Get all batch attendance records")
    @GetMapping
    public ResponseEntity<List<BatchAttendanceEntity>> getAllAttendances() {
        return ResponseEntity.ok(service.getAllAttendances());
    }

    @Operation(summary = "Delete a batch attendance record by ID")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAttendance(@PathVariable Long id) {
        service.deleteAttendance(id);
        return ResponseEntity.noContent().build();
    }
}
