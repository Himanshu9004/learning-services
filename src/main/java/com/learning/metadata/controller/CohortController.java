package com.learning.configure.controller;


import com.learning.configure.dto.CohortCategoryRequest;
import com.learning.configure.dto.CohortCategoryResponse;
import com.learning.configure.dto.CohortSubcategoryRequest;
import com.learning.configure.dto.CohortSubcategoryResponse;
import com.learning.configure.service.CohortAggregateService;
import com.learning.configure.service.CohortCategoryService;
import com.learning.configure.service.CohortSubcategoryService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import java.util.List;
import java.util.Map;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@Tag(name = "Cohort API", description = "API for managing cohort categories and subcategories")
@RestController
@RequestMapping("/api/config/cohorts")
@RequiredArgsConstructor
public class CohortController {

    private final CohortCategoryService cohortCategoryService;
    private final CohortSubcategoryService cohortSubcategoryService;
    private final CohortAggregateService cohortAggregateService;

    // ==================== Cohort Aggregate Endpoints ====================

    @Operation(summary = "Get all cohort categories with their subcategories")
    @GetMapping("/full")
    public ResponseEntity<List<Map<String, Object>>> getAllCohortCategoriesFull() {
        List<Map<String, Object>> result = cohortAggregateService.getAllCohortCategoriesFull();
        return new ResponseEntity<>(result, HttpStatus.OK);
    }

