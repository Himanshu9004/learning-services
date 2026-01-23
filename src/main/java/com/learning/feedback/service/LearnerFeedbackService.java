package com.learning.feedback.service;

import com.learning.feedback.dto.request.LearnerFeedbackRequest;
import com.learning.feedback.dto.response.LearnerFeedbackResponse;
import com.learning.feedback.entity.LearnerFeedbackEntity;
import com.learning.feedback.repository.LearnerFeedbackRepository;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class LearnerFeedbackService {

    @Autowired
    private LearnerFeedbackRepository learnerFeedbackRepository;

    public LearnerFeedbackResponse createFeedback(LearnerFeedbackRequest request) {
        LearnerFeedbackEntity entity = new LearnerFeedbackEntity();
        BeanUtils.copyProperties(request, entity);
        LearnerFeedbackEntity savedEntity = learnerFeedbackRepository.save(entity);
        LearnerFeedbackResponse response = new LearnerFeedbackResponse();
        BeanUtils.copyProperties(savedEntity, response);
        return response;
    }

    public LearnerFeedbackResponse getFeedbackById(Integer id) {
        Optional<LearnerFeedbackEntity> entity = learnerFeedbackRepository.findById(id);
        if (entity.isPresent()) {
            LearnerFeedbackResponse response = new LearnerFeedbackResponse();
            BeanUtils.copyProperties(entity.get(), response);
            return response;
        }
        return null;
    }

    public List<LearnerFeedbackResponse> getAllFeedbacks() {
        return learnerFeedbackRepository.findAll().stream()
                .map(entity -> {
                    LearnerFeedbackResponse response = new LearnerFeedbackResponse();
                    BeanUtils.copyProperties(entity, response);
                    return response;
                })
                .collect(Collectors.toList());
    }

    public LearnerFeedbackResponse updateFeedback(Integer id, LearnerFeedbackRequest request) {
        Optional<LearnerFeedbackEntity> entityOptional = learnerFeedbackRepository.findById(id);
        if (entityOptional.isPresent()) {
            LearnerFeedbackEntity entity = entityOptional.get();
            BeanUtils.copyProperties(request, entity, "id");
            LearnerFeedbackEntity updatedEntity = learnerFeedbackRepository.save(entity);
            LearnerFeedbackResponse response = new LearnerFeedbackResponse();
            BeanUtils.copyProperties(updatedEntity, response);
            return response;
        }
        return null;
    }

    public void deleteFeedback(Integer id) {
        learnerFeedbackRepository.deleteById(id);
    }
}
