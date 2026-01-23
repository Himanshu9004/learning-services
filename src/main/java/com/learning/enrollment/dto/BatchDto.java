package com.learning.enrollment.dto;

import lombok.Data;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
public class BatchDto {
    private Long id;
    private Long businessId;
    private Long subCategoryId;
    private Long courseId;
    private String title;
    private String batchCode;
    private String description;
    private String thumbnailUrl;
    private String introVideoUrl;
    private String syllabusPdfUrl;
    private String batchType;
    private String mode;
    private LocalDate startDate;
    private LocalDate endDate;
    private LocalDate enrollmentEndDate;
    private Integer maxSeats;
    private Integer seatsFilled;
    private String status;
    private Double price;
    private Double discountPrice;
    private String currency;
    private String meetingLink;
    private String recordingUrl;
    private String chatGroupId;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
