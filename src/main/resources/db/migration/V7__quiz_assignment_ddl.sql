CREATE TABLE IF NOT EXISTS quizzes (
    id INT AUTO_INCREMENT PRIMARY KEY,
    instructor_id INT NOT NULL, -- Who created this quiz?
    title VARCHAR(255) NOT NULL,
    description TEXT,
    -- Rules & Settings
    time_limit_minutes INT DEFAULT 0, -- 0 = No Limit
    passing_percentage INT DEFAULT 40, -- e.g., Need 40% to pass
    max_attempts INT DEFAULT 1,       -- 0 = Unlimited
    is_shuffle_questions BOOLEAN DEFAULT FALSE, -- Randomize order for every student
    -- Results Display
    show_answers_after_submit BOOLEAN DEFAULT TRUE, -- Immediate feedback?
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    CONSTRAINT fk_quiz_instr FOREIGN KEY (instructor_id) REFERENCES users(id)
);

CREATE TABLE IF NOT EXISTS questions (
    id INT AUTO_INCREMENT PRIMARY KEY,
    instructor_id INT NOT NULL,
    -- Categorization
    sub_category_id INT,
    difficulty_level ENUM('EASY', 'MEDIUM', 'HARD') DEFAULT 'MEDIUM',
    topic_tag VARCHAR(100),

    -- Content
    question_type ENUM('MCQ', 'MSQ', 'TRUE_FALSE', 'SHORT_TEXT') NOT NULL DEFAULT 'MCQ',
    question_text TEXT NOT NULL,
    question_image_url VARCHAR(255),

    -- THE JSON OPTIONS FIELD
    -- Stores the choices and the answer key together.
    -- Example Format below.
    -- [
    --   { "id": 1, "text": "True", "is_correct": false },
    --   { "id": 2, "text": "False", "is_correct": true }
    -- ]
    options JSON,
    -- Explanation & Marks
    explanation_text TEXT,
    default_marks INT DEFAULT 1,
    -- Approval Workflow
    status ENUM('DRAFT', 'APPROVED', 'REJECTED') DEFAULT 'DRAFT',
    approved_at TIMESTAMP NULL,
    approved_by INT NULL,
    approval_remark TEXT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_ques_instr FOREIGN KEY (instructor_id) REFERENCES users(id),
    CONSTRAINT fk_ques_approver FOREIGN KEY (approved_by) REFERENCES users(id)
);


CREATE TABLE IF NOT EXISTS quiz_questions (
    id INT AUTO_INCREMENT PRIMARY KEY,
    quiz_id INT NOT NULL,
    question_id INT NOT NULL,
    -- Overrides (Optional)
    -- You might want Question 5 to be worth 10 marks in the Final Exam,
    -- but only 2 marks in the Practice Quiz.
    marks INT DEFAULT 1,
    sort_order INT DEFAULT 0,
    CONSTRAINT fk_qq_quiz FOREIGN KEY (quiz_id) REFERENCES quizzes(id) ON DELETE CASCADE,
    CONSTRAINT fk_qq_question FOREIGN KEY (question_id) REFERENCES questions(id) ON DELETE CASCADE,
    -- Prevent adding the same question twice to one quiz
    UNIQUE KEY unique_quiz_question (quiz_id, question_id)
);

CREATE TABLE IF NOT EXISTS quiz_responses (
    id INT AUTO_INCREMENT PRIMARY KEY,
    attempt_id INT NOT NULL, -- Links to the table above
    question_id INT NOT NULL,

    -- What did they answer?
    -- For MCQs: Store the Option ID (e.g., "3")
    -- For MSQs: Store JSON array (e.g., "[1, 3]")
    -- For Text: Store the typed string
    selected_option_ids JSON,
    text_answer TEXT,

    -- Grading Logic
    is_correct BOOLEAN DEFAULT FALSE, -- Calculated by Backend on submit
    marks_awarded DECIMAL(5, 2) DEFAULT 0.00, -- 0 if wrong, full if right

    CONSTRAINT fk_resp_attempt FOREIGN KEY (attempt_id) REFERENCES quiz_attempts(id) ON DELETE CASCADE,
    CONSTRAINT fk_resp_question FOREIGN KEY (question_id) REFERENCES questions(id) ON DELETE CASCADE
);


CREATE TABLE IF NOT EXISTS learner_content_submissions (
    id INT AUTO_INCREMENT PRIMARY KEY,
    enrollment_id INT NOT NULL,
    learner_id INT NOT NULL,
    -- What did they submit?
    content_type ENUM('QUIZ', 'ASSIGNMENT', 'PROJECT') NOT NULL,
    reference_id INT NOT NULL, -- ID of the Quiz or Assignment
    -- Submission Data
    submission_url TEXT,       -- For Assignments (PDF link)
    quiz_score DECIMAL(5,2),   -- For Quizzes (Auto-calculated)
    percentage DECIMAL(5, 2) DEFAULT 0.00,

    started_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    submitted_at TIMESTAMP NULL,
    time_taken_seconds INT DEFAULT 0, -- Duration
    status ENUM('PENDING', 'GRADED', 'RESUBMIT') DEFAULT 'PENDING',
    CONSTRAINT fk_sub_enrollment FOREIGN KEY (enrollment_id) REFERENCES learner_enrollments(id) ON DELETE CASCADE
);


CREATE TABLE IF NOT EXISTS quiz_responses (
    id INT AUTO_INCREMENT PRIMARY KEY,
    submission_id INT NOT NULL, -- Links to the table above
    question_id INT NOT NULL,
    -- What did they answer?
    -- For MCQs: Store the Option ID (e.g., "3")
    -- For MSQs: Store JSON array (e.g., "[1, 3]")
    -- For Text: Store the typed string
    -- { "selected_option": [2, 4],
      -- "text_answer": null,
      -- },
    selected_option JSON,
    text_answer TEXT,
    instructor_feedback TEXT,
    -- Grading Logic
    is_correct BOOLEAN DEFAULT FALSE, -- Calculated by Backend on submit
    marks_awarded DECIMAL(5, 2) DEFAULT 0.00, -- 0 if wrong, full if right

    CONSTRAINT fk_resp_attempt FOREIGN KEY (submission_id) REFERENCES Learner_content_submissions(id) ON DELETE CASCADE,
    CONSTRAINT fk_resp_question FOREIGN KEY (question_id) REFERENCES questions(id) ON DELETE CASCADE
);