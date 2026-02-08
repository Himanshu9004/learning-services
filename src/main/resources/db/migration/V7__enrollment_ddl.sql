CREATE TABLE IF NOT EXISTS batches (
    id INT AUTO_INCREMENT PRIMARY KEY,
    business_id INT NOT NULL,
    sub_category_id INT NOT NULL,  -- e.g., "Physics Class 10"
    -- NEW: Link to the Master Course (Hybrid Model)
    -- If filled, students in this batch get access to this course's content
    course_id INT NULL,
    -- Identity
    title VARCHAR(255) NOT NULL,
    batch_code VARCHAR(50) UNIQUE,
    description TEXT,
    thumbnail_url VARCHAR(255),
    -- NEW: Marketing Assets
    intro_video_url JSON,  -- e.g., YouTube/Vimeo link for "Meet your teacher"
    syllabus_pdf_url VARCHAR(255), -- e.g., "Download Study Plan"
    -- Classification
    batch_type ENUM('REGULAR', 'CRASH_COURSE', 'WORKSHOP', 'BOOTCAMP') DEFAULT 'REGULAR',
    mode ENUM('ONLINE', 'OFFLINE', 'HYBRID') DEFAULT 'ONLINE',
    -- Timeline
    start_date DATE NOT NULL,
    end_date DATE NOT NULL,
    enrollment_end_date DATE,
    -- Capacity & Status
    max_seats INT DEFAULT 50,
    seats_filled INT DEFAULT 0,
    status ENUM('UPCOMING', 'OPEN', 'FULL', 'ONGOING', 'COMPLETED', 'CANCELLED') DEFAULT 'UPCOMING',
    -- Pricing
    price DECIMAL(10, 2) NOT NULL,
    discount_price DECIMAL(10, 2),
    currency VARCHAR(10) DEFAULT 'INR',
    -- Logistics
    meeting_link VARCHAR(255),
    recording_url VARCHAR(255),
    chat_group_id VARCHAR(100),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    -- Constraints
    CONSTRAINT fk_batch_business FOREIGN KEY (business_id) REFERENCES businesses(id) ON DELETE CASCADE,
    CONSTRAINT fk_batch_subject FOREIGN KEY (sub_category_id) REFERENCES sub_categories(id) ON DELETE CASCADE,
    -- The new Course Link Constraint
    CONSTRAINT fk_batch_course FOREIGN KEY (course_id) REFERENCES courses(id) ON DELETE SET NULL
);

-- Index for fast lookup: "Show me all batches that use the Python 101 Course"
CREATE INDEX idx_batch_course ON batches(course_id);


CREATE TABLE IF NOT EXISTS batch_instructors (
    id INT AUTO_INCREMENT PRIMARY KEY,
    batch_id INT NOT NULL,
    instructor_id VARCHAR(100) NOT NULL, -- The Instructor
    role ENUM('PRIMARY', 'ASSISTANT', 'GUEST') DEFAULT 'PRIMARY',
    is_visible BOOLEAN DEFAULT TRUE, -- Show on the sales page?
    CONSTRAINT uk_batch_instructor UNIQUE (batch_id, instructor_id),
    CONSTRAINT fk_bi_batch FOREIGN KEY (batch_id) REFERENCES batches(id) ON DELETE CASCADE,
    CONSTRAINT fk_bi_user FOREIGN KEY (instructor_id) REFERENCES user_login(user_id) ON DELETE CASCADE
);

CREATE TABLE IF NOT EXISTS learner_enrollments (
    id INT AUTO_INCREMENT PRIMARY KEY,
    learner_id INT NOT NULL,
    enrollment_type ENUM('COURSE', 'BATCH', 'ONE_TO_ONE','WEBINAR') NOT NULL,
    -- Nullable columns for safe Foreign Keys
    course_id INT NULL,
    batch_id INT NULL,
    instructor_id VARCHAR(100) NULL,
    learning_mode ENUM('ONLINE', 'OFFLINE', 'HYBRID') NOT NULL DEFAULT 'ONLINE',
    -- Progress & Status
    enrolled_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    completion_percentage DECIMAL(5,2) DEFAULT 0.00,
    start_date TIMESTAMP NULL,
    expiry_date TIMESTAMP NULL,
    status ENUM('ACTIVE', 'EXPIRED', 'COMPLETED', 'CANCELLED') DEFAULT 'ACTIVE',
    -- 1:1 Specific
    total_hours_allocated INT DEFAULT 0,
    hours_consumed DECIMAL(5, 2) DEFAULT 0.00,
    last_accessed_at TIMESTAMP NULL,
    -- Foreign Keys
    CONSTRAINT fk_enr_learner FOREIGN KEY (learner_id) REFERENCES learner_profiles(id) ON DELETE CASCADE,
    CONSTRAINT fk_enr_course FOREIGN KEY (course_id) REFERENCES courses(id) ON DELETE CASCADE,
    CONSTRAINT fk_enr_batch FOREIGN KEY (batch_id) REFERENCES batches(id) ON DELETE CASCADE,
    CONSTRAINT fk_enr_instr FOREIGN KEY (instructor_id) REFERENCES user_login(user_id) ON DELETE CASCADE
);


