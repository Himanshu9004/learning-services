package com.learning.configure.controller;

import com.learning.configure.dto.BusinessRequest;
import com.learning.configure.dto.BusinessResponse;
import com.learning.configure.service.BusinessService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/config/businesses")
public class BusinessController {

    private final BusinessService service;

    @PostMapping
    public ResponseEntity<BusinessResponse> create(@RequestBody BusinessRequest req) {
        return ResponseEntity.ok(service.create(req));
    }

    @GetMapping("/{id}")
    public ResponseEntity<BusinessResponse> get(@PathVariable Integer id) {
        return ResponseEntity.ok(service.get(id));
    }

    @GetMapping
    public ResponseEntity<List<BusinessResponse>> listAll() {
        return ResponseEntity.ok(service.listAll());
    }

    @PutMapping("/{id}")
    public ResponseEntity<BusinessResponse> update(@PathVariable Integer id, @RequestBody BusinessRequest req) {
        return ResponseEntity.ok(service.update(id, req));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}

