CREATE TABLE IF NOT EXISTS instructor_profiles (
    user_id VARCHAR(100) PRIMARY KEY, -- 1:1 Link to users table
    headline VARCHAR(150),
    biography TEXT,
    intro_video_url JSON,
    total_experience_years INT DEFAULT 0,
    qualifications TEXT,
    current_organization VARCHAR(255),
    -- Example: ["Mathematics", "Physics", "JEE Mains"]
    expertise_tags JSON,
 -- Example: ["English", "Hindi", "Bengali"]
    teaching_languages JSON,
    teaching_mode JSON,
 -- Verification
    resume_url VARCHAR(255),
    linkedin_profile VARCHAR(255),
    verification_status ENUM('PENDING', 'VERIFIED', 'REJECTED') DEFAULT 'PENDING',
    rejection_reason TEXT,
    is_featured BOOLEAN DEFAULT FALSE,
    action_at TIMESTAMP,
    action_by TIMESTAMP,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    CONSTRAINT fk_instructor_user FOREIGN KEY (user_id) REFERENCES users(user_id) ON DELETE CASCADE
);

CREATE TABLE IF NOT EXISTS instructor_price (
    id INT AUTO_INCREMENT PRIMARY KEY,
    user_id VARCHAR(100) NOT NULL,           -- The Instructor
    sub_category_id INT NOT NULL,   -- The Subject (from your earlier table)
    hourly_rate DECIMAL(10, 2) NOT NULL,
    currency VARCHAR(10) DEFAULT 'INR',
    experience_years INT DEFAULT 0,
    -- Example: "Physics for JEE Mains" vs "Physics for Class 10"
    description VARCHAR(255),
    is_active BOOLEAN DEFAULT TRUE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    -- Foreign Keys
    CONSTRAINT fk_rates_instructor FOREIGN KEY (user_id) REFERENCES users(user_id) ON DELETE CASCADE,
    CONSTRAINT fk_rates_subject FOREIGN KEY (sub_category_id) REFERENCES sub_categories(id) ON DELETE CASCADE,
    -- Ensure an instructor can't have duplicate rates for the exact same subject
    UNIQUE KEY unique_instructor_subject (user_id, sub_category_id)
);


CREATE TABLE IF NOT EXISTS instructor_stats (
    user_id VARCHAR(100) PRIMARY KEY, -- 1:1 Relationship
    -- Engagement Metrics
    rating_avg DECIMAL(3, 2) DEFAULT 0.00,  -- e.g. 4.85
    review_count INT DEFAULT 0,             -- Total reviews received
    -- Business Metrics
    students_taught_count INT DEFAULT 0,    -- Total unique students
    courses_count INT DEFAULT 0,            -- Total active courses/subjects
    -- Analytics (Optional but useful)
    profile_views INT DEFAULT 0,            -- How many people clicked their profile
    response_time_minutes INT DEFAULT 0,    -- Avg time to reply to chat
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    CONSTRAINT fk_inst_summary_user FOREIGN KEY (user_id) REFERENCES users(user_id) ON DELETE CASCADE
);
