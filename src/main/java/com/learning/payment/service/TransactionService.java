package com.learning.payment.service;

import com.learning.payment.entity.TransactionEntity;
import com.learning.payment.dto.TransactionDTO;
import com.learning.payment.repository.TransactionRepository;
import org.springframework.beans.BeanUtils;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class TransactionService {
    private final TransactionRepository repository;

    public TransactionService(TransactionRepository repository) {
        this.repository = repository;
    }

    public TransactionDTO create(TransactionDTO dto) {
        TransactionEntity e = new TransactionEntity();
        BeanUtils.copyProperties(dto, e);
        e.setTransactionDate(LocalDateTime.now());
        repository.save(e);
        TransactionDTO out = new TransactionDTO();
        BeanUtils.copyProperties(e, out);
        return out;
    }

    public TransactionDTO get(Long id) {
        TransactionEntity e = repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "transaction not found"));
        TransactionDTO d = new TransactionDTO();
        BeanUtils.copyProperties(e, d);
        return d;
    }

    public List<TransactionDTO> listAll() {
        return repository.findAll().stream().map(e -> {
            TransactionDTO d = new TransactionDTO();
            BeanUtils.copyProperties(e, d);
            return d;
        }).collect(Collectors.toList());
    }

    public void delete(Long id) {
        if (!repository.existsById(id)) throw new ResponseStatusException(HttpStatus.NOT_FOUND, "transaction not found");
        repository.deleteById(id);
    }
}

