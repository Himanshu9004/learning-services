package com.learning.configure.controller;

import com.learning.configure.dto.BusinessFullResponse;
import com.learning.configure.service.BusinessAggregateService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@Tag(name = "Business Aggregate API", description = "API for managing business aggregates")
@RequiredArgsConstructor
@RestController
@RequestMapping("/api/config/businesses")
public class BusinessAggregateController {

    private final BusinessAggregateService service;

    @Operation(summary = "Get business aggregate by ID")
    @GetMapping("/{id}/full")
    public ResponseEntity<BusinessFullResponse> getFullJoin(@PathVariable Integer id) {
        BusinessFullResponse res = service.getBusinessFullByJoin(id);
        if (res == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(res);
    }

    @Operation(summary = "Get all business aggregates")
    @GetMapping("/full")
    public ResponseEntity<List<BusinessFullResponse>> getAllFull() {
        return ResponseEntity.ok(service.getAllBusinessesFull());
    }
}
