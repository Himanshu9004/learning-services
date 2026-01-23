package com.learning.enrollment.controller;

import com.learning.enrollment.dto.CertificateDto;
import com.learning.enrollment.service.CertificateService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Certificate API", description = "API for managing certificates")
@RestController
@RequestMapping("/api/certificates")
public class CertificateController {

    @Autowired
    private CertificateService service;

    @Operation(summary = "Create a new certificate")
    @PostMapping
    public ResponseEntity<CertificateDto> createCertificate(@RequestBody CertificateDto certificateDto) {
        CertificateDto responseDto = service.createCertificate(certificateDto);
        return ResponseEntity.ok(responseDto);
    }

    @Operation(summary = "Update an existing certificate")
    @PutMapping("/{id}")
    public ResponseEntity<CertificateDto> updateCertificate(@PathVariable Long id, @RequestBody CertificateDto certificateDto) {
        CertificateDto responseDto = service.updateCertificate(id, certificateDto);
        return ResponseEntity.ok(responseDto);
    }

    @Operation(summary = "Get a certificate by ID")
    @GetMapping("/{id}")
    public ResponseEntity<CertificateDto> getCertificate(@PathVariable Long id) {
        CertificateDto responseDto = service.getCertificate(id);
        return ResponseEntity.ok(responseDto);
    }

    @Operation(summary = "Get all certificates")
    @GetMapping
    public ResponseEntity<List<CertificateDto>> getAllCertificates() {
        List<CertificateDto> responseDtos = service.getAllCertificates();
        return ResponseEntity.ok(responseDtos);
    }

    @Operation(summary = "Delete a certificate by ID")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCertificate(@PathVariable Long id) {
        service.deleteCertificate(id);
        return ResponseEntity.noContent().build();
    }
}
