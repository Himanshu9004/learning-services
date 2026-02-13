package com.learning.configure.controller;

import com.learning.configure.dto.BannerRequest;
import com.learning.configure.dto.BannerConfigResponse;
import com.learning.configure.service.BannerConfigService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/config/banners")
@Tag(name = "Banner Configuration API", description = "API for managing banner configurations")
@RequiredArgsConstructor
public class BannerConfigController {

    private final BannerConfigService service;

    @GetMapping
    @Operation(summary = "Get all banners")
    public ResponseEntity<List<BannerConfigResponse>> getAllBanners() {
        return ResponseEntity.ok(service.getAllBanners());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get banner by ID")
    public ResponseEntity<BannerConfigResponse> getBannerById(@PathVariable Integer id) {
        return ResponseEntity.ok(service.getBannerById(id));
    }

    @PostMapping
    @Operation(summary = "Create a new banner")
    public ResponseEntity<BannerConfigResponse> createBanner(@RequestBody BannerRequest request) {
        return ResponseEntity.ok(service.createBanner(request));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update an existing banner")
    public ResponseEntity<BannerConfigResponse> updateBanner(@PathVariable Integer id, @RequestBody BannerRequest request) {
        return ResponseEntity.ok(service.updateBanner(id, request));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete a banner")
    public ResponseEntity<Void> deleteBanner(@PathVariable Integer id) {
        service.deleteBanner(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/active")
    @Operation(summary = "Get all active banners")
    public ResponseEntity<List<BannerConfigResponse>> getActiveBanners() {
        return ResponseEntity.ok(service.getActiveBanners());
    }
}
