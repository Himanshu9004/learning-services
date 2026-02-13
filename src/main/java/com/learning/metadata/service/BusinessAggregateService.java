package com.learning.configure.service;

import com.learning.configure.dto.*;
import com.learning.configure.dao.repository.BusinessAggregatorView;
import com.learning.configure.dao.repository.BusinessRepository;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class BusinessAggregateService {

    private final BusinessRepository businessRepository;

    public BusinessAggregateService(BusinessRepository businessRepository) {
        this.businessRepository = businessRepository;
    }

    public List<Map<String, Object>> getAllBusinessesFull() {
        List<BusinessAggregatorView> rows = businessRepository.findAllBusinessCategorySubcategory();

        Map<Integer, Map<String, Object>> businessMap = assembleBusinessMap(rows);
        return new ArrayList<>(businessMap.values());
    }

    public Map<String, Object> getBusinessFullByJoin(Integer businessId) {
        List<BusinessAggregatorView> rows = businessRepository.findBusinessCategorySubcategoryByBusinessId(businessId);
        if (rows == null || rows.isEmpty()) {
            return null; // caller should handle null -> 404
        }

        Map<Integer, Map<String, Object>> businessMap = assembleBusinessMap(rows);
        return businessMap.get(businessId);
    }

    // Extracted helper: assemble a businessId -> BusinessFullResponse map from projection rows
    private Map<Integer, Map<String, Object>> assembleBusinessMap(List<BusinessAggregatorView> rows) {
        Map<Integer, Map<String, Object>> businessMap = new LinkedHashMap<>();
        if (rows == null) return businessMap;

        for (BusinessAggregatorView r : rows) {
            Integer bId = r.getBusinessId();
            Map<String, Object> bFull = businessMap.computeIfAbsent(bId, id -> {
                Map<String, Object> businessData = new HashMap<>();
                businessData.put("id", r.getBusinessId());
                businessData.put("name", r.getBusinessName());
                businessData.put("label", r.getBusinessLabel());
                businessData.put("type", r.getBusinessType());
                businessData.put("categories", new ArrayList<Map<String, Object>>());
                return businessData;
            });

            // category
            Integer cId = r.getCategoryId();
            if (cId == null) continue;

            List<Map<String, Object>> categories = (List<Map<String, Object>>) bFull.get("categories");
            Optional<Map<String, Object>> existingCat = categories.stream()
                    .filter(cw -> cw.get("id").equals(cId)).findFirst();
            Map<String, Object> cw = existingCat.orElseGet(() -> {
                Map<String, Object> newCw = new HashMap<>();
                newCw.put("id", r.getCategoryId());
                newCw.put("businessId", r.getBusinessId());
                newCw.put("name", r.getCategoryName());
                newCw.put("label", r.getCategoryLabel());
                newCw.put("type", r.getCategoryType());
                newCw.put("subCategories", new ArrayList<Map<String, Object>>());
                categories.add(newCw);
                return newCw;
            });

            // subcategory
            Integer sId = r.getSubCategoryId();
            if (sId != null) {
                Map<String, Object> sr = new HashMap<>();
                sr.put("id", r.getSubCategoryId());
                sr.put("categoryId", r.getCategoryId());
                sr.put("businessId", r.getBusinessId());
                sr.put("name", r.getSubCategoryName());
                sr.put("label", r.getSubCategoryLabel());
                ((List<Map<String, Object>>) cw.get("subCategories")).add(sr);
            }
        }

        return businessMap;
    }
}
