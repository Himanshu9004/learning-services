-- learner submit feedback according to enrollment to content, instructor, platform etc
CREATE TABLE IF NOT EXISTS learner_feedback (
    id INT AUTO_INCREMENT PRIMARY KEY,
    enrollment_id INT NOT NULL, -- Proof that they took the course
    learner_id INT NOT NULL,    -- Who wrote the review
    -- What are they reviewing? (Derived from Enrollment Type)
    review_target ENUM('COURSE', 'BATCH', 'ONE_TO_ONE') NOT NULL,
    -- The Scores (1 to 5 Stars)
    rating_content INT CHECK (rating_content BETWEEN 1 AND 5),   -- Quality of slides/videos
    rating_instructor INT CHECK (rating_instructor BETWEEN 1 AND 5), -- Quality of teaching
    rating_platform INT CHECK (rating_platform BETWEEN 1 AND 5),   -- App experience (optional)

    -- The Text
    title VARCHAR(100), -- e.g., "Great content, but audio is low"
    review_text JSON,

    -- Moderation
    is_public BOOLEAN DEFAULT TRUE, -- Admin can hide abusive reviews
    is_featured BOOLEAN DEFAULT FALSE, -- Pin to top of sales page

    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    -- Constraints
    CONSTRAINT fk_review_enrollment FOREIGN KEY (enrollment_id) REFERENCES learner_enrollments(id) ON DELETE CASCADE,
    CONSTRAINT fk_review_learner FOREIGN KEY (learner_id) REFERENCES learners(id) ON DELETE CASCADE,
    -- Ensure a student can review a course only ONCE
    UNIQUE KEY unique_review (enrollment_id)
);

CREATE TABLE IF NOT EXISTS instructor_feedback (
    id INT AUTO_INCREMENT PRIMARY KEY,
    submission_id INT NOT NULL, -- Links to the table above
    instructor_id INT NOT NULL, -- Who gave the feedback?
    -- The Feedback
    score_awarded DECIMAL(5,2), -- e.g., 85.5
    max_score DECIMAL(5,2),     -- e.g., 100.0
    remarks TEXT,               -- e.g., "Your logic on Q3 was perfect."
    private_notes TEXT,         -- Notes for other admins (Student can't see this)
    -- Feedback Attributes
    sentiment ENUM('POSITIVE', 'NEUTRAL', 'NEGATIVE', 'CRITICAL') DEFAULT 'NEUTRAL',
    voice_note_url VARCHAR(255), -- Allow audio feedback (great for language learning)
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_feedback_sub FOREIGN KEY (submission_id) REFERENCES learner_content_submissions(id) ON DELETE CASCADE,
    CONSTRAINT fk_feedback_instr FOREIGN KEY (instructor_id) REFERENCES users(id) ON DELETE CASCADE
);