package com.learning.configure.controller;

import com.learning.configure.dto.SubCategoryDetailRequest;
import com.learning.configure.dto.SubCategoryDetailResponse;
import com.learning.configure.service.SubCategoryDetailService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "SubCategory Detail API", description = "API for managing subcategory details")
@RequiredArgsConstructor
@RestController
@RequestMapping("/api/config/subcategory-details")
public class SubCategoryDetailController {

    private final SubCategoryDetailService service;

    @Operation(summary = "Create a new subcategory detail")
    @PostMapping
    public ResponseEntity<SubCategoryDetailResponse> create(@RequestBody SubCategoryDetailRequest req) {
        return ResponseEntity.ok(service.create(req));
    }

    @Operation(summary = "Get a subcategory detail by ID")
    @GetMapping("/{id}")
    public ResponseEntity<SubCategoryDetailResponse> get(@PathVariable Integer id) {
        return ResponseEntity.ok(service.get(id));
    }

    @Operation(summary = "List subcategory details by subcategory ID")
    @GetMapping("/subcategory/{subcategoryId}")
    public ResponseEntity<List<SubCategoryDetailResponse>> listBySubCategory(@PathVariable Integer subcategoryId) {
        return ResponseEntity.ok(service.listBySubCategory(subcategoryId));
    }

   /* @Operation(summary = "List all subcategory details")
    @GetMapping
    public ResponseEntity<List<SubCategoryDetailResponse>> listAll() {
        return ResponseEntity.ok(service.listAll());
    }*/

    @Operation(summary = "Update a subcategory detail")
    @PutMapping("/{id}")
    public ResponseEntity<SubCategoryDetailResponse> update(@PathVariable Integer id, @RequestBody SubCategoryDetailRequest req) {
        return ResponseEntity.ok(service.update(id, req));
    }

    @Operation(summary = "Delete a subcategory detail by ID")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
