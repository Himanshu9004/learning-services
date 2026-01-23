package com.learning.configure.service;

import com.learning.configure.dto.CategoryRequest;
import com.learning.configure.dto.CategoryResponse;
import com.learning.configure.dao.entity.CategoryEntity;
import com.learning.configure.dao.repository.CategoryRepository;
import com.learning.configure.dao.repository.BusinessRepository;
import org.springframework.beans.BeanUtils;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class CategoryService {

    private final CategoryRepository repository;
    private final BusinessRepository businessRepository;

    public CategoryService(CategoryRepository repository, BusinessRepository businessRepository) { this.repository = repository; this.businessRepository = businessRepository; }

    public CategoryResponse create(CategoryRequest req) {
        if (req.getBusinessId() == null) throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "businessId required");
        // verify business exists
        if (!businessRepository.existsById(req.getBusinessId())) throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "business not found");
        if (req.getName() == null || req.getName().isBlank()) throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "name required");
        CategoryEntity e = new CategoryEntity();
        BeanUtils.copyProperties(req, e);
        e.setCreatedAt(LocalDateTime.now());
        CategoryEntity saved = repository.save(e);
        return entityToResponse(saved);
    }

    public CategoryResponse get(Integer id) {
        CategoryEntity e = repository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "category not found"));
        return entityToResponse(e);
    }

    public List<CategoryResponse> listByBusiness(Integer businessId) {
        return repository.findByBusinessId(businessId).stream().map(this::entityToResponse).collect(Collectors.toList());
    }

    public List<CategoryResponse> listAll() {
        return repository.findAll().stream().map(this::entityToResponse).collect(Collectors.toList());
    }

    public CategoryResponse update(Integer id, CategoryRequest req) {
        CategoryEntity e = repository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "category not found"));
        if (req.getName() != null) e.setName(req.getName());
        if (req.getLabel() != null) e.setLabel(req.getLabel());
        if (req.getImageUrl() != null) e.setImageUrl(req.getImageUrl());
        if (req.getDescription() != null) e.setDescription(req.getDescription());
        if (req.getLang() != null) e.setLang(req.getLang());
        if (req.getIsActive() != null) e.setIsActive(req.getIsActive());
        if (req.getDisplayOrder() != null) e.setDisplayOrder(req.getDisplayOrder());
        e.setUpdatedAt(LocalDateTime.now());
        CategoryEntity saved = repository.save(e);
        return entityToResponse(saved);
    }

    public void delete(Integer id) {
        if (!repository.existsById(id)) throw new ResponseStatusException(HttpStatus.NOT_FOUND, "category not found");
        repository.deleteById(id);
    }

    private CategoryResponse entityToResponse(CategoryEntity e) {
        CategoryResponse r = new CategoryResponse();
        BeanUtils.copyProperties(e, r);
        return r;
    }
}
