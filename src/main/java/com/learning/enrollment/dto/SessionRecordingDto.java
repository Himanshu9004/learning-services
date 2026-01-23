package com.learning.enrollment.dto;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class SessionRecordingDto {
    private Integer id; // Changed from Long to Integer
    private Integer batchId; // Changed from Long to Integer
    private String sessionTitle;
    private String recordingUrl;
    private LocalDateTime uploadedAt;
    private Integer uploadedBy; // Changed from Long to Integer
    private String description;
}
