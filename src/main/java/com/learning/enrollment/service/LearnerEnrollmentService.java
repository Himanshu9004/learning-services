package com.learning.enrollment.service;

import com.learning.enrollment.dto.LearnerEnrollmentRequest;
import com.learning.enrollment.dto.LearnerEnrollmentResponse;
import com.learning.enrollment.entity.LearnerEnrollmentEntity;
import com.learning.enrollment.repository.LearnerEnrollmentRepository;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class LearnerEnrollmentService {

    @Autowired
    private LearnerEnrollmentRepository repository;

    public LearnerEnrollmentResponse createEnrollment(LearnerEnrollmentRequest request) {
        LearnerEnrollmentEntity entity = new LearnerEnrollmentEntity();
        BeanUtils.copyProperties(request, entity);
        repository.save(entity);
        return toResponse(entity);
    }

    public LearnerEnrollmentResponse updateEnrollment(Long id, LearnerEnrollmentRequest request) {
        LearnerEnrollmentEntity entity = repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Enrollment not found"));
        BeanUtils.copyProperties(request, entity, "id", "enrolledAt");
        repository.save(entity);
        return toResponse(entity);
    }

    public LearnerEnrollmentResponse getEnrollment(Long id) {
        LearnerEnrollmentEntity entity = repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Enrollment not found"));
        return toResponse(entity);
    }

    public List<LearnerEnrollmentResponse> getAllEnrollments() {
        return repository.findAll().stream().map(this::toResponse).collect(Collectors.toList());
    }

    public void deleteEnrollment(Long id) {
        LearnerEnrollmentEntity entity = repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Enrollment not found"));
        repository.delete(entity);
    }

    private LearnerEnrollmentResponse toResponse(LearnerEnrollmentEntity entity) {
        LearnerEnrollmentResponse response = new LearnerEnrollmentResponse();
        BeanUtils.copyProperties(entity, response);
        return response;
    }
}
