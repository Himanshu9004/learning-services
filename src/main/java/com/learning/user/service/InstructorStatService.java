package com.learning.user.service;

import com.learning.user.dto.InstructorStatResponse;
import com.learning.user.dao.entity.InstructorStats;
import com.learning.user.dao.repository.InstructorStatRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class InstructorStatService {

    @Autowired
    private InstructorStatRepository repository;

    public InstructorStatResponse getStats(String userId) {
        InstructorStats entity = repository.findById(userId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Stats not found"));
        return toResponse(entity);
    }

    private InstructorStatResponse toResponse(InstructorStats entity) {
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
