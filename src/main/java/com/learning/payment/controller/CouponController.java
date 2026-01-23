package com.learning.payment.controller;

import com.learning.payment.dto.CouponDTO;
import com.learning.payment.service.CouponService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Coupon API", description = "API for managing payment coupons")
@RestController
@RequestMapping("/api/payments/coupons")
public class CouponController {
    private final CouponService service;

    public CouponController(CouponService service) { this.service = service; }

    @Operation(summary = "Create or update a coupon")
    @PostMapping
    public ResponseEntity<CouponDTO> createOrUpdate(@RequestBody CouponDTO dto) {
        return ResponseEntity.ok(service.createOrUpdate(dto));
    }

    @Operation(summary = "Get a coupon by code")
    @GetMapping("/{code}")
    public ResponseEntity<CouponDTO> getByCode(@PathVariable String code) {
        return ResponseEntity.ok(service.getByCode(code));
    }

    @Operation(summary = "List all coupons")
    @GetMapping
    public ResponseEntity<List<CouponDTO>> listAll() {
        return ResponseEntity.ok(service.listAll());
    }

    @Operation(summary = "Delete a coupon by code")
    @DeleteMapping("/{code}")
    public ResponseEntity<Void> delete(@PathVariable String code) {
        service.deleteByCode(code);
        return ResponseEntity.noContent().build();
    }
}
