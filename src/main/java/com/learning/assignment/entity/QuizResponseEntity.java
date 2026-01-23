package com.learning.assignment.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@Entity
@Table(name = "quiz_responses")
public class QuizResponseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "submission_id", nullable = false)
    private Integer submissionId;

    @Column(name = "question_id", nullable = false)
    private Integer questionId;

    @Lob
    @Column(name = "selected_option")
    private String selectedOption;

    @Column(name = "text_answer")
    private String textAnswer;

    @Lob
    @Column(name = "instructor_feedback")
    private String instructorFeedback;

    @Column(name = "is_correct", columnDefinition = "BOOLEAN DEFAULT FALSE")
    private Boolean isCorrect;

    @Column(name = "marks_awarded", precision = 5)
    private Double marksAwarded;

}
