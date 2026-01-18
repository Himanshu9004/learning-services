package com.learning.configure.controller;

import com.learning.configure.dto.SubCategoryDetailRequest;
import com.learning.configure.dto.SubCategoryDetailResponse;
import com.learning.configure.service.SubCategoryDetailService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RequiredArgsConstructor
@RestController
@RequestMapping("/api/config/sub-category-details")
public class SubCategoryDetailController {

    private final SubCategoryDetailService service;

    @PostMapping
    public ResponseEntity<SubCategoryDetailResponse> create(@RequestBody SubCategoryDetailRequest req) {
        return ResponseEntity.ok(service.create(req));
    }

    @GetMapping("/{id}")
    public ResponseEntity<SubCategoryDetailResponse> get(@PathVariable Integer id) {
        return ResponseEntity.ok(service.get(id));
    }

    @GetMapping("/sub-category/{subCategoryId}")
    public ResponseEntity<List<SubCategoryDetailResponse>> listBySubCategory(@PathVariable Integer subCategoryId) {
        return ResponseEntity.ok(service.listBySubCategory(subCategoryId));
    }

    @PutMapping("/{id}")
    public ResponseEntity<SubCategoryDetailResponse> update(@PathVariable Integer id, @RequestBody SubCategoryDetailRequest req) {
        return ResponseEntity.ok(service.update(id, req));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}

