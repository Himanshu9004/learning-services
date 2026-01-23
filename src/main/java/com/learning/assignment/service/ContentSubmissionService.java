package com.learning.assignment.service;

import com.learning.assignment.dto.ContentSubmissionDto;
import com.learning.assignment.entity.ContentSubmissionEntity;
import com.learning.assignment.repository.ContentSubmissionRepository;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ContentSubmissionService {

    @Autowired
    private ContentSubmissionRepository repository;

    public ContentSubmissionDto createSubmission(ContentSubmissionDto submissionDto) {
        ContentSubmissionEntity submissionEntity = new ContentSubmissionEntity();
        BeanUtils.copyProperties(submissionDto, submissionEntity);
        ContentSubmissionEntity savedSubmission = repository.save(submissionEntity);
        ContentSubmissionDto responseDto = new ContentSubmissionDto();
        BeanUtils.copyProperties(savedSubmission, responseDto);
        return responseDto;
    }

    public ContentSubmissionDto updateSubmission(Integer id, ContentSubmissionDto submissionDto) {
        ContentSubmissionEntity existingSubmission = repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Submission not found"));
        BeanUtils.copyProperties(submissionDto, existingSubmission, "id");
        ContentSubmissionEntity updatedSubmission = repository.save(existingSubmission);
        ContentSubmissionDto responseDto = new ContentSubmissionDto();
        BeanUtils.copyProperties(updatedSubmission, responseDto);
        return responseDto;
    }

    public ContentSubmissionDto getSubmission(Integer id) {
        ContentSubmissionEntity submissionEntity = repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Submission not found"));
        ContentSubmissionDto responseDto = new ContentSubmissionDto();
        BeanUtils.copyProperties(submissionEntity, responseDto);
        return responseDto;
    }

    public List<ContentSubmissionDto> getAllSubmissions() {
        return repository.findAll().stream().map(submission -> {
            ContentSubmissionDto dto = new ContentSubmissionDto();
            BeanUtils.copyProperties(submission, dto);
            return dto;
        }).collect(Collectors.toList());
    }

    public void deleteSubmission(Integer id) {
        ContentSubmissionEntity submissionEntity = repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Submission not found"));
        repository.delete(submissionEntity);
    }
}
