-- 1. Create the banner_configurations table
CREATE TABLE IF NOT EXISTS banner_config (
    id INT AUTO_INCREMENT PRIMARY KEY,
    title VARCHAR(255) NOT NULL,
    subtitle VARCHAR(255),
    description TEXT,
    cta_text VARCHAR(100),
    cta_href VARCHAR(255),
    image_url VARCHAR(1024),
    bg_style VARCHAR(255) COMMENT 'Tailwind CSS gradient classes or hex codes',
    device_type VARCHAR(50) DEFAULT 'ALL' COMMENT 'DESKTOP, MOBILE, TABLET, or ALL',
    start_time DATETIME,
    end_time DATETIME,
    is_active BOOLEAN DEFAULT TRUE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);