    @Operation(summary = "Get cohort category with subcategories by ID")
    @GetMapping("/{id}/full")
    public ResponseEntity<Map<String, Object>> getCohortCategoryFullById(@PathVariable Integer id) {
        Map<String, Object> result = cohortAggregateService.getCohortCategoryFullById(id);
        if (result == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(result, HttpStatus.OK);
    }

    // ==================== Cohort Category Endpoints ====================

    @Operation(summary = "Create a new cohort category")
    @PostMapping("/categories")
    public ResponseEntity<CohortCategoryResponse> createCohortCategory(@RequestBody CohortCategoryRequest request) {
        CohortCategoryResponse response = cohortCategoryService.createCohortCategory(request);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @Operation(summary = "Get all cohort categories")
    @GetMapping("/categories")
    public ResponseEntity<List<CohortCategoryResponse>> getAllCohortCategories() {
        List<CohortCategoryResponse> categories = cohortCategoryService.getAllCohortCategories();
        return new ResponseEntity<>(categories, HttpStatus.OK);
    }

    @Operation(summary = "Get cohort category by ID")
    @GetMapping("/categories/{id}")
    public ResponseEntity<CohortCategoryResponse> getCohortCategoryById(@PathVariable Integer id) {
        CohortCategoryResponse category = cohortCategoryService.getCohortCategoryById(id);
        return new ResponseEntity<>(category, HttpStatus.OK);
    }

    @Operation(summary = "Get cohort category by slug")
    @GetMapping("/categories/slug/{slug}")
    public ResponseEntity<CohortCategoryResponse> getCohortCategoryBySlug(@PathVariable String slug) {
        CohortCategoryResponse category = cohortCategoryService.getCohortCategoryBySlug(slug);
        return new ResponseEntity<>(category, HttpStatus.OK);
    }

    @Operation(summary = "Get cohort categories by business ID")
    @GetMapping("/categories/business/{businessId}")
    public ResponseEntity<List<CohortCategoryResponse>> getCohortCategoriesByBusinessId(@PathVariable Integer businessId) {
        List<CohortCategoryResponse> categories = cohortCategoryService.getCohortCategoriesByBusinessId(businessId);
        return new ResponseEntity<>(categories, HttpStatus.OK);
    }

    @Operation(summary = "Get cohort categories by category ID")
    @GetMapping("/categories/category/{categoryId}")
    public ResponseEntity<List<CohortCategoryResponse>> getCohortCategoriesByCategoryId(@PathVariable Integer categoryId) {
        List<CohortCategoryResponse> categories = cohortCategoryService.getCohortCategoriesByCategoryId(categoryId);
        return new ResponseEntity<>(categories, HttpStatus.OK);
    }

    @Operation(summary = "Get popular cohort categories")
    @GetMapping("/categories/popular")
    public ResponseEntity<List<CohortCategoryResponse>> getPopularCohortCategories() {
        List<CohortCategoryResponse> categories = cohortCategoryService.getPopularCohortCategories();
        return new ResponseEntity<>(categories, HttpStatus.OK);
    }

    @Operation(summary = "Update cohort category by ID")
    @PutMapping("/categories/{id}")
    public ResponseEntity<CohortCategoryResponse> updateCohortCategory(@PathVariable Integer id, @RequestBody CohortCategoryRequest request) {
        CohortCategoryResponse updatedCategory = cohortCategoryService.updateCohortCategory(id, request);
        return new ResponseEntity<>(updatedCategory, HttpStatus.OK);
    }

    @Operation(summary = "Delete cohort category by ID")
    @DeleteMapping("/categories/{id}")
    public ResponseEntity<Void> deleteCohortCategory(@PathVariable Integer id) {
        cohortCategoryService.deleteCohortCategory(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    // ==================== Cohort Subcategory Endpoints ====================

    @Operation(summary = "Create a new cohort subcategory")
    @PostMapping("/subcategories")
    public ResponseEntity<CohortSubcategoryResponse> createCohortSubcategory(@RequestBody CohortSubcategoryRequest request) {
        CohortSubcategoryResponse response = cohortSubcategoryService.createCohortSubcategory(request);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @Operation(summary = "Get all cohort subcategories")
    @GetMapping("/subcategories")
    public ResponseEntity<List<CohortSubcategoryResponse>> getAllCohortSubcategories() {
        List<CohortSubcategoryResponse> subcategories = cohortSubcategoryService.getAllCohortSubcategories();
        return new ResponseEntity<>(subcategories, HttpStatus.OK);
    }

    @Operation(summary = "Get cohort subcategory by ID")
    @GetMapping("/subcategories/{id}")
    public ResponseEntity<CohortSubcategoryResponse> getCohortSubcategoryById(@PathVariable Integer id) {
        CohortSubcategoryResponse subcategory = cohortSubcategoryService.getCohortSubcategoryById(id);
        return new ResponseEntity<>(subcategory, HttpStatus.OK);
    }

    @Operation(summary = "Get cohort subcategory by slug")
    @GetMapping("/subcategories/slug/{slug}")
    public ResponseEntity<CohortSubcategoryResponse> getCohortSubcategoryBySlug(@PathVariable String slug) {
        CohortSubcategoryResponse subcategory = cohortSubcategoryService.getCohortSubcategoryBySlug(slug);
        return new ResponseEntity<>(subcategory, HttpStatus.OK);
    }

    @Operation(summary = "Get cohort subcategories by category ID")
    @GetMapping("/subcategories/category/{categoryId}")
    public ResponseEntity<List<CohortSubcategoryResponse>> getCohortSubcategoriesByCategoryId(@PathVariable Integer categoryId) {
        List<CohortSubcategoryResponse> subcategories = cohortSubcategoryService.getCohortSubcategoriesByCategoryId(categoryId);
        return new ResponseEntity<>(subcategories, HttpStatus.OK);
    }

    @Operation(summary = "Get cohort subcategories by subcategory ID")
    @GetMapping("/subcategories/subcategory/{subCategoryId}")
    public ResponseEntity<List<CohortSubcategoryResponse>> getCohortSubcategoriesBySubCategoryId(@PathVariable Integer subCategoryId) {
        List<CohortSubcategoryResponse> subcategories = cohortSubcategoryService.getCohortSubcategoriesBySubCategoryId(subCategoryId);
        return new ResponseEntity<>(subcategories, HttpStatus.OK);
    }

    @Operation(summary = "Get popular cohort subcategories")
    @GetMapping("/subcategories/popular")
    public ResponseEntity<List<CohortSubcategoryResponse>> getPopularCohortSubcategories() {
        List<CohortSubcategoryResponse> subcategories = cohortSubcategoryService.getPopularCohortSubcategories();
        return new ResponseEntity<>(subcategories, HttpStatus.OK);
    }

    @Operation(summary = "Update cohort subcategory by ID")
    @PutMapping("/subcategories/{id}")
    public ResponseEntity<CohortSubcategoryResponse> updateCohortSubcategory(@PathVariable Integer id, @RequestBody CohortSubcategoryRequest request) {
        CohortSubcategoryResponse updatedSubcategory = cohortSubcategoryService.updateCohortSubcategory(id, request);
        return new ResponseEntity<>(updatedSubcategory, HttpStatus.OK);
    }

    @Operation(summary = "Delete cohort subcategory by ID")
    @DeleteMapping("/subcategories/{id}")
    public ResponseEntity<Void> deleteCohortSubcategory(@PathVariable Integer id) {
        cohortSubcategoryService.deleteCohortSubcategory(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}

