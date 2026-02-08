-- ==========================================
-- Table 1: Businesses (Formerly Boards)
-- ==========================================
CREATE TABLE IF NOT EXISTS businesses (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(150) NOT NULL,
    label VARCHAR(150),
    type VARCHAR(50),
    image_url VARCHAR(255),
    description TEXT,
    is_active BOOLEAN DEFAULT TRUE,
    lang VARCHAR(50) DEFAULT 'en',
    region VARCHAR(100),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    created_by VARCHAR(100),
    updated_by VARCHAR(100)
);

-- ==========================================
-- Table 2: Categories
-- ==========================================
CREATE TABLE IF NOT EXISTS categories (
    id INT AUTO_INCREMENT PRIMARY KEY,
    business_id INT NOT NULL,
    name VARCHAR(150) NOT NULL,
    label VARCHAR(150),
    type VARCHAR(50),
    image_url VARCHAR(255),
    description TEXT,
    lang VARCHAR(50) DEFAULT 'en',
    region VARCHAR(100),
    is_active BOOLEAN DEFAULT TRUE,
    display_order INT DEFAULT 0,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    created_by VARCHAR(100),
    updated_by VARCHAR(100),
    CONSTRAINT fk_categories_business
        FOREIGN KEY (business_id) REFERENCES businesses(id) ON DELETE CASCADE
);

-- ==========================================
-- Table 3: SubCategories
-- ==========================================
CREATE TABLE IF NOT EXISTS sub_categories (
    id INT AUTO_INCREMENT PRIMARY KEY,
    category_id INT NOT NULL,
    business_id INT NOT NULL,
    name VARCHAR(150) NOT NULL,
    label VARCHAR(150),
    image_url VARCHAR(255),
    description TEXT,
    lang VARCHAR(50) DEFAULT 'en',
    region VARCHAR(100),
    is_active BOOLEAN DEFAULT TRUE,
    display_order INT DEFAULT 0,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    created_by VARCHAR(100),
    updated_by VARCHAR(100),
    CONSTRAINT fk_subcategories_cat
        FOREIGN KEY (category_id) REFERENCES categories(id) ON DELETE CASCADE,
    CONSTRAINT fk_subcategories_business
        FOREIGN KEY (business_id) REFERENCES businesses(id) ON DELETE CASCADE
);

-- ==========================================
-- Table 4: SubCategoryDetails
-- ==========================================
CREATE TABLE IF NOT EXISTS sub_category_details (
    id INT AUTO_INCREMENT PRIMARY KEY,
    sub_category_id INT NOT NULL,
    name VARCHAR(150) NOT NULL,
    label VARCHAR(150),
    description TEXT,
    params JSON,
    region VARCHAR(100),
    is_active BOOLEAN DEFAULT TRUE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    created_by VARCHAR(100),
    updated_by VARCHAR(100),
    CONSTRAINT fk_subcatdetails_subcat
        FOREIGN KEY (sub_category_id) REFERENCES sub_categories(id) ON DELETE CASCADE
);

-- ==========================================
-- Indexes for Performance
-- ==========================================
CREATE INDEX idx_categories_business ON categories(business_id);
CREATE INDEX idx_subcategories_cat ON sub_categories(category_id);
CREATE INDEX idx_sub_cat_details_subcat ON sub_category_details(sub_category_id);