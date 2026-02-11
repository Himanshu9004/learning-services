CREATE TABLE IF NOT EXISTS cohort_category (
    id INT AUTO_INCREMENT PRIMARY KEY,
    business_id INT NOT NULL,
    category_id INT NOT NULL,
    name VARCHAR(100) NOT NULL,
    slug VARCHAR(100) UNIQUE,
    icon_url VARCHAR(255),
    description TEXT ,
    is_popular  BOOLEAN DEFAULT FALSE
);

CREATE TABLE IF NOT EXISTS cohort_subcategory (
    id INT AUTO_INCREMENT PRIMARY KEY,
    cohort_category_id INT NOT NULL,
    sub_category_id INT NOT NULL,
    name VARCHAR(100) NOT NULL,
    slug VARCHAR(100) UNIQUE,
    icon_url VARCHAR(255),
    description TEXT,
    option_value JSON,
    is_popular BOOLEAN DEFAULT FALSE
);

CREATE TABLE IF NOT EXISTS user_cohorts (
    id INT AUTO_INCREMENT PRIMARY KEY,
    user_id VARCHAR(255) NOT NULL,
    cohort_category_id INT NOT NULL,
    cohort_subcategory_id INT NOT NULL, -- Matches cohort_subcategory.id (BIGINT)
    slug VARCHAR(100) NOT NULL, -- Matches cohort_subcategory.id (BIGINT)
    is_primary BOOLEAN DEFAULT FALSE,
    selected_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);