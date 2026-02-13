package com.learning.configure.service;

import com.learning.configure.dto.BusinessRequest;
import com.learning.configure.dto.BusinessResponse;
import com.learning.configure.dao.entity.BusinessEntity;
import com.learning.configure.dao.repository.BusinessRepository;
import org.springframework.beans.BeanUtils;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class BusinessService {

    private final BusinessRepository repository;

    public BusinessService(BusinessRepository repository) {
        this.repository = repository;
    }

    public BusinessResponse create(BusinessRequest req) {
        if (req.getName() == null || req.getName().isBlank())
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "name required");
        BusinessEntity e = new BusinessEntity();
        BeanUtils.copyProperties(req, e);
        e.setCreatedAt(LocalDateTime.now());
        BusinessEntity saved = repository.save(e);
        return entityToResponse(saved);
    }

    public BusinessResponse get(Integer id) {
        BusinessEntity e = repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "business not found"));
        return entityToResponse(e);
    }

    public List<BusinessResponse> listAll() {
        return repository.findAll().stream().map(this::entityToResponse).collect(Collectors.toList());
    }

    public BusinessResponse update(Integer id, BusinessRequest req) {
        BusinessEntity e = repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "business not found"));
        if (req.getName() != null) e.setName(req.getName());
        if (req.getLabel() != null) e.setLabel(req.getLabel());
        if (req.getImageUrl() != null) e.setImageUrl(req.getImageUrl());
        if (req.getDescription() != null) e.setDescription(req.getDescription());
        if (req.getIsActive() != null) e.setIsActive(req.getIsActive());
        if (req.getLang() != null) e.setLang(req.getLang());
        if (req.getRegion() != null) e.setRegion(req.getRegion());
        e.setUpdatedAt(LocalDateTime.now());
        BusinessEntity saved = repository.save(e);
        return entityToResponse(saved);
    }

    public void delete(Integer id) {
        if (!repository.existsById(id)) throw new ResponseStatusException(HttpStatus.NOT_FOUND, "business not found");
        repository.deleteById(id);
    }

    private BusinessResponse entityToResponse(BusinessEntity e) {
        BusinessResponse r = new BusinessResponse();
        BeanUtils.copyProperties(e, r);
        return r;
    }
}

