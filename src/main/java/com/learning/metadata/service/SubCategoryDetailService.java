package com.learning.configure.service;

import com.learning.configure.dto.SubCategoryDetailRequest;
import com.learning.configure.dto.SubCategoryDetailResponse;
import com.learning.configure.dao.entity.SubCategoryDetailEntity;
import com.learning.configure.dao.repository.SubCategoryDetailRepository;
import com.learning.configure.dao.repository.SubCategoryRepository;
import org.springframework.beans.BeanUtils;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class SubCategoryDetailService {

    private final SubCategoryDetailRepository repository;
    private final SubCategoryRepository subCategoryRepository;

    public SubCategoryDetailService(SubCategoryDetailRepository repository, SubCategoryRepository subCategoryRepository) { this.repository = repository; this.subCategoryRepository = subCategoryRepository; }

    public SubCategoryDetailResponse create(SubCategoryDetailRequest req) {
        if (req.getSubCategoryId() == null) throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "subCategoryId required");
        // verify sub-category exists
        if (!subCategoryRepository.existsById(req.getSubCategoryId())) throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "sub-category not found");
        if (req.getName() == null || req.getName().isBlank()) throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "name required");
        SubCategoryDetailEntity e = new SubCategoryDetailEntity();
        BeanUtils.copyProperties(req, e);
        e.setCreatedAt(LocalDateTime.now());
        SubCategoryDetailEntity saved = repository.save(e);
        return entityToResponse(saved);
    }

    public SubCategoryDetailResponse get(Integer id) {
        SubCategoryDetailEntity e = repository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "sub-category detail not found"));
        return entityToResponse(e);
    }

    public List<SubCategoryDetailResponse> listBySubCategory(Integer subCategoryId) {
        return repository.findBySubCategoryId(subCategoryId).stream().map(this::entityToResponse).collect(Collectors.toList());
    }

    public SubCategoryDetailResponse update(Integer id, SubCategoryDetailRequest req) {
        SubCategoryDetailEntity e = repository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "sub-category detail not found"));
        if (req.getName() != null) e.setName(req.getName());
        if (req.getLabel() != null) e.setLabel(req.getLabel());
        if (req.getDescription() != null) e.setDescription(req.getDescription());
        if (req.getParams() != null) e.setParams(req.getParams());
        if (req.getIsActive() != null) e.setIsActive(req.getIsActive());
        e.setUpdatedAt(LocalDateTime.now());
        SubCategoryDetailEntity saved = repository.save(e);
        return entityToResponse(saved);
    }

    public void delete(Integer id) {
        if (!repository.existsById(id)) throw new ResponseStatusException(HttpStatus.NOT_FOUND, "sub-category detail not found");
        repository.deleteById(id);
    }

    private SubCategoryDetailResponse entityToResponse(SubCategoryDetailEntity e) {
        SubCategoryDetailResponse r = new SubCategoryDetailResponse();
        BeanUtils.copyProperties(e, r);
        return r;
    }
}
