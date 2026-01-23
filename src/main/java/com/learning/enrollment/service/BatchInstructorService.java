package com.learning.enrollment.service;

import com.learning.enrollment.dto.BatchInstructorDto;
import com.learning.enrollment.entity.BatchInstructorEntity;
import com.learning.enrollment.repository.BatchInstructorRepository;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class BatchInstructorService {

    @Autowired
    private BatchInstructorRepository repository;

    public BatchInstructorDto createBatchInstructor(BatchInstructorDto batchInstructorDto) {
        BatchInstructorEntity batchInstructor = new BatchInstructorEntity();
        BeanUtils.copyProperties(batchInstructorDto, batchInstructor);
        BatchInstructorEntity savedBatchInstructor = repository.save(batchInstructor);
        BatchInstructorDto responseDto = new BatchInstructorDto();
        BeanUtils.copyProperties(savedBatchInstructor, responseDto);
        return responseDto;
    }

    public BatchInstructorDto updateBatchInstructor(Long id, BatchInstructorDto batchInstructorDto) {
        BatchInstructorEntity existingBatchInstructor = repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Batch Instructor not found"));
        BeanUtils.copyProperties(batchInstructorDto, existingBatchInstructor, "id");
        BatchInstructorEntity updatedBatchInstructor = repository.save(existingBatchInstructor);
        BatchInstructorDto responseDto = new BatchInstructorDto();
        BeanUtils.copyProperties(updatedBatchInstructor, responseDto);
        return responseDto;
    }

    public BatchInstructorDto getBatchInstructor(Long id) {
        BatchInstructorEntity batchInstructor = repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Batch Instructor not found"));
        BatchInstructorDto responseDto = new BatchInstructorDto();
        BeanUtils.copyProperties(batchInstructor, responseDto);
        return responseDto;
    }

    public List<BatchInstructorDto> getAllBatchInstructors() {
        List<BatchInstructorEntity> batchInstructors = repository.findAll();
        return batchInstructors.stream().map(batchInstructor -> {
            BatchInstructorDto dto = new BatchInstructorDto();
            BeanUtils.copyProperties(batchInstructor, dto);
            return dto;
        }).toList();
    }

    public void deleteBatchInstructor(Long id) {
        BatchInstructorEntity batchInstructor = repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Batch Instructor not found"));
        repository.delete(batchInstructor);
    }
}
