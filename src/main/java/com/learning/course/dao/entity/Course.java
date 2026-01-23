package com.learning.course.dao.entity;

import com.learning.common.constants.CourseEnums.DifficultyLevel;
import com.learning.common.constants.CourseEnums.Status;
import com.learning.common.converter.ListToJsonConverter;
import jakarta.persistence.*;
import lombok.Data;

import java.sql.Timestamp;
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
    private Integer instructorId;

    private String title;
    private String subtitle;
    private String description;
    private String language;

    @Enumerated(EnumType.STRING)
    private DifficultyLevel difficultyLevel;

    private String thumbnailUrl;
    private String trailerVideoUrl;

    private Double price;
    private Double discountPrice;
    private String currency;
    private Boolean isFree;

    @Convert(converter = ListToJsonConverter.class)
    private List<String> requirements;

    @Convert(converter = ListToJsonConverter.class)
    private List<String> learningOutcomes;

    @Enumerated(EnumType.STRING)
    private Status status;

    private Timestamp approvedAt;
    private Long approvedBy;
    private String approvalRemark;
    private Integer totalDurationMinutes;

    private Timestamp createdAt;
    private Timestamp updatedAt;
}
