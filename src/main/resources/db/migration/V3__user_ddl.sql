
CREATE TABLE IF NOT EXISTS user_profile (
    user_id VARCHAR(100) PRIMARY KEY, -- One-to-One relationship
    first_name VARCHAR(100),
    last_name VARCHAR(100),
    display_name VARCHAR(100), -- e.g., "Tutor John"
    profile_pic TEXT,
    bio TEXT,
    params JSON,
    city VARCHAR(100),
    state VARCHAR(100),
    country VARCHAR(100) DEFAULT 'India',
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    CONSTRAINT fk_profile_user FOREIGN KEY (user_id) REFERENCES users(user_id) ON DELETE CASCADE
);

CREATE TABLE IF NOT EXISTS user_addresses (
    id INT AUTO_INCREMENT PRIMARY KEY,
    user_id VARCHAR(100) NOT NULL,
    address_type VARCHAR(50) DEFAULT 'HOME', -- e.g., HOME, WORK, BILLING
    is_default BOOLEAN DEFAULT FALSE,        -- True if this is the primary address
    address_line1 VARCHAR(255) NOT NULL,
    address_line2 VARCHAR(255),
    landmark VARCHAR(255),
    city VARCHAR(100) NOT NULL,
    state VARCHAR(100) NOT NULL,
    postal_code VARCHAR(20) NOT NULL,
    country VARCHAR(100) DEFAULT 'India',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    CONSTRAINT fk_address_user FOREIGN KEY (user_id) REFERENCES users(user_id) ON DELETE CASCADE,
    INDEX idx_user_address (user_id)
);
