package com.learning.course.dao.entity;

import com.learning.common.constants.CourseEnums.DifficultyLevel;
import com.learning.common.constants.CourseEnums.Status;
import com.learning.common.domain.VideoData;
import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.annotations.UpdateTimestamp;
import org.hibernate.type.SqlTypes;

import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.List;

@Data
@Entity
@Table(name = "courses")
public class Course {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private Integer businessId;
    private Integer categoryId;
    private Integer subCategoryId;
    private String instructorId;
    private String title;
    private String subtitle;
    private String description;
    private String lang;
    @Enumerated(EnumType.STRING)
    private DifficultyLevel difficultyLevel;
    @Column(name = "trailer_video", columnDefinition = "JSON")
    @JdbcTypeCode(SqlTypes.JSON)
    private VideoData trailerVideo;
    @Column(name = "full_video", columnDefinition = "JSON")
    @JdbcTypeCode(SqlTypes.JSON)
    private VideoData fullVideo;
    private String documentUrl;
    private Double price;
    private Double discountPrice;
    private String currency;
    private Boolean isFree;

    private Integer quizId;

    @Column(name = "requirements", columnDefinition = "JSON")
    @JdbcTypeCode(SqlTypes.JSON)
    private List<String> requirements;

    @Column(name = "learning_outcomes", columnDefinition = "JSON")
    @JdbcTypeCode(SqlTypes.JSON)
    private List<String> learningOutcomes;

    @Enumerated(EnumType.STRING)
    private Status status;

    private Timestamp approvedAt;
    private Long approvedBy;
    private String approvalRemark;
    private Integer totalDurationMinutes;
    @CreationTimestamp
    private LocalDateTime createdAt;
    @UpdateTimestamp
    private LocalDateTime updatedAt;
}
