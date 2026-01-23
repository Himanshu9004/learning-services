package com.learning.user.service;

import com.learning.user.dto.InstructorStatResponse;
import com.learning.user.entity.InstructorStatEntity;
import com.learning.user.repository.InstructorStatRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.Optional;

@Service
public class InstructorStatService {

    @Autowired
    private InstructorStatRepository repository;

    public InstructorStatResponse getStats(String userId) {
        InstructorStatEntity entity = repository.findById(userId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Stats not found"));
        return toResponse(entity);
    }

    private InstructorStatResponse toResponse(InstructorStatEntity entity) {
        InstructorStatResponse response = new InstructorStatResponse();
        response.setUserId(entity.getUserId());
        response.setRatingAvg(entity.getRatingAvg());
        response.setReviewCount(entity.getReviewCount());
        response.setStudentsTaughtCount(entity.getStudentsTaughtCount());
        response.setCoursesCount(entity.getCoursesCount());
        response.setProfileViews(entity.getProfileViews());
        response.setResponseTimeMinutes(entity.getResponseTimeMinutes());
        return response;
    }
}
