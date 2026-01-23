package com.learning.payment.controller;

import com.learning.payment.dto.OrderDto;
import com.learning.payment.service.OrderService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Order API", description = "API for managing payment orders")
@RestController
@RequestMapping("/api/payments/orders")
public class OrderController {
    private final OrderService service;

    public OrderController(OrderService service) { this.service = service; }

    @Operation(summary = "Create or update an order")
    @PostMapping
    public ResponseEntity<OrderDto> createOrUpdate(@RequestBody OrderDto dto) {
        return ResponseEntity.ok(service.createOrUpdate(dto));
    }

    @Operation(summary = "Get an order by ID")
    @GetMapping("/{id}")
    public ResponseEntity<OrderDto> getById(@PathVariable Integer id) {
        return ResponseEntity.ok(service.getById(id));
    }

    @Operation(summary = "List all orders")
    @GetMapping
    public ResponseEntity<List<OrderDto>> listAll() {
        return ResponseEntity.ok(service.listAll());
    }

    @Operation(summary = "Delete an order by ID")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        service.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
