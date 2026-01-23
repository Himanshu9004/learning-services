package com.learning.assignment.service;

import com.learning.assignment.dto.QuizDto;
import com.learning.assignment.entity.QuizEntity;
import com.learning.assignment.repository.QuizRepository;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class QuizService {

    @Autowired
    private QuizRepository repository;

    public QuizDto createQuiz(QuizDto quizDto) {
        QuizEntity quizEntity = new QuizEntity();
        BeanUtils.copyProperties(quizDto, quizEntity);
        QuizEntity savedQuiz = repository.save(quizEntity);
        QuizDto responseDto = new QuizDto();
        BeanUtils.copyProperties(savedQuiz, responseDto);
        return responseDto;
    }

    public QuizDto updateQuiz(Integer id, QuizDto quizDto) {
        QuizEntity existingQuiz = repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Quiz not found"));
        BeanUtils.copyProperties(quizDto, existingQuiz, "id");
        QuizEntity updatedQuiz = repository.save(existingQuiz);
        QuizDto responseDto = new QuizDto();
        BeanUtils.copyProperties(updatedQuiz, responseDto);
        return responseDto;
    }

    public QuizDto getQuiz(Integer id) {
        QuizEntity quizEntity = repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Quiz not found"));
        QuizDto responseDto = new QuizDto();
        BeanUtils.copyProperties(quizEntity, responseDto);
        return responseDto;
    }

    public List<QuizDto> getAllQuizzes() {
        return repository.findAll().stream().map(quiz -> {
            QuizDto dto = new QuizDto();
            BeanUtils.copyProperties(quiz, dto);
            return dto;
        }).collect(Collectors.toList());
    }

    public void deleteQuiz(Integer id) {
        QuizEntity quizEntity = repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Quiz not found"));
        repository.delete(quizEntity);
    }
}
