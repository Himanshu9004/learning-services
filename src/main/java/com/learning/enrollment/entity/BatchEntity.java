package com.learning.enrollment.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Data
@Entity
@Table(name = "batches")
public class BatchEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "business_id", nullable = false)
    private Integer businessId;

    @Column(name = "sub_category_id", nullable = false)
    private Integer subCategoryId;

    @Column(name = "course_id")
    private Integer courseId;

    @Column(name = "title", nullable = false, length = 255)
    private String title;

    @Column(name = "batch_code", unique = true, length = 50)
    private String batchCode;

    @Column(name = "description", columnDefinition = "TEXT")
    private String description;

    @Column(name = "thumbnail_url", length = 255)
    private String thumbnailUrl;

    @Column(name = "intro_video_url", columnDefinition = "JSON")
    private String introVideoUrl;

    @Column(name = "syllabus_pdf_url", length = 255)
    private String syllabusPdfUrl;

    @Enumerated(EnumType.STRING)
    @Column(name = "batch_type", columnDefinition = "ENUM('REGULAR', 'CRASH_COURSE', 'WORKSHOP', 'BOOTCAMP') DEFAULT 'REGULAR'")
    private BatchType batchType;

    @Enumerated(EnumType.STRING)
    @Column(name = "mode", columnDefinition = "ENUM('ONLINE', 'OFFLINE', 'HYBRID') DEFAULT 'ONLINE'")
    private Mode mode;

    @Column(name = "start_date", nullable = false)
    private LocalDate startDate;

    @Column(name = "end_date", nullable = false)
    private LocalDate endDate;

    @Column(name = "enrollment_end_date")
    private LocalDate enrollmentEndDate;

    @Column(name = "max_seats", columnDefinition = "INT DEFAULT 50")
    private Integer maxSeats;

    @Column(name = "seats_filled", columnDefinition = "INT DEFAULT 0")
    private Integer seatsFilled;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", columnDefinition = "ENUM('UPCOMING', 'OPEN', 'FULL', 'ONGOING', 'COMPLETED', 'CANCELLED') DEFAULT 'UPCOMING'")
    private Status status;

    @Column(name = "price", nullable = false)
    private Double price;

    @Column(name = "discount_price")
    private Double discountPrice;

    @Column(name = "currency", length = 10, columnDefinition = "VARCHAR(10) DEFAULT 'INR'")
    private String currency;

    @Column(name = "meeting_link", length = 255)
    private String meetingLink;

    @Column(name = "recording_url", length = 255)
    private String recordingUrl;

    @Column(name = "chat_group_id", length = 100)
    private String chatGroupId;

    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    public enum BatchType {
        REGULAR, CRASH_COURSE, WORKSHOP, BOOTCAMP
    }

    public enum Mode {
        ONLINE, OFFLINE, HYBRID
    }

    public enum Status {
        UPCOMING, OPEN, FULL, ONGOING, COMPLETED, CANCELLED
    }
}
