package com.learning.enrollment.service;

import com.learning.enrollment.dto.BatchDto;
import com.learning.enrollment.entity.BatchEntity;
import com.learning.enrollment.repository.BatchRepository;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class BatchService {

    @Autowired
    private BatchRepository repository;

    public BatchDto createBatch(BatchDto batchDto) {
        BatchEntity batch = new BatchEntity();
        BeanUtils.copyProperties(batchDto, batch);
        BatchEntity savedBatch = repository.save(batch);
        BatchDto responseDto = new BatchDto();
        BeanUtils.copyProperties(savedBatch, responseDto);
        return responseDto;
    }

    public BatchDto updateBatch(Long id, BatchDto batchDto) {
        BatchEntity existingBatch = repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Batch not found"));
        BeanUtils.copyProperties(batchDto, existingBatch, "id");
        BatchEntity updatedBatch = repository.save(existingBatch);
        BatchDto responseDto = new BatchDto();
        BeanUtils.copyProperties(updatedBatch, responseDto);
        return responseDto;
    }

    public BatchDto getBatch(Long id) {
        BatchEntity batch = repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Batch not found"));
        BatchDto responseDto = new BatchDto();
        BeanUtils.copyProperties(batch, responseDto);
        return responseDto;
    }

    public List<BatchDto> getAllBatches() {
        List<BatchEntity> batches = repository.findAll();
        return batches.stream().map(batch -> {
            BatchDto dto = new BatchDto();
            BeanUtils.copyProperties(batch, dto);
            return dto;
        }).toList();
    }

    public void deleteBatch(Long id) {
        BatchEntity batch = repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Batch not found"));
        repository.delete(batch);
    }
}
