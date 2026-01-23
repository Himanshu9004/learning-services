package com.learning.enrollment.service;

import com.learning.enrollment.dto.CertificateDto;
import com.learning.enrollment.entity.CertificateEntity;
import com.learning.enrollment.repository.CertificateRepository;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class CertificateService {

    @Autowired
    private CertificateRepository repository;

    public CertificateDto createCertificate(CertificateDto certificateDto) {
        CertificateEntity certificate = new CertificateEntity();
        BeanUtils.copyProperties(certificateDto, certificate);
        CertificateEntity savedCertificate = repository.save(certificate);
        CertificateDto responseDto = new CertificateDto();
        BeanUtils.copyProperties(savedCertificate, responseDto);
        return responseDto;
    }

    public CertificateDto updateCertificate(Long id, CertificateDto certificateDto) {
        CertificateEntity existingCertificate = repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Certificate not found"));
        BeanUtils.copyProperties(certificateDto, existingCertificate, "id");
        CertificateEntity updatedCertificate = repository.save(existingCertificate);
        CertificateDto responseDto = new CertificateDto();
        BeanUtils.copyProperties(updatedCertificate, responseDto);
        return responseDto;
    }

    public CertificateDto getCertificate(Long id) {
        CertificateEntity certificate = repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Certificate not found"));
        CertificateDto responseDto = new CertificateDto();
        BeanUtils.copyProperties(certificate, responseDto);
        return responseDto;
    }

    public List<CertificateDto> getAllCertificates() {
        List<CertificateEntity> certificates = repository.findAll();
        return certificates.stream().map(certificate -> {
            CertificateDto dto = new CertificateDto();
            BeanUtils.copyProperties(certificate, dto);
            return dto;
        }).toList();
    }

    public void deleteCertificate(Long id) {
        CertificateEntity certificate = repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Certificate not found"));
        repository.delete(certificate);
    }
}
