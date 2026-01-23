package com.learning.feedback.service;

import com.learning.feedback.dto.request.InstructorFeedbackRequest;
import com.learning.feedback.dto.response.InstructorFeedbackResponse;
import com.learning.feedback.entity.InstructorFeedbackEntity;
import com.learning.feedback.repository.InstructorFeedbackRepository;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class InstructorFeedbackService {

    @Autowired
    private InstructorFeedbackRepository instructorFeedbackRepository;

    public InstructorFeedbackResponse createFeedback(InstructorFeedbackRequest request) {
        InstructorFeedbackEntity entity = new InstructorFeedbackEntity();
        BeanUtils.copyProperties(request, entity);
        InstructorFeedbackEntity savedEntity = instructorFeedbackRepository.save(entity);
        InstructorFeedbackResponse response = new InstructorFeedbackResponse();
        BeanUtils.copyProperties(savedEntity, response);
        return response;
    }

    public InstructorFeedbackResponse getFeedbackById(Integer id) {
        Optional<InstructorFeedbackEntity> entity = instructorFeedbackRepository.findById(id);
        if (entity.isPresent()) {
            InstructorFeedbackResponse response = new InstructorFeedbackResponse();
            BeanUtils.copyProperties(entity.get(), response);
            return response;
        }
        return null;
    }

    public List<InstructorFeedbackResponse> getAllFeedbacks() {
        return instructorFeedbackRepository.findAll().stream()
                .map(entity -> {
                    InstructorFeedbackResponse response = new InstructorFeedbackResponse();
                    BeanUtils.copyProperties(entity, response);
                    return response;
                })
                .collect(Collectors.toList());
    }

    public InstructorFeedbackResponse updateFeedback(Integer id, InstructorFeedbackRequest request) {
        Optional<InstructorFeedbackEntity> entityOptional = instructorFeedbackRepository.findById(id);
        if (entityOptional.isPresent()) {
            InstructorFeedbackEntity entity = entityOptional.get();
            BeanUtils.copyProperties(request, entity, "id");
            InstructorFeedbackEntity updatedEntity = instructorFeedbackRepository.save(entity);
            InstructorFeedbackResponse response = new InstructorFeedbackResponse();
            BeanUtils.copyProperties(updatedEntity, response);
            return response;
        }
        return null;
    }

    public void deleteFeedback(Integer id) {
        instructorFeedbackRepository.deleteById(id);
    }
}
