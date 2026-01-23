package com.learning.course.dao.entity;

import com.learning.common.converter.VideoDataJsonConverter;
import com.learning.common.domain.VideoData;
import com.learning.common.constants.CourseEnums.LessonType;
import com.learning.common.constants.CourseEnums.Status;
import jakarta.persistence.*;
import lombok.Data;

import java.sql.Timestamp;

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
    private LessonType lessonType;

    @Convert(converter = VideoDataJsonConverter.class)
    private VideoData videoData;

    private String documentUrl;

    private String contentText;

    private Integer durationSeconds;

    @Enumerated(EnumType.STRING)
    private Status status;

    private Timestamp approvedAt;
    private String approvedBy;
    private String approvalRemark;
    private Boolean isPreview;
    private Integer sortOrder;
    private Boolean isActive;

    private Timestamp createdAt;
}
