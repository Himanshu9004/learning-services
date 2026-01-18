CREATE TABLE IF NOT EXISTS courses (
    id INT AUTO_INCREMENT PRIMARY KEY,
    -- 1. HIERARCHY / CATEGORIZATION
    business_id INT NOT NULL,      -- e.g. CBSE / Tech Training
    category_id INT NOT NULL,      -- e.g. Programming
    sub_category_id INT NULL,      -- e.g. Python
    instructor_id INT NOT NULL,    -- The Creator
    -- 2. BASIC INFO
    title VARCHAR(255) NOT NULL,
    subtitle VARCHAR(255),         -- Short catchy phrase
    description TEXT,              -- Full HTML/Rich-text description
    language VARCHAR(50) DEFAULT 'en',
    difficulty_level ENUM('BEGINNER', 'INTERMEDIATE', 'ADVANCED', 'ALL_LEVELS') DEFAULT 'BEGINNER',
    -- 3. MEDIA & MARKETING
    thumbnail_url VARCHAR(255),    -- Course Card Image
    trailer_video_url VARCHAR(255),-- Promo video for un-enrolled users
    -- 4. SALES INFO
    price DECIMAL(10, 2) NOT NULL DEFAULT 0.00,
    discount_price DECIMAL(10, 2), -- Sale price
    currency VARCHAR(10) DEFAULT 'INR',
    is_free BOOLEAN DEFAULT FALSE,
    -- 5. INFO LISTS (Stored as JSON for flexibility)
    -- e.g. ["Basic Computer Skills", "No coding experience needed"]
    requirements JSON,
    -- e.g. ["Build 3 Projects", "Master OOPs"]
    learning_outcomes JSON,
    -- 6. STATUS
    -- Status Flow: DRAFT -> PENDING_REVIEW -> PUBLISHED (Approved) -> REJECTED
    status ENUM('DRAFT', 'PENDING_REVIEW', 'PUBLISHED', 'REJECTED', 'ARCHIVED') DEFAULT 'DRAFT',
    -- APPROVAL WORKFLOW
    approved_at TIMESTAMP NULL,
    approved_by INT NULL,         -- The Admin who clicked "Approve"
    approval_remark TEXT,         -- e.g., "Thumbnail text is unreadable, please fix."
    total_duration_minutes INT DEFAULT 0, -- Auto-calculated sum of all lessons

    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,

    -- Constraints
    CONSTRAINT fk_course_business FOREIGN KEY (business_id) REFERENCES businesses(id),
    CONSTRAINT fk_course_cat FOREIGN KEY (category_id) REFERENCES categories(id),
    CONSTRAINT fk_course_subcat FOREIGN KEY (sub_category_id) REFERENCES sub_categories(id),
    CONSTRAINT fk_course_instr FOREIGN KEY (instructor_id) REFERENCES users(id),
    CONSTRAINT fk_course_approver FOREIGN KEY (approved_by) REFERENCES users(id) ON DELETE SET NULL
);

-- Index for Catalog Search: "Show me Published Python courses"
CREATE INDEX idx_course_search ON courses(sub_category_id, status);


CREATE TABLE IF NOT EXISTS course_sections (
    id INT AUTO_INCREMENT PRIMARY KEY,
    course_id INT NOT NULL,
    title VARCHAR(255) NOT NULL,
    description TEXT,
    -- CONTENT
    video_url VARCHAR(255),
    document_url VARCHAR(255),
    content_text TEXT,

    duration_seconds INT DEFAULT 0,
    status ENUM('DRAFT', 'PENDING_REVIEW', 'APPROVED', 'REJECTED') DEFAULT 'DRAFT',
    -- APPROVAL WORKFLOW
    is_approved BOOLEAN DEFAULT FALSE, -- Quick flag for queries
    approved_at TIMESTAMP NULL,
    approved_by INT NULL,
    approval_remark TEXT,
    sort_order INT NOT NULL DEFAULT 0,
    is_active BOOLEAN DEFAULT TRUE,
    CONSTRAINT fk_section_course FOREIGN KEY (course_id) REFERENCES courses(id) ON DELETE CASCADE,
    CONSTRAINT fk_sect_approver FOREIGN KEY (approved_by) REFERENCES users(id) ON DELETE SET NULL
);


CREATE TABLE IF NOT EXISTS course_lessons (
    id INT AUTO_INCREMENT PRIMARY KEY,
    section_id INT NOT NULL,
    course_id INT NOT NULL,
    title VARCHAR(255) NOT NULL,
    lesson_type ENUM('VIDEO', 'DOCUMENT', 'QUIZ', 'IFRAME') NOT NULL DEFAULT 'VIDEO',
    -- CONTENT
    video_url VARCHAR(255),
    document_url VARCHAR(255),
    content_text TEXT,
    duration_seconds INT DEFAULT 0,
   -- APPROVAL WORKFLOW
    status ENUM('DRAFT', 'PENDING_REVIEW', 'APPROVED', 'REJECTED') DEFAULT 'DRAFT',
    approved_at TIMESTAMP NULL,
    approved_by INT NULL,
    approval_remark TEXT,         -- e.g., "Audio cuts out at 02:30."
    is_preview BOOLEAN DEFAULT FALSE,
    sort_order INT NOT NULL DEFAULT 0,
    is_active BOOLEAN DEFAULT TRUE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_lesson_section FOREIGN KEY (section_id) REFERENCES course_sections(id) ON DELETE CASCADE,
    CONSTRAINT fk_lesson_course FOREIGN KEY (course_id) REFERENCES courses(id) ON DELETE CASCADE,
    CONSTRAINT fk_lesson_approver FOREIGN KEY (approved_by) REFERENCES users(id) ON DELETE SET NULL
);