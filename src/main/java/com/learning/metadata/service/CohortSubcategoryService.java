package com.learning.configure.service;

import com.learning.common.utility.ObjectMapperUtility;
import com.learning.configure.dao.entity.CohortSubcategory;
import com.learning.configure.dao.repository.CohortSubcategoryRepository;
import com.learning.configure.dto.CohortSubcategoryRequest;
import com.learning.configure.dto.CohortSubcategoryResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@RequiredArgsConstructor
@Service
public class CohortSubcategoryService {

    private final CohortSubcategoryRepository cohortSubcategoryRepository;

    public CohortSubcategoryResponse createCohortSubcategory(CohortSubcategoryRequest request) {
        CohortSubcategory cohortSubcategory = ObjectMapperUtility.mapNonNullProperties(request, CohortSubcategory.class);
        CohortSubcategory savedCohortSubcategory = cohortSubcategoryRepository.save(cohortSubcategory);
        return mapToResponse(savedCohortSubcategory);
    }

    public List<CohortSubcategoryResponse> getAllCohortSubcategories() {
        return cohortSubcategoryRepository.findAll().stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public CohortSubcategoryResponse getCohortSubcategoryById(Integer id) {
        CohortSubcategory cohortSubcategory = cohortSubcategoryRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cohort Subcategory not found with id: " + id));
        return mapToResponse(cohortSubcategory);
    }

    public CohortSubcategoryResponse updateCohortSubcategory(Integer id, CohortSubcategoryRequest request) {
        CohortSubcategory cohortSubcategory = cohortSubcategoryRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cohort Subcategory not found with id: " + id));
        ObjectMapperUtility.mapNonNullProperties(request, cohortSubcategory);
        CohortSubcategory updatedCohortSubcategory = cohortSubcategoryRepository.save(cohortSubcategory);
        return mapToResponse(updatedCohortSubcategory);
    }

    public void deleteCohortSubcategory(Integer id) {
        if (!cohortSubcategoryRepository.existsById(id)) {
            throw new RuntimeException("Cohort Subcategory not found with id: " + id);
        }
        cohortSubcategoryRepository.deleteById(id);
    }

    public List<CohortSubcategoryResponse> getCohortSubcategoriesByCategoryId(Integer categoryId) {
        return cohortSubcategoryRepository.findByCohortCategoryId(categoryId).stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public List<CohortSubcategoryResponse> getCohortSubcategoriesBySubCategoryId(Integer subCategoryId) {
        return cohortSubcategoryRepository.findBySubCategoryId(subCategoryId).stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public List<CohortSubcategoryResponse> getPopularCohortSubcategories() {
        return cohortSubcategoryRepository.findByIsPopular(true).stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public CohortSubcategoryResponse getCohortSubcategoryBySlug(String slug) {
        CohortSubcategory cohortSubcategory = cohortSubcategoryRepository.findBySlug(slug)
                .orElseThrow(() -> new RuntimeException("Cohort Subcategory not found with slug: " + slug));
        return mapToResponse(cohortSubcategory);
    }

    private CohortSubcategoryResponse mapToResponse(CohortSubcategory cohortSubcategory) {
        return ObjectMapperUtility.mapNonNullProperties(cohortSubcategory, CohortSubcategoryResponse.class);
    }
}

