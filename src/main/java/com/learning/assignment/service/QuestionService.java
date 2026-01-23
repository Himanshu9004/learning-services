package com.learning.assignment.service;

import com.learning.assignment.dto.QuestionDto;
import com.learning.assignment.entity.QuestionEntity;
import com.learning.assignment.repository.QuestionRepository;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class QuestionService {

    @Autowired
    private QuestionRepository repository;

    public QuestionDto createQuestion(QuestionDto questionDto) {
        QuestionEntity questionEntity = new QuestionEntity();
        BeanUtils.copyProperties(questionDto, questionEntity);
        QuestionEntity savedQuestion = repository.save(questionEntity);
        QuestionDto responseDto = new QuestionDto();
        BeanUtils.copyProperties(savedQuestion, responseDto);
        return responseDto;
    }

    public QuestionDto updateQuestion(Integer id, QuestionDto questionDto) {
        QuestionEntity existingQuestion = repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Question not found"));
        BeanUtils.copyProperties(questionDto, existingQuestion, "id");
        QuestionEntity updatedQuestion = repository.save(existingQuestion);
        QuestionDto responseDto = new QuestionDto();
        BeanUtils.copyProperties(updatedQuestion, responseDto);
        return responseDto;
    }

    public QuestionDto getQuestion(Integer id) {
        QuestionEntity questionEntity = repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Question not found"));
        QuestionDto responseDto = new QuestionDto();
        BeanUtils.copyProperties(questionEntity, responseDto);
        return responseDto;
    }

    public List<QuestionDto> getAllQuestions() {
        return repository.findAll().stream().map(question -> {
            QuestionDto dto = new QuestionDto();
            BeanUtils.copyProperties(question, dto);
            return dto;
        }).collect(Collectors.toList());
    }

    public void deleteQuestion(Integer id) {
        QuestionEntity questionEntity = repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Question not found"));
        repository.delete(questionEntity);
    }
}
