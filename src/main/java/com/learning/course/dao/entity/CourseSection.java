package com.learning.course.dao.entity;

import com.learning.common.constants.CourseEnums.Status;
import jakarta.persistence.*;
import lombok.Data;

import java.sql.Timestamp;

@Data
@Entity
@Table(name = "course_sections")
public class CourseSection {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private Integer courseId;
    private String title;
    private String description;

    private String videoUrl;
    private String documentUrl;
    private String contentText;

    private Integer durationSeconds;

    @Enumerated(EnumType.STRING)
    private Status status;

    private Boolean isApproved;
    private Timestamp approvedAt;
    private String approvedBy;
    private String approvalRemark;
    private Integer sortOrder;
    private Boolean isActive;
}
