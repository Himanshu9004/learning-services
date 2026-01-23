package com.learning.enrollment.dto;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class CertificateDto {
    private Long id;
    private Long batchId;
    private Long learnerId;
    private String certificateUrl;
    private LocalDateTime issuedAt;
    private Long issuedBy;
    private String remarks;
}
