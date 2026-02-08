CREATE TABLE IF NOT EXISTS cohorts (
                         id INT AUTO_INCREMENT PRIMARY KEY,                         id BIGINT PRIMARY KEY AUTO_INCREMENT,
                         business_id INT NOT NULL,
                         category_id INT NOT NULL,       -- Link to parent Category
                         name VARCHAR(100) NOT NULL,        -- e.g., "IIT-JEE", "Class 11"
                         slug VARCHAR(100) UNIQUE,          -- e.g., "iit-jee-class-11" (for URLs)
                         icon_url VARCHAR(255),
                         description TEXT,                  -- Optional: "For students targeting 2026..."
                         is_popular BOOLEAN DEFAULT FALSE,  -- To show in the top "Popular Exams" row
                         FOREIGN KEY (business_id) REFERENCES businesses(id) ON DELETE CASCADE,
                         FOREIGN KEY (category_id) REFERENCES categories(id) ON DELETE CASCADE
);

CREATE TABLE user_cohorts (
                              id INT PRIMARY KEY AUTO_INCREMENT,
                              user_id  VARCHAR NOT NULL,
                              cohort_id INT NOT NULL,
                              is_primary BOOLEAN DEFAULT FALSE,  -- User might have one "Main" goal
                              selected_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                              FOREIGN KEY (cohort_id) REFERENCES cohorts(id) ON DELETE CASCADE
);