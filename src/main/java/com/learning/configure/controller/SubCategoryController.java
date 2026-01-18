package com.learning.configure.controller;

import com.learning.configure.dto.SubCategoryRequest;
import com.learning.configure.dto.SubCategoryResponse;
import com.learning.configure.service.SubCategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/config/sub-categories")
public class SubCategoryController {

    private final SubCategoryService service;

    @PostMapping
    public ResponseEntity<SubCategoryResponse> create(@RequestBody SubCategoryRequest req) {
        return ResponseEntity.ok(service.create(req));
    }

    @GetMapping("/{id}")
    public ResponseEntity<SubCategoryResponse> get(@PathVariable Integer id) {
        return ResponseEntity.ok(service.get(id));
    }

    @GetMapping("/category/{categoryId}")
    public ResponseEntity<List<SubCategoryResponse>> listByCategory(@PathVariable Integer categoryId) {
        return ResponseEntity.ok(service.listByCategory(categoryId));
    }

    @GetMapping("/business/{businessId}")
    public ResponseEntity<List<SubCategoryResponse>> listByBusiness(@PathVariable Integer businessId) {
        return ResponseEntity.ok(service.listByBusiness(businessId));
    }

    @PutMapping("/{id}")
    public ResponseEntity<SubCategoryResponse> update(@PathVariable Integer id, @RequestBody SubCategoryRequest req) {
        return ResponseEntity.ok(service.update(id, req));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}

