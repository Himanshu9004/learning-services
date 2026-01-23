package com.learning.assignment.service;

import com.learning.assignment.dto.QuizResponseDto;
import com.learning.assignment.entity.QuizResponseEntity;
import com.learning.assignment.repository.QuizResponseRepository;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class QuizResponseService {

    @Autowired
    private QuizResponseRepository repository;

    public QuizResponseDto createResponse(QuizResponseDto responseDto) {
        QuizResponseEntity responseEntity = new QuizResponseEntity();
        BeanUtils.copyProperties(responseDto, responseEntity);
        QuizResponseEntity savedResponse = repository.save(responseEntity);
        QuizResponseDto response = new QuizResponseDto();
        BeanUtils.copyProperties(savedResponse, response);
        return response;
    }

    public QuizResponseDto updateResponse(Integer id, QuizResponseDto responseDto) {
        QuizResponseEntity existingResponse = repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Response not found"));
        BeanUtils.copyProperties(responseDto, existingResponse, "id");
        QuizResponseEntity updatedResponse = repository.save(existingResponse);
        QuizResponseDto response = new QuizResponseDto();
        BeanUtils.copyProperties(updatedResponse, response);
        return response;
    }

    public QuizResponseDto getResponse(Integer id) {
        QuizResponseEntity responseEntity = repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Response not found"));
        QuizResponseDto response = new QuizResponseDto();
        BeanUtils.copyProperties(responseEntity, response);
        return response;
    }

    public List<QuizResponseDto> getAllResponses() {
        return repository.findAll().stream().map(response -> {
            QuizResponseDto dto = new QuizResponseDto();
            BeanUtils.copyProperties(response, dto);
            return dto;
        }).collect(Collectors.toList());
    }

    public void deleteResponse(Integer id) {
        QuizResponseEntity responseEntity = repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Response not found"));
        repository.delete(responseEntity);
    }
}
