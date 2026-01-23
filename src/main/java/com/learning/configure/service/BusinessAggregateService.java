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

    public List<BusinessFullResponse> getAllBusinessesFull() {
        List<BusinessAggregatorView> rows = businessRepository.findAllBusinessCategorySubcategory();

        Map<Integer, BusinessFullResponse> businessMap = assembleBusinessMap(rows);
        return new ArrayList<>(businessMap.values());
    }

    public BusinessFullResponse getBusinessFullByJoin(Integer businessId) {
        List<BusinessAggregatorView> rows = businessRepository.findBusinessCategorySubcategoryByBusinessId(businessId);
        if (rows == null || rows.isEmpty()) {
            return null; // caller should handle null -> 404
        }

        Map<Integer, BusinessFullResponse> businessMap = assembleBusinessMap(rows);
        return businessMap.get(businessId);
    }

    // Extracted helper: assemble a businessId -> BusinessFullResponse map from projection rows
    private Map<Integer, BusinessFullResponse> assembleBusinessMap(List<BusinessAggregatorView> rows) {
        Map<Integer, BusinessFullResponse> businessMap = new LinkedHashMap<>();
        if (rows == null) return businessMap;

        for (BusinessAggregatorView r : rows) {
            Integer bId = r.getBusinessId();
            BusinessFullResponse bFull = businessMap.computeIfAbsent(bId, id -> {
                BusinessFullResponse bf = new BusinessFullResponse();
                BusinessResponse br = new BusinessResponse();
                br.setId(r.getBusinessId());
                br.setName(r.getBusinessName());
                br.setLabel(r.getBusinessLabel());
                bf.setBusiness(br);
                bf.setCategories(new ArrayList<>());
                return bf;
            });

            // category
            Integer cId = r.getCategoryId();
            if (cId == null) continue;

            Optional<CategoryWithSubcategoriesResponse> existingCat = bFull.getCategories().stream()
                    .filter(cw -> cw.getCategory().getId().equals(cId)).findFirst();
            CategoryWithSubcategoriesResponse cw = existingCat.orElseGet(() -> {
                CategoryWithSubcategoriesResponse newCw = new CategoryWithSubcategoriesResponse();
                CategoryResponse cr = new CategoryResponse();
                cr.setId(r.getCategoryId());
                cr.setBusinessId(r.getBusinessId());
                cr.setName(r.getCategoryName());
                cr.setLabel(r.getCategoryLabel());
                newCw.setCategory(cr);
                newCw.setSubCategories(new ArrayList<>());
                bFull.getCategories().add(newCw);
                return newCw;
            });

            // subcategory
            Integer sId = r.getSubCategoryId();
            if (sId != null) {
                SubCategoryResponse sr = new SubCategoryResponse();
                sr.setId(r.getSubCategoryId());
                sr.setCategoryId(r.getCategoryId());
                sr.setBusinessId(r.getBusinessId());
                sr.setName(r.getSubCategoryName());
                sr.setLabel(r.getSubCategoryLabel());
                cw.getSubCategories().add(sr);
            }
        }

        return businessMap;
    }
}

