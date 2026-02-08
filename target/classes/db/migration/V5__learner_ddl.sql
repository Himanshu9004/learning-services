CREATE TABLE IF NOT EXISTS learner_profiles (
    id INT AUTO_INCREMENT PRIMARY KEY,
    user_id VARCHAR(100) NOT NULL,  -- The "Parent" Account (Login ID)
    -- Example: ["Easy", "Medium"]
    lerner_level JSON,
    name VARCHAR(100) NOT NULL,
    profile_pic VARCHAR(255),  -- e.g., "avatar_robot.png" or "avatar_princess.png"
    -- Preferences
    interests JSON,
    profile_tag VARCHAR(100),
    -- Status
    is_active BOOLEAN DEFAULT TRUE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    -- Foreign Keys
    CONSTRAINT fk_learner_owner FOREIGN KEY (user_id) REFERENCES user_login(user_id) ON DELETE CASCADE
);


CREATE TABLE IF NOT EXISTS learner_stats (
    learner_id INT PRIMARY KEY, -- 1:1 Link to learners table
    -- 1. Engagement (The "Sticky" Metrics)
    total_watch_time_minutes INT DEFAULT 0,  -- Total time spent learning
    lessons_completed_count INT DEFAULT 0,
    login_streak_days INT DEFAULT 0,         -- Current daily streak
    max_streak_days INT DEFAULT 0,           -- All-time best streak
    last_activity_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    -- 2. Academic Performance (The "Serious" Metrics)
    total_assignments_submitted INT DEFAULT 0,
    avg_quiz_score DECIMAL(5, 2) DEFAULT 0.00, -- e.g., 85.50%
    certificates_earned INT DEFAULT 0,
    -- 3. Gamification (The "Fun" Metrics)
    xp_points INT DEFAULT 0,                 -- Experience points for Leaderboard
    current_level INT DEFAULT 1,             -- Level 1, Level 2...
    badges_earned JSON,                      -- e.g. ["Early Bird", "Math Wizard"]
    -- 4. Weakness/Strength Analysis (AI/ML Ready)
    -- Stores IDs of topics where user is struggling/excelling
    strong_courses JSON, -- e.g. ["Algebra", "Python"]
    weak_courses JSON,   -- e.g. ["Calculus", "Recursion"]
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    -- Foreign Key
    CONSTRAINT fk_stats_learner FOREIGN KEY (learner_id) REFERENCES learner_profiles(id) ON DELETE CASCADE
);