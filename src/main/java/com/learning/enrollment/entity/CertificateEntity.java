package com.learning.enrollment.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "certificates")
public class CertificateEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "batch_id", nullable = false)
    private Integer batchId;

    @Column(name = "learner_id", nullable = false)
    private Integer learnerId;

    @Column(name = "certificate_url", nullable = false, length = 255)
    private String certificateUrl;

    @Column(name = "issued_at", nullable = false)
    private LocalDateTime issuedAt;

    @Column(name = "issued_by", nullable = false)
    private Long issuedBy;

    @Column(name = "remarks", columnDefinition = "TEXT")
    private String remarks;
}
