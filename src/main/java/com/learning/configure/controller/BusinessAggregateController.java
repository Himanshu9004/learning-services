package com.learning.configure.controller;

import com.learning.configure.dto.BusinessFullResponse;
import com.learning.configure.service.BusinessAggregateService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/config/businesses")
public class BusinessAggregateController {

    private final BusinessAggregateService service;

    @GetMapping("/{id}/full")
    public ResponseEntity<BusinessFullResponse> getFullJoin(@PathVariable Integer id) {
        BusinessFullResponse res = service.getBusinessFullByJoin(id);
        if (res == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(res);
    }

    @GetMapping("/full")
    public ResponseEntity<List<BusinessFullResponse>> getAllFull() {
        return ResponseEntity.ok(service.getAllBusinessesFull());
    }
}
