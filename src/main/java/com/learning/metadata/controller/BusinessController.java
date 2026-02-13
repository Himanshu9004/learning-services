package com.learning.configure.controller;

import com.learning.configure.dto.BusinessRequest;
import com.learning.configure.dto.BusinessResponse;
import com.learning.configure.service.BusinessService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Business API", description = "API for managing businesses")
@RequiredArgsConstructor
@RestController
@RequestMapping("/api/config/businesses")
public class BusinessController {

    private final BusinessService service;

    @Operation(summary = "Create a new business")
    @PostMapping
    public ResponseEntity<BusinessResponse> create(@RequestBody BusinessRequest req) {
        return ResponseEntity.ok(service.create(req));
    }

    @Operation(summary = "Get a business by ID")
    @GetMapping("/{id}")
    public ResponseEntity<BusinessResponse> get(@PathVariable Integer id) {
        return ResponseEntity.ok(service.get(id));
    }

    @Operation(summary = "List all businesses")
    @GetMapping
    public ResponseEntity<List<BusinessResponse>> listAll() {
        return ResponseEntity.ok(service.listAll());
    }

    @Operation(summary = "Update a business")
    @PutMapping("/{id}")
    public ResponseEntity<BusinessResponse> update(@PathVariable Integer id, @RequestBody BusinessRequest req) {
        return ResponseEntity.ok(service.update(id, req));
    }

    @Operation(summary = "Delete a business by ID")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