CREATE TABLE IF NOT EXISTS batch_attendance (
    id INT AUTO_INCREMENT PRIMARY KEY, -- BIGINT because this grows huge
    batch_id INT NOT NULL,
    learner_id INT NOT NULL,
    -- When did this happen?
    class_date DATE NOT NULL,
    -- What happened?
    status ENUM('PRESENT', 'ABSENT', 'LATE', 'EXCUSED') NOT NULL DEFAULT 'ABSENT',
    -- Digital Tracking (For Zoom/Online classes)
    join_time DATETIME,          -- e.g., 10:05 AM
    leave_time DATETIME,         -- e.g., 10:55 AM
    duration_minutes INT DEFAULT 0, -- Calculated (Leave - Join)
    -- Metadata
    marked_by INT, -- Instructor ID (who took attendance?)
    remarks VARCHAR(255), -- e.g. "Left early due to internet issue"
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    -- Constraints
    CONSTRAINT fk_att_batch FOREIGN KEY (batch_id) REFERENCES batches(id) ON DELETE CASCADE,
    CONSTRAINT fk_att_learner FOREIGN KEY (learner_id) REFERENCES learner_profiles(id) ON DELETE CASCADE,
    -- Validations: A student cannot be marked Present twice for the same Batch on the same Day
    UNIQUE KEY unique_daily_attendance (batch_id, learner_id, class_date)
);

-- Index for Reports: "Show me Rohan's attendance for last month"
CREATE INDEX idx_att_learner_date ON batch_attendance(learner_id, class_date);


CREATE TABLE IF NOT EXISTS session_recordings (
    id INT AUTO_INCREMENT PRIMARY KEY,
    -- 1. CLASSIFICATION: What kind of recording is this?
    recording_type ENUM('BATCH', 'ONE_TO_ONE','COURSE','WEBINAR') NOT NULL,
    -- 2. POLYMORPHIC LINKS (Nullable)
    batch_id INT NULL,       -- If Batch: Link to the specific batch
    enrollment_id INT NULL,  -- If 1:1: Link to the specific Student-Tutor contract
    course_id INT NULL,  -- If 1:1: Link to the specific Student-Tutor contract
    -- 3. METADATA
    instructor_id VARCHAR(100) NOT NULL, -- Who taught this session?
    title VARCHAR(255) NOT NULL,
    description TEXT,
    -- 4. ASSETS
    video_url VARCHAR(255) NOT NULL, -- The main recording
    thumbnail_url VARCHAR(255),
    notes_pdf_url VARCHAR(255),      -- Whiteboard PDF
    -- 5. TIMING
    session_date DATE NOT NULL,
    duration_minutes INT DEFAULT 60,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    -- Constraints
    CONSTRAINT fk_rec_batch FOREIGN KEY (batch_id) REFERENCES batches(id) ON DELETE CASCADE,
    CONSTRAINT fk_rec_enrollment FOREIGN KEY (enrollment_id) REFERENCES learner_enrollments(id) ON DELETE CASCADE,
    CONSTRAINT fk_rec_instructor FOREIGN KEY (instructor_id) REFERENCES user_login(user_id) ON DELETE CASCADE
);

-- Index 1: "Show all recordings for Batch A"
CREATE INDEX idx_rec_batch ON session_recordings(batch_id);
-- Index 2: "Show all private recordings for Enrollment #505"
CREATE INDEX idx_rec_enrollment ON session_recordings(enrollment_id);

CREATE TABLE IF NOT EXISTS certificates (
    id INT AUTO_INCREMENT PRIMARY KEY,
    enrollment_id INT NOT NULL, -- Links to User + Course/Batch

    -- The Unique Identity
    certificate_code VARCHAR(50) UNIQUE NOT NULL, -- e.g., "EDUTECH-2026-A7X9"

    -- The Asset
    file_url VARCHAR(255) NOT NULL, -- Link to the generated PDF

    -- Metadata for Display
    recipient_name VARCHAR(100) NOT NULL, -- Stored snapshot of name at time of issue
    course_title VARCHAR(255) NOT NULL,   -- Stored snapshot of title

    issue_date DATE NOT NULL,
    expiry_date DATE, -- Optional (some certs expire in 2 years)

    status ENUM('VALID', 'REVOKED') DEFAULT 'VALID', -- If a student refunds, revoke it

    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

    -- Foreign Key
    CONSTRAINT fk_cert_enrollment FOREIGN KEY (enrollment_id) REFERENCES learner_enrollments(id) ON DELETE CASCADE
);