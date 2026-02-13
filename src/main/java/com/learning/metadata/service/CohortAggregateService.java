package com.learning.configure.service;

import com.learning.configure.dao.repository.CohortAggregatorView;
import com.learning.configure.dao.repository.CohortCategoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
@RequiredArgsConstructor
public class CohortAggregateService {

    private final CohortCategoryRepository cohortCategoryRepository;

    public List<Map<String, Object>> getAllCohortCategoriesFull() {
        List<CohortAggregatorView> rows = cohortCategoryRepository.findAllCohortCategoryWithSubcategories();
        Map<Integer, Map<String, Object>> cohortCategoryMap = assembleCohortCategoryMap(rows);
        return new ArrayList<>(cohortCategoryMap.values());
    }

    public Map<String, Object> getCohortCategoryFullById(Integer cohortCategoryId) {
        List<CohortAggregatorView> rows = cohortCategoryRepository.findCohortCategoryWithSubcategoriesById(cohortCategoryId);
        if (rows == null || rows.isEmpty()) {
            return null; // caller should handle null -> 404
        }

        Map<Integer, Map<String, Object>> cohortCategoryMap = assembleCohortCategoryMap(rows);
        return cohortCategoryMap.get(cohortCategoryId);
    }

    private Map<Integer, Map<String, Object>> assembleCohortCategoryMap(List<CohortAggregatorView> rows) {
        Map<Integer, Map<String, Object>> cohortCategoryMap = new LinkedHashMap<>();
        if (rows == null) return cohortCategoryMap;

        for (CohortAggregatorView r : rows) {
            Integer ccId = r.getCohortCategoryId();
            Map<String, Object> ccFull = cohortCategoryMap.computeIfAbsent(ccId, id -> {
                Map<String, Object> cohortCategoryData = new HashMap<>();
                cohortCategoryData.put("id", r.getCohortCategoryId());
                cohortCategoryData.put("businessId", r.getBusinessId());
                cohortCategoryData.put("categoryId", r.getCategoryId());
                cohortCategoryData.put("name", r.getCohortCategoryName());
                cohortCategoryData.put("slug", r.getCohortCategorySlug());
                cohortCategoryData.put("iconUrl", r.getCohortCategoryIconUrl());
                cohortCategoryData.put("description", r.getCohortCategoryDescription());
                cohortCategoryData.put("isPopular", r.getCohortCategoryIsPopular());
                cohortCategoryData.put("subcategories", new ArrayList<Map<String, Object>>());
                return cohortCategoryData;
            });

            // subcategory
            Integer csId = r.getCohortSubcategoryId();
            if (csId != null) {
                @SuppressWarnings("unchecked")
                List<Map<String, Object>> subcategories = (List<Map<String, Object>>) ccFull.get("subcategories");

                // Check if subcategory already exists (in case of duplicate rows)
                boolean exists = subcategories.stream()
                        .anyMatch(sc -> sc.get("id").equals(csId));

                if (!exists) {
                    Map<String, Object> subcategoryData = new HashMap<>();
                    subcategoryData.put("id", r.getCohortSubcategoryId());
                    subcategoryData.put("categoryId", r.getCohortCategoryId());
                    subcategoryData.put("subCategoryId", r.getSubCategoryId());
                    subcategoryData.put("name", r.getCohortSubcategoryName());
                    subcategoryData.put("slug", r.getCohortSubcategorySlug());
                    subcategoryData.put("iconUrl", r.getCohortSubcategoryIconUrl());
                    subcategoryData.put("description", r.getCohortSubcategoryDescription());
                    subcategoryData.put("optionValue", r.getCohortSubcategoryOptionValue());
                    subcategoryData.put("isPopular", r.getCohortSubcategoryIsPopular());
                    subcategories.add(subcategoryData);
                }
            }
        }

        return cohortCategoryMap;
    }
}

