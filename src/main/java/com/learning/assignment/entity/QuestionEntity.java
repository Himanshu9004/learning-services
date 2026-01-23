package com.learning.assignment.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import lombok.Data;
import lombok.NoArgsConstructor;

import com.learning.common.constants.AssignmentEnums.DifficultyLevel;
import com.learning.common.constants.AssignmentEnums.QuestionType;
import com.learning.common.constants.AssignmentEnums.QuestionStatus;

@Data
@NoArgsConstructor
@Entity
@Table(name = "questions")
public class QuestionEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "instructor_id", nullable = false)
    private String instructorId;

    @Column(name = "sub_category_id")
    private Integer subCategoryId;

    @Enumerated(EnumType.STRING)
    @Column(name = "difficulty_level", columnDefinition = "ENUM('EASY', 'MEDIUM', 'HARD') DEFAULT 'MEDIUM'")
    private DifficultyLevel difficultyLevel;

    @Column(name = "topic_tag")
    private String topicTag;

    @Enumerated(EnumType.STRING)
    @Column(name = "question_type", columnDefinition = "ENUM('MCQ', 'MSQ', 'TRUE_FALSE', 'SHORT_TEXT') DEFAULT 'MCQ'")
    private QuestionType questionType;

    @Column(name = "question_text", nullable = false)
    private String questionText;

    @Column(name = "question_image_url")
    private String questionImageUrl;

    @Lob
    private String options;

    @Column(name = "explanation_text")
    private String explanationText;

    @Column(name = "default_marks", columnDefinition = "INT DEFAULT 1")
    private Integer defaultMarks;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", columnDefinition = "ENUM('DRAFT', 'APPROVED', 'REJECTED') DEFAULT 'DRAFT'")
    private QuestionStatus status;

    @Column(name = "approved_at")
    private LocalDateTime approvedAt;

    @Column(name = "approved_by")
    private String approvedBy;

    @Column(name = "approval_remark")
    private String approvalRemark;

    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;
}
