package com.learning.enrollment.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "session_recordings")
public class SessionRecordingEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "batch_id", nullable = false)
    private Integer batchId;

    @Column(name = "session_title", nullable = false, length = 255)
    private String sessionTitle;

    @Column(name = "recording_url", nullable = false, length = 255)
    private String recordingUrl;

    @Column(name = "uploaded_at", nullable = false)
    private LocalDateTime uploadedAt;

    @Column(name = "uploaded_by", nullable = false)
    private Integer uploadedBy;

    @Column(name = "description", columnDefinition = "TEXT")
    private String description;
}
