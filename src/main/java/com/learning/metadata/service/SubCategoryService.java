package com.learning.configure.service;

import com.learning.configure.dto.SubCategoryRequest;
import com.learning.configure.dto.SubCategoryResponse;
import com.learning.configure.dao.entity.SubCategoryEntity;
import com.learning.configure.dao.repository.SubCategoryRepository;
import com.learning.configure.dao.repository.CategoryRepository;
import org.springframework.beans.BeanUtils;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class SubCategoryService {

    private final SubCategoryRepository repository;
    private final CategoryRepository categoryRepository;

    public SubCategoryService(SubCategoryRepository repository, CategoryRepository categoryRepository) { this.repository = repository; this.categoryRepository = categoryRepository; }

    public SubCategoryResponse create(SubCategoryRequest req) {
        if (req.getCategoryId() == null) throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "categoryId required");
        // verify category exists
        if (!categoryRepository.existsById(req.getCategoryId())) throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "category not found");
        if (req.getName() == null || req.getName().isBlank()) throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "name required");
        SubCategoryEntity e = new SubCategoryEntity();
        BeanUtils.copyProperties(req, e);
        e.setCreatedAt(LocalDateTime.now());
        SubCategoryEntity saved = repository.save(e);
        return entityToResponse(saved);
    }

    public SubCategoryResponse get(Integer id) {
        SubCategoryEntity e = repository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "sub-category not found"));
        return entityToResponse(e);
    }

    public List<SubCategoryResponse> listByCategory(Integer categoryId) {
        return repository.findByCategoryId(categoryId).stream().map(this::entityToResponse).collect(Collectors.toList());
    }

    public List<SubCategoryResponse> listByBusiness(Integer businessId) {
        return repository.findByBusinessId(businessId).stream().map(this::entityToResponse).collect(Collectors.toList());
    }

    public SubCategoryResponse update(Integer id, SubCategoryRequest req) {
        SubCategoryEntity e = repository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "sub-category not found"));
        if (req.getName() != null) e.setName(req.getName());
        if (req.getLabel() != null) e.setLabel(req.getLabel());
        if (req.getImageUrl() != null) e.setImageUrl(req.getImageUrl());
        if (req.getDescription() != null) e.setDescription(req.getDescription());
        if (req.getLang() != null) e.setLang(req.getLang());
        if (req.getIsActive() != null) e.setIsActive(req.getIsActive());
        if (req.getDisplayOrder() != null) e.setDisplayOrder(req.getDisplayOrder());
        e.setUpdatedAt(LocalDateTime.now());
        SubCategoryEntity saved = repository.save(e);
        return entityToResponse(saved);
    }

    public void delete(Integer id) {
        if (!repository.existsById(id)) throw new ResponseStatusException(HttpStatus.NOT_FOUND, "sub-category not found");
        repository.deleteById(id);
    }

    private SubCategoryResponse entityToResponse(SubCategoryEntity e) {
        SubCategoryResponse r = new SubCategoryResponse();
        BeanUtils.copyProperties(e, r);
        return r;
    }
}
