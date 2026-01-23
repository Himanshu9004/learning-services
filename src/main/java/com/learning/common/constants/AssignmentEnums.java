package com.learning.common.constants;

public class AssignmentEnums {

    public enum DifficultyLevel {
        EASY, MEDIUM, HARD
    }

    public enum QuestionType {
        MCQ, MSQ, TRUE_FALSE, SHORT_TEXT
    }

    public enum QuestionStatus {
        DRAFT, APPROVED, REJECTED
    }

    public enum ContentType {
        QUIZ, ASSIGNMENT, PROJECT
    }

    public enum SubmissionStatus {
        PENDING, GRADED, RESUBMIT
    }
}
