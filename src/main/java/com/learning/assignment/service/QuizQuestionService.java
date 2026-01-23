package com.learning.assignment.service;

import com.learning.assignment.dto.QuizQuestionDto;
import com.learning.assignment.entity.QuizQuestionEntity;
import com.learning.assignment.repository.QuizQuestionRepository;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class QuizQuestionService {

    @Autowired
    private QuizQuestionRepository repository;

    public QuizQuestionDto createQuizQuestion(QuizQuestionDto quizQuestionDto) {
        QuizQuestionEntity quizQuestionEntity = new QuizQuestionEntity();
        BeanUtils.copyProperties(quizQuestionDto, quizQuestionEntity);
        QuizQuestionEntity savedQuizQuestion = repository.save(quizQuestionEntity);
        QuizQuestionDto responseDto = new QuizQuestionDto();
        BeanUtils.copyProperties(savedQuizQuestion, responseDto);
        return responseDto;
    }

    public QuizQuestionDto updateQuizQuestion(Integer id, QuizQuestionDto quizQuestionDto) {
        QuizQuestionEntity existingQuizQuestion = repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Quiz Question not found"));
        BeanUtils.copyProperties(quizQuestionDto, existingQuizQuestion, "id");
        QuizQuestionEntity updatedQuizQuestion = repository.save(existingQuizQuestion);
        QuizQuestionDto responseDto = new QuizQuestionDto();
        BeanUtils.copyProperties(updatedQuizQuestion, responseDto);
        return responseDto;
    }

    public QuizQuestionDto getQuizQuestion(Integer id) {
        QuizQuestionEntity quizQuestionEntity = repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Quiz Question not found"));
        QuizQuestionDto responseDto = new QuizQuestionDto();
        BeanUtils.copyProperties(quizQuestionEntity, responseDto);
        return responseDto;
    }

    public List<QuizQuestionDto> getAllQuizQuestions() {
        return repository.findAll().stream().map(quizQuestion -> {
            QuizQuestionDto dto = new QuizQuestionDto();
            BeanUtils.copyProperties(quizQuestion, dto);
            return dto;
        }).collect(Collectors.toList());
    }

    public void deleteQuizQuestion(Integer id) {
        QuizQuestionEntity quizQuestionEntity = repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Quiz Question not found"));
        repository.delete(quizQuestionEntity);
    }
}
