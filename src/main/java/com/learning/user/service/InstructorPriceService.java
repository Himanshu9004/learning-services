package com.learning.user.service;

import com.learning.user.dto.InstructorPriceRequest;
import com.learning.user.dto.InstructorRateResponse;
import com.learning.user.dao.entity.InstructorPrice;
import com.learning.user.dao.repository.InstructorPriceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class InstructorPriceService {

    @Autowired
    private InstructorPriceRepository repository;

    public InstructorRateResponse createRate(InstructorPriceRequest request) {
        InstructorPrice entity = toEntity(request);
        repository.save(entity);
        return toResponse(entity);
    }

    public InstructorRateResponse updateRate(Long id, InstructorPriceRequest request) {
        InstructorPrice entity = repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Rate not found"));
        updateEntity(entity, request);
        repository.save(entity);
        return toResponse(entity);
    }

    public InstructorRateResponse getRate(Long id) {
        InstructorPrice entity = repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Rate not found"));
        return toResponse(entity);
    }

    public List<InstructorRateResponse> getAllRates() {
        return repository.findAll().stream().map(this::toResponse).collect(Collectors.toList());
    }

    public void deleteRate(Long id) {
        InstructorPrice entity = repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Rate not found"));
        repository.delete(entity);
    }

    private InstructorPrice toEntity(InstructorPriceRequest request) {
        InstructorPrice entity = new InstructorPrice();
        entity.setUserId(request.getUserId());
        entity.setSubCategoryId(request.getSubCategoryId());
        entity.setHourlyRate(request.getHourlyRate());
        entity.setCurrency(request.getCurrency());
        entity.setExperienceYears(request.getExperienceYears());
        entity.setDescription(request.getDescription());
        entity.setIsActive(request.getIsActive());
        return entity;
    }

    private void updateEntity(InstructorPrice entity, InstructorPriceRequest request) {
        if (request.getSubCategoryId() != null) entity.setSubCategoryId(request.getSubCategoryId());
        if (request.getHourlyRate() != null) entity.setHourlyRate(request.getHourlyRate());
        if (request.getCurrency() != null) entity.setCurrency(request.getCurrency());
        if (request.getExperienceYears() != null) entity.setExperienceYears(request.getExperienceYears());
        if (request.getDescription() != null) entity.setDescription(request.getDescription());
        if (request.getIsActive() != null) entity.setIsActive(request.getIsActive());
    }

    private InstructorRateResponse toResponse(InstructorPrice entity) {
        InstructorRateResponse response = new InstructorRateResponse();
        response.setId(entity.getId());
        response.setUserId(entity.getUserId());
        response.setSubCategoryId(entity.getSubCategoryId());
        response.setHourlyRate(entity.getHourlyRate());
        response.setCurrency(entity.getCurrency());
        response.setExperienceYears(entity.getExperienceYears());
        response.setDescription(entity.getDescription());
        response.setIsActive(entity.getIsActive());
        return response;
    }
}
