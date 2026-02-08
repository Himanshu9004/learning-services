package com.learning.course.dao.entity;

import com.learning.common.domain.VideoData;
import com.learning.common.constants.CourseEnums.ContentType;
import com.learning.common.constants.CourseEnums.Status;
import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.annotations.UpdateTimestamp;
import org.hibernate.type.SqlTypes;

import java.sql.Timestamp;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "course_lessons")
public class CourseLesson {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private Integer sectionId;
    private Integer courseId;
    private String title;

    @Enumerated(EnumType.STRING)
    private ContentType contentType;

    @Column(name = "full_video", columnDefinition = "JSON")
    @JdbcTypeCode(SqlTypes.JSON)
    private VideoData fullVideo;

    private String documentUrl;

    private String contentText;

    private Integer durationSeconds;

    private Integer quizId;

    @Enumerated(EnumType.STRING)
    private Status status;

    private Timestamp approvedAt;
    private String approvedBy;
    private String approvalRemark;
    private Boolean isPreview;
    private Integer sortOrder;
    private Boolean isActive;
    @CreationTimestamp
    private LocalDateTime createdAt;
    @UpdateTimestamp
    private LocalDateTime updatedAt;
}
