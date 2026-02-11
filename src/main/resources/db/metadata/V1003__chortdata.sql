INSERT INTO cohort_category (business_id, category_id, name, slug, icon_url, description, is_popular) VALUES
-- 1. School (Mapped to K12_EDUCATION)
(1, 1, 'School Prep', 'school-prep', 'https://cdn.example.com/icons/school.png', 'Comprehensive school syllabus coverage for Boards and Olympiads.', FALSE),

-- 2. IIT-JEE (Mapped to UNIVERSITY_COURSES for Engineering alignment)
(1, 2, 'IIT-JEE', 'iit-jee', 'https://cdn.example.com/icons/atom.png', 'Crack JEE Mains and Advanced with top educators.', TRUE),

-- 3. NEET (Mapped to UNIVERSITY_COURSES for Science alignment)
(1, 2, 'NEET', 'neet', 'https://cdn.example.com/icons/stethoscope.png', 'Medical entrance preparation for aspiring doctors.', TRUE),

-- 4. Technology (Mapped to SOFTWARE_DEVELOPMENT)
(2, 3, 'Technology', 'technology', 'https://cdn.example.com/icons/code.png', 'Full stack development, Cloud, and emerging tech.', TRUE),

-- 5. Skill Development (Mapped to PROFESSIONAL_SKILLS)
(4, 8, 'Skill Development', 'skill-development', 'https://cdn.example.com/icons/skills.png', 'Soft skills, leadership, and corporate readiness.', FALSE),

-- 6. Interview & Job (Mapped to INTERVIEW_PREP)
(4, 7, 'Interview & Job', 'interview-job', 'https://cdn.example.com/icons/briefcase.png', 'Aptitude, DSA, and Mock Interviews for your dream job.', TRUE),

-- 7. Consultancy (Mapped to BUSINESS_STRATEGY)
(5, 9, 'Consultancy', 'consultancy', 'https://cdn.example.com/icons/strategy.png', 'Expert guidance on business growth and management.', FALSE);

INSERT INTO cohort_subcategory
(cohort_category_id, sub_category_id, name, slug, icon_url, description, option_value, is_popular)
VALUES

-- ==========================================
-- 1. Linking to 'School Prep' (cohort_category_id = 1)
-- ==========================================
(1, 1, 'Mathematics (Class 10-12)', 'math-k12', 'https://cdn.example.com/icons/math.png', 'NCERT and Board focus', '{"class": ["10", "11", "12"]}', TRUE),
(1, 2, 'Physics (School)', 'physics-k12', 'https://cdn.example.com/icons/physics.png', 'Core concepts and labs', '{"class": ["10", "11", "12"]}', TRUE),
(1, 3, 'Chemistry (School)', 'chem-k12', 'https://cdn.example.com/icons/chem.png', 'Organic and Inorganic basics', '{"class": ["10", "11", "12"]}', FALSE),

-- ==========================================
-- 2. Linking to 'IIT-JEE' (cohort_category_id = 2)
-- ==========================================
(2, 11, 'Engineering Mathematics', 'engg-math-jee', 'https://cdn.example.com/icons/calc.png', 'Advanced calculus for JEE', '{"exam": "JEE"}', TRUE),
(2, 18, 'Advanced Chemistry', 'adv-chem-jee', 'https://cdn.example.com/icons/flask.png', 'High difficulty problem solving', '{"exam": "JEE"}', TRUE),
(2, 12, 'Digital Electronics', 'digi-elec-jee', 'https://cdn.example.com/icons/chip.png', 'Physics semiconductor topics', '{"exam": "JEE"}', FALSE),

-- ==========================================
-- 3. Linking to 'Technology' (cohort_category_id = 4)
-- ==========================================
(4, 21, 'Java Fullstack', 'java-fullstack-pro', 'https://cdn.example.com/icons/java.png', 'Spring Boot & Microservices', '{"level": "Advanced"}', TRUE),
(4, 22, 'MERN Stack', 'mern-stack-dev', 'https://cdn.example.com/icons/react.png', 'React, Node, Mongo mastery', '{"level": "Intermediate"}', TRUE),
(4, 23, 'Python Data Science', 'python-ds-live', 'https://cdn.example.com/icons/python.png', 'AI/ML foundation', '{"level": "Beginner"}', TRUE),

-- ==========================================
-- 4. Linking to 'Interview & Job' (cohort_category_id = 6)
-- ==========================================
(6, 61, 'DSA & LeetCode', 'dsa-cracker', 'https://cdn.example.com/icons/algo.png', 'Faang level problem solving', '{"companies": ["Google", "Amazon"]}', TRUE),
(6, 64, 'HR Interview Rounds', 'hr-prep', 'https://cdn.example.com/icons/hr.png', 'Behavioral and situational Q&A', '{"type": "Non-Tech"}', FALSE),
(6, 67, 'Resume Building', 'resume-craft', 'https://cdn.example.com/icons/cv.png', 'ATS friendly resume creation', '{"type": "Documentation"}', TRUE),

-- ==========================================
-- 5. Linking to 'Skill Development' (cohort_category_id = 5)
-- ==========================================
(5, 71, 'Business Email Writing', 'email-biz', 'https://cdn.example.com/icons/email.png', 'Professional communication', '{"focus": "Corporate"}', TRUE),
(5, 73, 'Presentation Skills', 'ppt-mastery', 'https://cdn.example.com/icons/ppt.png', 'Public speaking and slides', '{"focus": "Soft Skills"}', FALSE),

-- ==========================================
-- 6. Linking to 'Consultancy' (cohort_category_id = 7)
-- ==========================================
(7, 81, 'Digital Marketing Strategy', 'digital-mkt-strat', 'https://cdn.example.com/icons/seo.png', 'SEO, SEM and Brand building', '{"duration": "6 weeks"}', TRUE),
(7, 89, 'B2B Sales Pipeline', 'b2b-sales-pro', 'https://cdn.example.com/icons/sales.png', 'Closing high ticket deals', '{"duration": "4 weeks"}', FALSE);