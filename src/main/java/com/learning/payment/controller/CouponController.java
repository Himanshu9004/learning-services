package com.learning.payment.controller;

import com.learning.payment.dto.CouponDTO;
import com.learning.payment.service.CouponService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/payments/coupons")
public class CouponController {
    private final CouponService service;

    public CouponController(CouponService service) { this.service = service; }

    @PostMapping
    public ResponseEntity<CouponDTO> createOrUpdate(@RequestBody CouponDTO dto) {
        return ResponseEntity.ok(service.createOrUpdate(dto));
    }

    @GetMapping("/{code}")
    public ResponseEntity<CouponDTO> getByCode(@PathVariable String code) {
        return ResponseEntity.ok(service.getByCode(code));
    }

    @GetMapping
    public ResponseEntity<List<CouponDTO>> listAll() {
        return ResponseEntity.ok(service.listAll());
    }

    @DeleteMapping("/{code}")
    public ResponseEntity<Void> delete(@PathVariable String code) {
        service.deleteByCode(code);
        return ResponseEntity.noContent().build();
    }
}

