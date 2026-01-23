package com.learning.enrollment.dto;

import lombok.Data;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
public class BatchAttendanceDto {
    private Long id;
    private Long batchId;
    private Long learnerId;
    private LocalDate classDate;
    private String status;
    private LocalDateTime joinTime;
    private LocalDateTime leaveTime;
    private Integer durationMinutes;
    private Long markedBy;
    private String remarks;
    private LocalDateTime createdAt;
}
