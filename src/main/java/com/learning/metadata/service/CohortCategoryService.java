package com.learning.configure.service;


import com.learning.common.utility.ObjectMapperUtility;
import com.learning.configure.dao.entity.CohortCategory;
import com.learning.configure.dao.repository.CohortCategoryRepository;
import com.learning.configure.dto.CohortCategoryRequest;
import com.learning.configure.dto.CohortCategoryResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@RequiredArgsConstructor
@Service
public class CohortCategoryService {

    private final CohortCategoryRepository cohortCategoryRepository;

    public CohortCategoryResponse createCohortCategory(CohortCategoryRequest request) {
        CohortCategory cohortCategory = ObjectMapperUtility.mapNonNullProperties(request, CohortCategory.class);
        CohortCategory savedCohortCategory = cohortCategoryRepository.save(cohortCategory);
        return mapToResponse(savedCohortCategory);
    }

    public List<CohortCategoryResponse> getAllCohortCategories() {
        return cohortCategoryRepository.findAll().stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public CohortCategoryResponse getCohortCategoryById(Integer id) {
        CohortCategory cohortCategory = cohortCategoryRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cohort Category not found with id: " + id));
        return mapToResponse(cohortCategory);
    }

    public CohortCategoryResponse updateCohortCategory(Integer id, CohortCategoryRequest request) {
        CohortCategory cohortCategory = cohortCategoryRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cohort Category not found with id: " + id));
        ObjectMapperUtility.mapNonNullProperties(request, cohortCategory);
        CohortCategory updatedCohortCategory = cohortCategoryRepository.save(cohortCategory);
        return mapToResponse(updatedCohortCategory);
    }

    public void deleteCohortCategory(Integer id) {
        if (!cohortCategoryRepository.existsById(id)) {
            throw new RuntimeException("Cohort Category not found with id: " + id);
        }
        cohortCategoryRepository.deleteById(id);
    }

    public List<CohortCategoryResponse> getCohortCategoriesByBusinessId(Integer businessId) {
        return cohortCategoryRepository.findByBusinessId(businessId).stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public List<CohortCategoryResponse> getCohortCategoriesByCategoryId(Integer categoryId) {
        return cohortCategoryRepository.findByCategoryId(categoryId).stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public List<CohortCategoryResponse> getPopularCohortCategories() {
        return cohortCategoryRepository.findByIsPopular(true).stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public CohortCategoryResponse getCohortCategoryBySlug(String slug) {
        CohortCategory cohortCategory = cohortCategoryRepository.findBySlug(slug)
                .orElseThrow(() -> new RuntimeException("Cohort Category not found with slug: " + slug));
        return mapToResponse(cohortCategory);
    }

    private CohortCategoryResponse mapToResponse(CohortCategory cohortCategory) {
        return ObjectMapperUtility.mapNonNullProperties(cohortCategory, CohortCategoryResponse.class);
    }
}

