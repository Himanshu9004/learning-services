package com.learning.configure.controller;

import com.learning.configure.dto.SubCategoryRequest;
import com.learning.configure.dto.SubCategoryResponse;
import com.learning.configure.service.SubCategoryService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "SubCategory API", description = "API for managing subcategories")
@RequiredArgsConstructor
@RestController
@RequestMapping("/api/config/sub-categories")
public class SubCategoryController {

    private final SubCategoryService service;

    @Operation(summary = "Create a new subcategory")
    @PostMapping
    public ResponseEntity<SubCategoryResponse> create(@RequestBody SubCategoryRequest req) {
        return ResponseEntity.ok(service.create(req));
    }

    @Operation(summary = "Get a subcategory by ID")
    @GetMapping("/{id}")
    public ResponseEntity<SubCategoryResponse> get(@PathVariable Integer id) {
        return ResponseEntity.ok(service.get(id));
    }

    @Operation(summary = "List subcategories by category ID")
    @GetMapping("/category/{categoryId}")
    public ResponseEntity<List<SubCategoryResponse>> listByCategory(@PathVariable Integer categoryId) {
        return ResponseEntity.ok(service.listByCategory(categoryId));
    }

    @GetMapping("/business/{businessId}")
    public ResponseEntity<List<SubCategoryResponse>> listByBusiness(@PathVariable Integer businessId) {
        return ResponseEntity.ok(service.listByBusiness(businessId));
    }

    @Operation(summary = "Update a subcategory")
    @PutMapping("/{id}")
    public ResponseEntity<SubCategoryResponse> update(@PathVariable Integer id, @RequestBody SubCategoryRequest req) {
        return ResponseEntity.ok(service.update(id, req));
    }

    @Operation(summary = "Delete a subcategory by ID")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
