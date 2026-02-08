CREATE TABLE IF NOT EXISTS auth_otp (
    id INT AUTO_INCREMENT PRIMARY KEY, -- BIGINT because this table grows fast
    phone_number VARCHAR(15) NOT NULL,
    otp_code VARCHAR(10) NOT NULL, -- Store hashed in production!
    source VARCHAR(100) NULL,
    purpose VARCHAR(20) DEFAULT 'LOGIN', -- 'LOGIN', 'RESET_PASSWORD', 'VERIFY_EMAIL'
    expires_at TIMESTAMP NOT NULL,
    is_used BOOLEAN DEFAULT FALSE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    INDEX idx_otp_lookup (phone_number, otp_code, is_used)
);

CREATE TABLE IF NOT EXISTS user_login (
    id INT AUTO_INCREMENT PRIMARY KEY,
    user_id VARCHAR(100) UNIQUE NOT NULL,
    phone_number VARCHAR(15) UNIQUE NOT NULL, -- Primary login method
    email VARCHAR(100) UNIQUE,          -- Optional secondary
    user_type ENUM('LEARNER', 'PROFESSIONAL','INSTRUCTOR', 'OTHER') DEFAULT 'LEARNER',
    whats_app_enabled BOOLEAN DEFAULT FALSE,
    is_email_verified BOOLEAN DEFAULT FALSE,
    is_active BOOLEAN DEFAULT TRUE,
    last_login_at TIMESTAMP NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS roles (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL UNIQUE, -- e.g., 'STUDENT', 'INSTRUCTOR', 'ADMIN'
    description VARCHAR(255),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS user_roles (
    id INT AUTO_INCREMENT PRIMARY KEY,
    user_id VARCHAR(100) NOT NULL,
    role_id INT NOT NULL,
    assigned_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    UNIQUE KEY uk_user_role(user_id, role_id)
);
