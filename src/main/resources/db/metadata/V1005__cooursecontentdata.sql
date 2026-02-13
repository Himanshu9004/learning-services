INSERT INTO courses (
    business_id,
    category_id,
    sub_category_id,
    instructor_id,
    title,
    subtitle,
    description,
    lang,
    difficulty_level,
    trailerVideo,
    full_video,
    document_url,
    price,
    discount_price,
    currency,
    is_free,
    requirements,
    learning_outcomes,
    status,
    approved_at,
    approved_by,
    total_duration_minutes,
    section,
    lessons
)
VALUES
-- ==========================================
-- 1. Java Fullstack Course (Tech)
-- Linking to Category 3 (Software Dev) and SubCat 21 (Java)
-- ==========================================
(
    1, -- business_id (Ref: user_login.id = 1)
    3, -- category_id (Ref: Software Development)
    21, -- sub_category_id (Ref: Java Fullstack)
    '3844U9Q3DS', -- instructor_id (Ref: User ID)

    'Java Fullstack Masterclass: Zero to Hero',
    'Build production-ready applications with Java, Spring Boot, and React.',
    '<p>Complete guide to becoming a Fullstack Developer...</p>',
    'en',
    'ALL_LEVELS',

    -- JSON Data
    '{"url": "https://youtu.be/trailer1", "provider": "YOUTUBE"}',
    '{"url": "https://vimeo.com/course1", "provider": "VIMEO"}',
    'https://cdn.example.com/java-syllabus.pdf',

    4999.00,
    2499.00,
    'INR',
    FALSE,

    -- JSON Lists
    '["Basic computer knowledge", "No prior coding experience needed"]',
    '["Build REST APIs with Spring Boot", "Create frontend with React", "Deploy to AWS"]',

    'PUBLISHED',
    NOW(),
    'admin',
    2400, -- 40 Hours
    12,   -- Sections
    145   -- Lessons
),

-- ==========================================
-- 2. Class 10 Math (School)
-- Linking to Category 1 (K12) and SubCat 1 (Math)
-- ==========================================
(
    1,
    1, -- category_id (Ref: K12 Education)
    1, -- sub_category_id (Ref: Mathematics)
    '3844U9Q3DS',

    'Class 10 Mathematics Complete Guide (CBSE)',
    'Score 100/100 in your Board Exams with simplified concepts.',
    '<p>Comprehensive coverage of NCERT with solved examples...</p>',
    'en',
    'BEGINNER',

    '{"url": "https://youtu.be/trailer2", "provider": "YOUTUBE"}',
    '{"url": "https://vimeo.com/course2", "provider": "VIMEO"}',
    'https://cdn.example.com/math10-notes.pdf',

    1999.00,
    999.00,
    'INR',
    FALSE,

    '["Class 9 Math basics", "NCERT Textbook"]',
    '["Master Algebra and Geometry", "Solve complex trigonometry problems"]',

    'PUBLISHED',
    NOW(),
    'admin',
    1800, -- 30 Hours
    15,
    90
),

-- ==========================================
-- 3. DSA for Interviews (Career)
-- Linking to Category 7 (Interview Prep) and SubCat 61 (DSA)
-- ==========================================
(
    1,
    7, -- category_id (Ref: Interview Prep)
    61, -- sub_category_id (Ref: DSA & LeetCode)
    '3844U9Q3DS',

    'Master DSA for FAANG Interviews',
    'Crack coding interviews at Google, Amazon, and Microsoft.',
    '<p>Deep dive into Data Structures and Algorithms...</p>',
    'en',
    'ADVANCED',

    '{"url": "https://youtu.be/trailer3", "provider": "YOUTUBE"}',
    '{"url": "https://vimeo.com/course3", "provider": "VIMEO"}',
    'https://cdn.example.com/dsa-cheatsheet.pdf',

    3999.00,
    2999.00,
    'INR',
    FALSE,

    '["Knowledge of one programming language (Java/C++/Python)"]',
    '["Solve 200+ LeetCode problems", "Master Dynamic Programming", "Graph Algorithms"]',

    'PUBLISHED',
    NOW(),
    'admin',
    3000, -- 50 Hours
    20,
    200
);


INSERT INTO batches
(
    business_id,
    sub_category_id,
    course_id,
    title,
    batch_code,
    description,
    thumbnail_url,
    intro_video_url,
    syllabus_pdf_url,
    batch_type,
    mode,
    start_date,
    end_date,
    enrollment_end_date,
    max_seats,
    seats_filled,
    status,
    price,
    discount_price
)
VALUES

-- =======================================================
-- 1. Java Fullstack Bootcamp (Linked to Course ID 1)
-- =======================================================
(
    1, -- Business ID (Instructor)
    21, -- SubCat: Java Fullstack
    1,  -- Course ID: 'Java Fullstack Masterclass'

    'Java Fullstack Live Bootcamp (April 2026)',
    'JAVA-APR-26',
    'Live mentorship program covering Spring Boot, React, and Cloud deployment. Includes placement assistance.',
    'https://cdn.example.com/thumbnails/java-bootcamp-live.jpg',
    '{"provider": "YOUTUBE", "url": "https://youtu.be/java-intro", "title": "Bootcamp Orientation"}',
    'https://cdn.example.com/pdfs/java-bootcamp-schedule.pdf',

    'BOOTCAMP',
    'ONLINE',
    '2026-04-01',
    '2026-07-01',
    '2026-03-25',

    100, -- Max Seats
    45,  -- Filled
    'OPEN',

    14999.00,
    9999.00
),

-- =======================================================
-- 2. Class 10 Math Toppers Batch (Linked to Course ID 2)
-- =======================================================
(
    1,
    1, -- SubCat: Mathematics
    2, -- Course ID: 'Class 10 Mathematics'

    'Class 10 Math - Board Exam Crushers',
    'MATH-10-2026',
    'Daily live classes for CBSE Class 10 students. Homework and weekly tests included.',
    'https://cdn.example.com/thumbnails/math-10-live.jpg',
    '{"provider": "YOUTUBE", "url": "https://youtu.be/math-demo", "title": "Meet your Math Teacher"}',
    'https://cdn.example.com/pdfs/math-10-planner.pdf',

    'REGULAR',
    'HYBRID', -- Online + Offline options
    '2026-03-15',
    '2027-02-15',
    '2026-04-01',

    60,
    10,
    'OPEN',

    5999.00,
    2999.00
),

-- =======================================================
-- 3. DSA Weekend Workshop (Linked to Course ID 3)
-- =======================================================
(
    1,
    61, -- SubCat: DSA
    3,  -- Course ID: 'Master DSA for FAANG'

    'DSA Weekend Sprint: Graph & DP',
    'DSA-WKND-MAY',
    'Intensive 4-weekend workshop focused purely on Dynamic Programming and Graphs.',
    'https://cdn.example.com/thumbnails/dsa-workshop.jpg',
    NULL,
    NULL,

    'WORKSHOP',
    'ONLINE',
    '2026-05-02',
    '2026-05-24',
    '2026-05-01',

    200,
    150,
    'UPCOMING',

    1999.00,
    999.00
);


INSERT INTO quizzes
(
    instructor_id,
    title,
    description,
    time_limit_minutes,
    passing_percentage,
    max_attempts,
    is_shuffle_questions,
    show_answers_after_submit
)
VALUES
-- ==========================================
-- TECH DOMAIN (Java/Spring)
-- ==========================================
(
    '3844U9Q3DS',
    'Java Core Basics: OOPs & Syntax',
    'Test your understanding of Object Oriented Programming principles and basic Java syntax.',
    30,   -- 30 Mins
    60,   -- 60% Passing
    3,    -- 3 Attempts
    TRUE, -- Shuffle
    TRUE  -- Show answers
),
(
    '3844U9Q3DS',
    'Spring Boot & Microservices Audit',
    'Advanced quiz covering Dependency Injection, REST APIs, and Actuator.',
    45,
    70,   -- Strict passing
    1,    -- Single attempt (Exam mode)
    TRUE,
    FALSE -- Don't show answers immediately
),
(
    '3844U9Q3DS',
    'React.js Component Lifecycle',
    'A quick check on Hooks, State, and Props.',
    15,
    50,
    0,    -- Unlimited attempts (Practice mode)
    FALSE,
    TRUE
),

-- ==========================================
-- SCHOOL DOMAIN (Math Class 10)
-- ==========================================
(
    '3844U9Q3DS',
    'Class 10 Algebra: Polynomials',
    'Weekly test on Polynomials and Quadratic Equations.',
    60,
    40,
    2,
    TRUE,
    TRUE
),
(
    '3844U9Q3DS',
    'Trigonometry Challenge',
    'Solve complex height and distance problems.',
    90,
    35,   -- Lower passing (Hard subject)
    1,
    FALSE,
    TRUE
),
(
    '3844U9Q3DS',
    'Science: Periodic Table',
    'Identify elements and their properties.',
    20,
    50,
    5,
    TRUE,
    TRUE
),

-- ==========================================
-- INTERVIEW PREP (DSA & Aptitude)
-- ==========================================
(
    '3844U9Q3DS',
    'DSA Sprint: Arrays & Strings',
    'Speed test! Solve 10 multiple choice questions on array manipulation.',
    10,   -- Speed test
    80,   -- High accuracy required
    10,
    TRUE,
    TRUE
),
(
    '3844U9Q3DS',
    'Data Structures: Linked Lists & Trees',
    'Conceptual questions on pointers, traversals, and recursion.',
    40,
    60,
    2,
    TRUE,
    FALSE
),
(
    '3844U9Q3DS',
    'Quantitative Aptitude: Speed Math',
    'Tests your calculation speed and accuracy for placement rounds.',
    30,
    50,
    1,
    TRUE,
    TRUE
),
(
    '3844U9Q3DS',
    'Logical Reasoning & Puzzles',
    'Blood relations, seating arrangements, and syllogisms.',
    45,
    50,
    3,
    TRUE,
    TRUE
);

INSERT INTO questions
(
    instructor_id,
    sub_category_id,
    difficulty_level,
    topic_tag,
    question_type,
    question_text,
    options,
    explanation_text,
    default_marks,
    status,
    approved_at,
    approved_by
)
VALUES

-- ==========================================================
-- QUIZ 1: Java Core Basics (ID: 1)
-- ==========================================================
('3844U9Q3DS', 21, 'EASY', 'Data Types', 'MCQ', 'What is the size of an int variable in Java?',
 '[{"id": 1, "text": "8 bit", "is_correct": false}, {"id": 2, "text": "16 bit", "is_correct": false}, {"id": 3, "text": "32 bit", "is_correct": true}, {"id": 4, "text": "64 bit", "is_correct": false}]',
 'int is a 32-bit signed two\'s complement integer.', 1, 'APPROVED', NOW(), '3844U9Q3DS'),

('3844U9Q3DS', 21, 'EASY', 'OOP', 'MCQ', 'Which keyword is used to inherit a class in Java?',
 '[{"id": 1, "text": "implements", "is_correct": false}, {"id": 2, "text": "extends", "is_correct": true}, {"id": 3, "text": "super", "is_correct": false}, {"id": 4, "text": "this", "is_correct": false}]',
 'The extends keyword is used to inherit from a class.', 1, 'APPROVED', NOW(), '3844U9Q3DS'),

('3844U9Q3DS', 21, 'MEDIUM', 'Strings', 'MCQ', 'Strings in Java are:',
 '[{"id": 1, "text": "Mutable", "is_correct": false}, {"id": 2, "text": "Immutable", "is_correct": true}, {"id": 3, "text": "Primitive", "is_correct": false}, {"id": 4, "text": "None", "is_correct": false}]',
 'String objects are immutable; their values cannot be changed once created.', 1, 'APPROVED', NOW(), '3844U9Q3DS'),

('3844U9Q3DS', 21, 'MEDIUM', 'Exceptions', 'MCQ', 'Which of these is a checked exception?',
 '[{"id": 1, "text": "NullPointerException", "is_correct": false}, {"id": 2, "text": "IOException", "is_correct": true}, {"id": 3, "text": "ArrayIndexOutOfBounds", "is_correct": false}, {"id": 4, "text": "ArithmeticException", "is_correct": false}]',
 'IOException is checked at compile time.', 1, 'APPROVED', NOW(), '3844U9Q3DS'),

('3844U9Q3DS', 21, 'HARD', 'Threads', 'MCQ', 'Which method is used to start a thread execution?',
 '[{"id": 1, "text": "run()", "is_correct": false}, {"id": 2, "text": "start()", "is_correct": true}, {"id": 3, "text": "init()", "is_correct": false}, {"id": 4, "text": "resume()", "is_correct": false}]',
 'start() creates a new thread and calls the run() method internally.', 1, 'APPROVED', NOW(), '3844U9Q3DS'),


-- ==========================================================
-- QUIZ 2: Spring Boot & Microservices (ID: 2)
-- ==========================================================
('3844U9Q3DS', 21, 'EASY', 'Annotations', 'MCQ', 'Which annotation is used to mark a class as a REST Controller?',
 '[{"id": 1, "text": "@Controller", "is_correct": false}, {"id": 2, "text": "@RestController", "is_correct": true}, {"id": 3, "text": "@Service", "is_correct": false}, {"id": 4, "text": "@Repository", "is_correct": false}]',
 '@RestController combines @Controller and @ResponseBody.', 1, 'APPROVED', NOW(), '3844U9Q3DS'),

('3844U9Q3DS', 21, 'MEDIUM', 'Config', 'MCQ', 'What is the default port for Spring Boot?',
 '[{"id": 1, "text": "8080", "is_correct": true}, {"id": 2, "text": "3306", "is_correct": false}, {"id": 3, "text": "80", "is_correct": false}, {"id": 4, "text": "4200", "is_correct": false}]',
 'Tomcat runs on 8080 by default.', 1, 'APPROVED', NOW(), '3844U9Q3DS'),

('3844U9Q3DS', 21, 'MEDIUM', 'DI', 'MCQ', 'Which annotation is used for Dependency Injection?',
 '[{"id": 1, "text": "@Inject", "is_correct": false}, {"id": 2, "text": "@Autowired", "is_correct": true}, {"id": 3, "text": "@Import", "is_correct": false}, {"id": 4, "text": "@Bean", "is_correct": false}]',
 '@Autowired injects the dependency implicitly.', 1, 'APPROVED', NOW(), '3844U9Q3DS'),

('3844U9Q3DS', 21, 'HARD', 'Actuator', 'MCQ', 'Which starter dependency is used for monitoring?',
 '[{"id": 1, "text": "spring-boot-starter-web", "is_correct": false}, {"id": 2, "text": "spring-boot-starter-actuator", "is_correct": true}, {"id": 3, "text": "spring-boot-starter-test", "is_correct": false}, {"id": 4, "text": "spring-boot-devtools", "is_correct": false}]',
 'Actuator provides endpoints for health, metrics, and info.', 1, 'APPROVED', NOW(), '3844U9Q3DS'),

('3844U9Q3DS', 21, 'HARD', 'Microservices', 'MCQ', 'What is Eureka used for in Microservices?',
 '[{"id": 1, "text": "Load Balancing", "is_correct": false}, {"id": 2, "text": "Service Discovery", "is_correct": true}, {"id": 3, "text": "Circuit Breaking", "is_correct": false}, {"id": 4, "text": "API Gateway", "is_correct": false}]',
 'Eureka is a service registry.', 1, 'APPROVED', NOW(), '3844U9Q3DS'),


-- ==========================================================
-- QUIZ 3: React.js Component Lifecycle (ID: 3)
-- ==========================================================
('3844U9Q3DS', 22, 'EASY', 'Hooks', 'MCQ', 'Which hook is used to manage state?',
 '[{"id": 1, "text": "useEffect", "is_correct": false}, {"id": 2, "text": "useState", "is_correct": true}, {"id": 3, "text": "useReducer", "is_correct": false}, {"id": 4, "text": "useContext", "is_correct": false}]',
 'useState returns a stateful value and a function to update it.', 1, 'APPROVED', NOW(), '3844U9Q3DS'),

('3844U9Q3DS', 22, 'MEDIUM', 'Effects', 'MCQ', 'When does useEffect(() => {}, []) run?',
 '[{"id": 1, "text": "Every render", "is_correct": false}, {"id": 2, "text": "Only on Mount", "is_correct": true}, {"id": 3, "text": "On Unmount", "is_correct": false}, {"id": 4, "text": "On Update", "is_correct": false}]',
 'Empty dependency array means it runs once after the initial render.', 1, 'APPROVED', NOW(), '3844U9Q3DS'),

('3844U9Q3DS', 22, 'MEDIUM', 'JSX', 'MCQ', 'What creates a Virtual DOM?',
 '[{"id": 1, "text": "React.createElement", "is_correct": true}, {"id": 2, "text": "document.createElement", "is_correct": false}, {"id": 3, "text": "HTML", "is_correct": false}, {"id": 4, "text": "XML", "is_correct": false}]',
 'React uses a lightweight copy of the DOM.', 1, 'APPROVED', NOW(), '3844U9Q3DS'),

('3844U9Q3DS', 22, 'HARD', 'Performance', 'MCQ', 'Which hook memoizes a function?',
 '[{"id": 1, "text": "useMemo", "is_correct": false}, {"id": 2, "text": "useCallback", "is_correct": true}, {"id": 3, "text": "useRef", "is_correct": false}, {"id": 4, "text": "useLayoutEffect", "is_correct": false}]',
 'useCallback returns a memoized callback function.', 1, 'APPROVED', NOW(), '3844U9Q3DS'),

('3844U9Q3DS', 22, 'HARD', 'Routing', 'MCQ', 'Which component is used for client-side routing?',
 '[{"id": 1, "text": "<a>", "is_correct": false}, {"id": 2, "text": "<Link>", "is_correct": true}, {"id": 3, "text": "<href>", "is_correct": false}, {"id": 4, "text": "<Go>", "is_correct": false}]',
 'Link from react-router-dom prevents page reload.', 1, 'APPROVED', NOW(), '3844U9Q3DS'),


-- ==========================================================
-- QUIZ 4: Class 10 Algebra (ID: 4)
-- ==========================================================
('3844U9Q3DS', 1, 'EASY', 'Polynomials', 'MCQ', 'What is the degree of a quadratic polynomial?',
 '[{"id": 1, "text": "0", "is_correct": false}, {"id": 2, "text": "1", "is_correct": false}, {"id": 3, "text": "2", "is_correct": true}, {"id": 4, "text": "3", "is_correct": false}]',
 'Quadratic means power of 2.', 1, 'APPROVED', NOW(), '3844U9Q3DS'),

('3844U9Q3DS', 1, 'MEDIUM', 'AP', 'MCQ', 'Find the 10th term of AP: 2, 7, 12...',
 '[{"id": 1, "text": "45", "is_correct": false}, {"id": 2, "text": "47", "is_correct": true}, {"id": 3, "text": "50", "is_correct": false}, {"id": 4, "text": "52", "is_correct": false}]',
 'a=2, d=5. T10 = a+9d = 2+45 = 47.', 1, 'APPROVED', NOW(), '3844U9Q3DS'),

('3844U9Q3DS', 1, 'MEDIUM', 'Equations', 'MCQ', 'The roots of x^2 - 9 = 0 are:',
 '[{"id": 1, "text": "3", "is_correct": false}, {"id": 2, "text": "-3", "is_correct": false}, {"id": 3, "text": "+3, -3", "is_correct": true}, {"id": 4, "text": "9", "is_correct": false}]',
 'x^2 = 9, so x = +/- 3.', 1, 'APPROVED', NOW(), '3844U9Q3DS'),

('3844U9Q3DS', 1, 'HARD', 'Real Numbers', 'MCQ', 'HCF of 96 and 404 is:',
 '[{"id": 1, "text": "4", "is_correct": true}, {"id": 2, "text": "2", "is_correct": false}, {"id": 3, "text": "8", "is_correct": false}, {"id": 4, "text": "12", "is_correct": false}]',
 '96=2^5*3, 404=2^2*101. HCF=2^2=4.', 1, 'APPROVED', NOW(), '3844U9Q3DS'),

('3844U9Q3DS', 1, 'EASY', 'Probability', 'MCQ', 'Probability of getting a head in a coin toss?',
 '[{"id": 1, "text": "1/2", "is_correct": true}, {"id": 2, "text": "1/4", "is_correct": false}, {"id": 3, "text": "1", "is_correct": false}, {"id": 4, "text": "0", "is_correct": false}]',
 '1 favorable outcome out of 2.', 1, 'APPROVED', NOW(), '3844U9Q3DS'),


-- ==========================================================
-- QUIZ 5: Trigonometry Challenge (ID: 5)
-- ==========================================================
('3844U9Q3DS', 1, 'EASY', 'Ratios', 'MCQ', 'Sin(30) is equal to:',
 '[{"id": 1, "text": "1/2", "is_correct": true}, {"id": 2, "text": "1", "is_correct": false}, {"id": 3, "text": "0", "is_correct": false}, {"id": 4, "text": "Root(3)/2", "is_correct": false}]',
 'Standard trigonometric table.', 1, 'APPROVED', NOW(), '3844U9Q3DS'),

('3844U9Q3DS', 1, 'MEDIUM', 'Identities', 'MCQ', 'Sin^2(A) + Cos^2(A) = ?',
 '[{"id": 1, "text": "0", "is_correct": false}, {"id": 2, "text": "1", "is_correct": true}, {"id": 3, "text": "2", "is_correct": false}, {"id": 4, "text": "-1", "is_correct": false}]',
 'This is the Pythagorean identity.', 1, 'APPROVED', NOW(), '3844U9Q3DS'),

('3844U9Q3DS', 1, 'MEDIUM', 'Heights', 'MCQ', 'Tan(45) = ?',
 '[{"id": 1, "text": "0", "is_correct": false}, {"id": 2, "text": "1/2", "is_correct": false}, {"id": 3, "text": "1", "is_correct": true}, {"id": 4, "text": "Infinity", "is_correct": false}]',
 'Tan 45 is 1.', 1, 'APPROVED', NOW(), '3844U9Q3DS'),

('3844U9Q3DS', 1, 'HARD', 'Complementary', 'MCQ', 'Sin(90 - A) is equal to:',
 '[{"id": 1, "text": "Sin A", "is_correct": false}, {"id": 2, "text": "Cos A", "is_correct": true}, {"id": 3, "text": "Tan A", "is_correct": false}, {"id": 4, "text": "Cosec A", "is_correct": false}]',
 'Co-function identity.', 1, 'APPROVED', NOW(), '3844U9Q3DS'),

('3844U9Q3DS', 1, 'HARD', 'Application', 'MCQ', 'If shadow length = tower height, angle of elevation is:',
 '[{"id": 1, "text": "30", "is_correct": false}, {"id": 2, "text": "60", "is_correct": false}, {"id": 3, "text": "45", "is_correct": true}, {"id": 4, "text": "90", "is_correct": false}]',
 'Tan(theta) = 1, so theta = 45.', 1, 'APPROVED', NOW(), '3844U9Q3DS'),


-- ==========================================================
-- QUIZ 6: Science: Periodic Table (ID: 6)
-- ==========================================================
('3844U9Q3DS', 3, 'EASY', 'Elements', 'MCQ', 'Symbol of Sodium is:',
 '[{"id": 1, "text": "S", "is_correct": false}, {"id": 2, "text": "So", "is_correct": false}, {"id": 3, "text": "Na", "is_correct": true}, {"id": 4, "text": "N", "is_correct": false}]',
 'Natrium (Latin).', 1, 'APPROVED', NOW(), '3844U9Q3DS'),

('3844U9Q3DS', 3, 'MEDIUM', 'Groups', 'MCQ', 'Noble gases belong to which group?',
 '[{"id": 1, "text": "1", "is_correct": false}, {"id": 2, "text": "17", "is_correct": false}, {"id": 3, "text": "18", "is_correct": true}, {"id": 4, "text": "2", "is_correct": false}]',
 'Group 18 contains Helium, Neon, etc.', 1, 'APPROVED', NOW(), '3844U9Q3DS'),

('3844U9Q3DS', 3, 'MEDIUM', 'Atomic Structure', 'MCQ', 'Atomic number is equal to number of:',
 '[{"id": 1, "text": "Neutrons", "is_correct": false}, {"id": 2, "text": "Protons", "is_correct": true}, {"id": 3, "text": "Electrons + Protons", "is_correct": false}, {"id": 4, "text": "Isotopes", "is_correct": false}]',
 'Atomic number defines the element identity.', 1, 'APPROVED', NOW(), '3844U9Q3DS'),

('3844U9Q3DS', 3, 'HARD', 'Trends', 'MCQ', 'Which element has highest electronegativity?',
 '[{"id": 1, "text": "Oxygen", "is_correct": false}, {"id": 2, "text": "Fluorine", "is_correct": true}, {"id": 3, "text": "Chlorine", "is_correct": false}, {"id": 4, "text": "Neon", "is_correct": false}]',
 'Fluorine is the most electronegative.', 1, 'APPROVED', NOW(), '3844U9Q3DS'),

('3844U9Q3DS', 3, 'EASY', 'Metals', 'MCQ', 'Which metal is liquid at room temperature?',
 '[{"id": 1, "text": "Iron", "is_correct": false}, {"id": 2, "text": "Mercury", "is_correct": true}, {"id": 3, "text": "Gold", "is_correct": false}, {"id": 4, "text": "Silver", "is_correct": false}]',
 'Hg (Mercury) is liquid.', 1, 'APPROVED', NOW(), '3844U9Q3DS'),


-- ==========================================================
-- QUIZ 7: DSA Sprint: Arrays & Strings (ID: 7)
-- ==========================================================
('3844U9Q3DS', 61, 'EASY', 'Arrays', 'MCQ', 'Index of first element in array is always:',
 '[{"id": 1, "text": "1", "is_correct": false}, {"id": 2, "text": "0", "is_correct": true}, {"id": 3, "text": "-1", "is_correct": false}, {"id": 4, "text": "Undefined", "is_correct": false}]',
 '0-based indexing.', 1, 'APPROVED', NOW(), '3844U9Q3DS'),

('3844U9Q3DS', 61, 'MEDIUM', 'Complexity', 'MCQ', 'Time complexity to access array element by index?',
 '[{"id": 1, "text": "O(1)", "is_correct": true}, {"id": 2, "text": "O(n)", "is_correct": false}, {"id": 3, "text": "O(log n)", "is_correct": false}, {"id": 4, "text": "O(n^2)", "is_correct": false}]',
 'Direct access is constant time.', 1, 'APPROVED', NOW(), '3844U9Q3DS'),

('3844U9Q3DS', 61, 'MEDIUM', 'Strings', 'MCQ', 'Checking if a string is palindrome takes:',
 '[{"id": 1, "text": "O(1)", "is_correct": false}, {"id": 2, "text": "O(n)", "is_correct": true}, {"id": 3, "text": "O(n^2)", "is_correct": false}, {"id": 4, "text": "O(log n)", "is_correct": false}]',
 'We traverse half the string.', 1, 'APPROVED', NOW(), '3844U9Q3DS'),

('3844U9Q3DS', 61, 'HARD', 'Algorithmic', 'MCQ', 'Best algorithm for Maximum Subarray Sum?',
 '[{"id": 1, "text": "Merge Sort", "is_correct": false}, {"id": 2, "text": "Kadane''s Algorithm", "is_correct": true}, {"id": 3, "text": "Binary Search", "is_correct": false}, {"id": 4, "text": "DFS", "is_correct": false}]',
 'Kadane gives O(n).', 1, 'APPROVED', NOW(), '3844U9Q3DS'),

('3844U9Q3DS', 61, 'HARD', 'Searching', 'MCQ', 'Binary Search requires array to be:',
 '[{"id": 1, "text": "Sorted", "is_correct": true}, {"id": 2, "text": "Unsorted", "is_correct": false}, {"id": 3, "text": "Stack", "is_correct": false}, {"id": 4, "text": "Queue", "is_correct": false}]',
 'Binary search relies on sorted order.', 1, 'APPROVED', NOW(), '3844U9Q3DS'),


-- ==========================================================
-- QUIZ 8: Data Structures: Linked Lists (ID: 8)
-- ==========================================================
('3844U9Q3DS', 61, 'MEDIUM', 'LL', 'MCQ', 'Time complexity to insert at beginning of Linked List?',
 '[{"id": 1, "text": "O(1)", "is_correct": true}, {"id": 2, "text": "O(n)", "is_correct": false}, {"id": 3, "text": "O(log n)", "is_correct": false}, {"id": 4, "text": "O(n^2)", "is_correct": false}]',
 'Just change head pointer.', 1, 'APPROVED', NOW(), '3844U9Q3DS'),

('3844U9Q3DS', 61, 'HARD', 'Cycles', 'MCQ', 'Which algorithm detects cycle in Linked List?',
 '[{"id": 1, "text": "Floyd''s Cycle Detection (Tortoise & Hare)", "is_correct": true}, {"id": 2, "text": "Dijkstra", "is_correct": false}, {"id": 3, "text": "Prim''s", "is_correct": false}, {"id": 4, "text": "Kruskal", "is_correct": false}]',
 'Fast and slow pointers.', 1, 'APPROVED', NOW(), '3844U9Q3DS'),

('3844U9Q3DS', 61, 'EASY', 'Types', 'MCQ', 'Which LL allows traversal in both directions?',
 '[{"id": 1, "text": "Singly LL", "is_correct": false}, {"id": 2, "text": "Doubly LL", "is_correct": true}, {"id": 3, "text": "Circular LL", "is_correct": false}, {"id": 4, "text": "Queue", "is_correct": false}]',
 'DLL has prev and next pointers.', 1, 'APPROVED', NOW(), '3844U9Q3DS'),

('3844U9Q3DS', 61, 'MEDIUM', 'Memory', 'MCQ', 'Does Linked List require contiguous memory?',
 '[{"id": 1, "text": "Yes", "is_correct": false}, {"id": 2, "text": "No", "is_correct": true}, {"id": 3, "text": "Maybe", "is_correct": false}, {"id": 4, "text": "Depends on compiler", "is_correct": false}]',
 'Nodes are scattered in heap.', 1, 'APPROVED', NOW(), '3844U9Q3DS'),

('3844U9Q3DS', 61, 'HARD', 'Traversal', 'MCQ', 'Finding middle of LL in one pass requires?',
 '[{"id": 1, "text": "Two pointers", "is_correct": true}, {"id": 2, "text": "Counter variable", "is_correct": false}, {"id": 3, "text": "Recursion", "is_correct": false}, {"id": 4, "text": "Sorting", "is_correct": false}]',
 'One fast (2x) and one slow (1x).', 1, 'APPROVED', NOW(), '3844U9Q3DS'),


-- ==========================================================
-- QUIZ 9: Quantitative Aptitude (ID: 9)
-- ==========================================================
('3844U9Q3DS', 69, 'EASY', 'Speed', 'MCQ', 'Car covers 100km in 2 hours. Speed?',
 '[{"id": 1, "text": "50 km/hr", "is_correct": true}, {"id": 2, "text": "100 km/hr", "is_correct": false}, {"id": 3, "text": "25 km/hr", "is_correct": false}, {"id": 4, "text": "200 km/hr", "is_correct": false}]',
 'Speed = Distance / Time.', 1, 'APPROVED', NOW(), '3844U9Q3DS'),

('3844U9Q3DS', 69, 'MEDIUM', 'Work', 'MCQ', 'A does work in 10 days, B in 15 days. Together?',
 '[{"id": 1, "text": "5 days", "is_correct": false}, {"id": 2, "text": "6 days", "is_correct": true}, {"id": 3, "text": "8 days", "is_correct": false}, {"id": 4, "text": "12 days", "is_correct": false}]',
 '1/10 + 1/15 = 1/6.', 1, 'APPROVED', NOW(), '3844U9Q3DS'),

('3844U9Q3DS', 69, 'MEDIUM', 'Percentage', 'MCQ', '20% of 500 is?',
 '[{"id": 1, "text": "50", "is_correct": false}, {"id": 2, "text": "100", "is_correct": true}, {"id": 3, "text": "20", "is_correct": false}, {"id": 4, "text": "200", "is_correct": false}]',
 '(20/100) * 500 = 100.', 1, 'APPROVED', NOW(), '3844U9Q3DS'),

('3844U9Q3DS', 69, 'HARD', 'Trains', 'MCQ', 'Train 100m long crosses pole in 10s. Speed?',
 '[{"id": 1, "text": "10 m/s", "is_correct": true}, {"id": 2, "text": "20 m/s", "is_correct": false}, {"id": 3, "text": "100 m/s", "is_correct": false}, {"id": 4, "text": "5 m/s", "is_correct": false}]',
 'Speed = 100m / 10s = 10 m/s.', 1, 'APPROVED', NOW(), '3844U9Q3DS'),

('3844U9Q3DS', 69, 'EASY', 'Numbers', 'MCQ', 'Smallest prime number?',
 '[{"id": 1, "text": "1", "is_correct": false}, {"id": 2, "text": "2", "is_correct": true}, {"id": 3, "text": "3", "is_correct": false}, {"id": 4, "text": "0", "is_correct": false}]',
 '2 is the only even prime.', 1, 'APPROVED', NOW(), '3844U9Q3DS'),


-- ==========================================================
-- QUIZ 10: Logical Reasoning (ID: 10)
-- ==========================================================
('3844U9Q3DS', 69, 'MEDIUM', 'Series', 'MCQ', 'Find next: 2, 4, 8, 16, ?',
 '[{"id": 1, "text": "20", "is_correct": false}, {"id": 2, "text": "24", "is_correct": false}, {"id": 3, "text": "32", "is_correct": true}, {"id": 4, "text": "30", "is_correct": false}]',
 'Doubling previous number.', 1, 'APPROVED', NOW(), '3844U9Q3DS'),

('3844U9Q3DS', 69, 'HARD', 'Relations', 'MCQ', 'A is father of B. B is not son of A. Who is B?',
 '[{"id": 1, "text": "Daughter", "is_correct": true}, {"id": 2, "text": "Son", "is_correct": false}, {"id": 3, "text": "Father", "is_correct": false}, {"id": 4, "text": "Brother", "is_correct": false}]',
 'B is the daughter.', 1, 'APPROVED', NOW(), '3844U9Q3DS'),

('3844U9Q3DS', 69, 'EASY', 'Coding', 'MCQ', 'If BAT = 2120, CAT = ?',
 '[{"id": 1, "text": "3120", "is_correct": true}, {"id": 2, "text": "312", "is_correct": false}, {"id": 3, "text": "320", "is_correct": false}, {"id": 4, "text": "3020", "is_correct": false}]',
 'C=3, A=1, T=20.', 1, 'APPROVED', NOW(), '3844U9Q3DS'),

('3844U9Q3DS', 69, 'MEDIUM', 'Direction', 'MCQ', 'North:South :: East:?',
 '[{"id": 1, "text": "West", "is_correct": true}, {"id": 2, "text": "North-East", "is_correct": false}, {"id": 3, "text": "South-West", "is_correct": false}, {"id": 4, "text": "Up", "is_correct": false}]',
 'Opposites.', 1, 'APPROVED', NOW(), '3844U9Q3DS'),

('3844U9Q3DS', 69, 'HARD', 'Logic', 'MCQ', 'Odd one out: Iron, Copper, Zinc, Plastic',
 '[{"id": 1, "text": "Iron", "is_correct": false}, {"id": 2, "text": "Plastic", "is_correct": true}, {"id": 3, "text": "Copper", "is_correct": false}, {"id": 4, "text": "Zinc", "is_correct": false}]',
 'Plastic is not a metal.', 1, 'APPROVED', NOW(), '3844U9Q3DS');

INSERT INTO course_sections
(
    course_id,
    title,
    description,
    full_video,
    document_url,
    content_text,
    duration_seconds,
    lessons,
    status,
    is_approved,
    approved_at,
    approved_by,
    sort_order
)
VALUES

-- ==========================================================
-- COURSE 1: Java Fullstack Masterclass (ID: 1)
-- ==========================================================
(
    1,
    'Introduction & Environment Setup',
    'Installing Java JDK, IntelliJ IDEA, and setting up the development environment.',
    '{"provider": "YOUTUBE", "url": "https://youtu.be/java-setup", "duration": 600}',
    'https://cdn.example.com/java-setup-guide.pdf',
    'Please download JDK 17 or higher.',
    1200, -- 20 mins
    2,
    'APPROVED', TRUE, NOW(), 'admin',
    1
),
(
    1,
    'Java Core Fundamentals',
    'Variables, Data Types, Control Flow, and OOPs concepts.',
    '{"provider": "VIMEO", "url": "https://vimeo.com/java-core", "duration": 3600}',
    NULL,
    'Focus on Polymorphism and Inheritance in this section.',
    7200, -- 2 hours
    10,
    'APPROVED', TRUE, NOW(), 'admin',
    2
),
(
    1,
    'Spring Boot Framework',
    'Building REST APIs, Dependency Injection, and connecting to Databases.',
    '{"provider": "VIMEO", "url": "https://vimeo.com/spring-boot", "duration": 5400}',
    'https://cdn.example.com/spring-cheatsheet.pdf',
    NULL,
    10800, -- 3 hours
    15,
    'APPROVED', TRUE, NOW(), 'admin',
    3
),
(
    1,
    'Frontend with React',
    'Connecting your Spring Boot backend to a modern React frontend.',
    '{"provider": "YOUTUBE", "url": "https://youtu.be/react-integration", "duration": 4000}',
    NULL,
    'npm install axios is required.',
    5000,
    8,
    'APPROVED', TRUE, NOW(), 'admin',
    4
),

-- ==========================================================
-- COURSE 2: Class 10 Mathematics (ID: 2)
-- ==========================================================
(
    2,
    'Real Numbers',
    'Euclid’s Division Lemma and Fundamental Theorem of Arithmetic.',
    '{"provider": "YOUTUBE", "url": "https://youtu.be/math-real-nums", "duration": 1800}',
    'https://cdn.example.com/math-ch1-notes.pdf',
    'Solve Exercise 1.1 completely.',
    1800,
    5,
    'APPROVED', TRUE, NOW(), 'admin',
    1
),
(
    2,
    'Polynomials',
    'Zeroes of a polynomial and relationship between zeroes and coefficients.',
    '{"provider": "YOUTUBE", "url": "https://youtu.be/math-poly", "duration": 2400}',
    NULL,
    NULL,
    2400,
    6,
    'APPROVED', TRUE, NOW(), 'admin',
    2
),
(
    2,
    'Trigonometry',
    'Introduction to Trigonometric Ratios and Identities.',
    '{"provider": "VIMEO", "url": "https://vimeo.com/math-trig", "duration": 3000}',
    'https://cdn.example.com/trig-formulas.pdf',
    'Memorize the standard angle table.',
    3600,
    8,
    'APPROVED', TRUE, NOW(), 'admin',
    3
),

-- ==========================================================
-- COURSE 3: DSA for Interviews (ID: 3)
-- ==========================================================
(
    3,
    'Time & Space Complexity',
    'Understanding Big-O notation, Best case, Worst case, and Average case analysis.',
    '{"provider": "YOUTUBE", "url": "https://youtu.be/dsa-complexity", "duration": 1500}',
    'https://cdn.example.com/big-o-chart.pdf',
    'Crucial for interview discussions.',
    1500,
    3,
    'APPROVED', TRUE, NOW(), 'admin',
    1
),
(
    3,
    'Arrays & Strings Mastery',
    'Sliding Window, Two Pointers, and Kadane’s Algorithm.',
    '{"provider": "VIMEO", "url": "https://vimeo.com/dsa-arrays", "duration": 4500}',
    NULL,
    'Solve Top 50 Array questions on LeetCode.',
    5000,
    12,
    'APPROVED', TRUE, NOW(), 'admin',
    2
),
(
    3,
    'Linked Lists & Stacks',
    'Cycle detection, reversing lists, and stack implementation.',
    '{"provider": "VIMEO", "url": "https://vimeo.com/dsa-ll", "duration": 3200}',
    NULL,
    NULL,
    3200,
    8,
    'APPROVED', TRUE, NOW(), 'admin',
    3
),
(
    3,
    'Trees & Graphs',
    'BFS, DFS, Traversals, and Shortest Path algorithms.',
    '{"provider": "YOUTUBE", "url": "https://youtu.be/dsa-graph", "duration": 6000}',
    'https://cdn.example.com/graph-algos.pdf',
    'Dijkstra and Prim algorithms are high priority.',
    7200,
    15,
    'APPROVED', TRUE, NOW(), 'admin',
    4
);


INSERT INTO course_lessons
(
    section_id,
    course_id,
    title,
    content_type,
    full_video,
    document_url,
    content_text,
    duration_seconds,
    status,
    approved_at,
    approved_by,
    is_preview,
    sort_order
)
VALUES

-- ==========================================================
-- COURSE 1: Java Fullstack (Sections 1-4)
-- ==========================================================

-- Section 1: Intro & Setup
(1, 1, 'Welcome to the Course', 'VIDEO', '{"provider": "YOUTUBE", "url": "https://youtu.be/intro-java"}', NULL, NULL, 300, 'APPROVED', NOW(), 'admin', TRUE, 1),
(1, 1, 'Installing JDK & IntelliJ', 'VIDEO', '{"provider": "YOUTUBE", "url": "https://youtu.be/install-jdk"}', NULL, NULL, 900, 'APPROVED', NOW(), 'admin', TRUE, 2),
(1, 1, 'Installation Guide (Windows/Mac)', 'DOCUMENT', NULL, 'https://cdn.example.com/docs/install-guide.pdf', 'Follow these steps carefully.', 0, 'APPROVED', NOW(), 'admin', FALSE, 3),

-- Section 2: Java Core Fundamentals
(2, 1, 'Variables & Data Types', 'VIDEO', '{"provider": "VIMEO", "url": "https://vimeo.com/java-vars"}', NULL, NULL, 1200, 'APPROVED', NOW(), 'admin', FALSE, 1),
(2, 1, 'Control Flow: If-Else & Loops', 'VIDEO', '{"provider": "VIMEO", "url": "https://vimeo.com/java-loops"}', NULL, NULL, 1500, 'APPROVED', NOW(), 'admin', FALSE, 2),
(2, 1, 'OOPs: Classes & Objects', 'VIDEO', '{"provider": "VIMEO", "url": "https://vimeo.com/java-oop1"}', NULL, NULL, 1800, 'APPROVED', NOW(), 'admin', FALSE, 3),

-- Section 3: Spring Boot Framework
(3, 1, 'What is Spring Boot?', 'VIDEO', '{"provider": "YOUTUBE", "url": "https://youtu.be/what-is-spring"}', NULL, NULL, 1000, 'APPROVED', NOW(), 'admin', TRUE, 1),
(3, 1, 'Building Your First REST API', 'VIDEO', '{"provider": "YOUTUBE", "url": "https://youtu.be/first-api"}', NULL, NULL, 2400, 'APPROVED', NOW(), 'admin', FALSE, 2),
(3, 1, 'Dependency Injection Explained', 'VIDEO', '{"provider": "YOUTUBE", "url": "https://youtu.be/di-pattern"}', NULL, NULL, 2000, 'APPROVED', NOW(), 'admin', FALSE, 3),

-- Section 4: Frontend with React
(4, 1, 'React: Components & Props', 'VIDEO', '{"provider": "VIMEO", "url": "https://vimeo.com/react-props"}', NULL, NULL, 1600, 'APPROVED', NOW(), 'admin', FALSE, 1),
(4, 1, 'Connecting React to Spring Boot', 'VIDEO', '{"provider": "VIMEO", "url": "https://vimeo.com/connect-api"}', NULL, NULL, 2100, 'APPROVED', NOW(), 'admin', FALSE, 2),

-- ==========================================================
-- COURSE 2: Class 10 Math (Sections 5-7)
-- ==========================================================

-- Section 5: Real Numbers
(5, 2, 'Euclid’s Division Lemma', 'VIDEO', '{"provider": "YOUTUBE", "url": "https://youtu.be/euclid"}', NULL, NULL, 900, 'APPROVED', NOW(), 'admin', TRUE, 1),
(5, 2, 'Fundamental Theorem of Arithmetic', 'VIDEO', '{"provider": "YOUTUBE", "url": "https://youtu.be/arithmetic-theorem"}', NULL, NULL, 850, 'APPROVED', NOW(), 'admin', FALSE, 2),
(5, 2, 'Exercise 1.1 Solution PDF', 'DOCUMENT', NULL, 'https://cdn.example.com/docs/ex-1.1.pdf', NULL, 0, 'APPROVED', NOW(), 'admin', FALSE, 3),

-- Section 6: Polynomials
(6, 2, 'Geometrical Meaning of Zeroes', 'VIDEO', '{"provider": "VIMEO", "url": "https://vimeo.com/poly-geo"}', NULL, NULL, 1100, 'APPROVED', NOW(), 'admin', FALSE, 1),
(6, 2, 'Relationship between Zeroes & Coefficients', 'VIDEO', '{"provider": "VIMEO", "url": "https://vimeo.com/poly-coeff"}', NULL, NULL, 1300, 'APPROVED', NOW(), 'admin', FALSE, 2),

-- Section 7: Trigonometry
(7, 2, 'Introduction to Trig Ratios', 'VIDEO', '{"provider": "YOUTUBE", "url": "https://youtu.be/trig-intro"}', NULL, NULL, 1500, 'APPROVED', NOW(), 'admin', TRUE, 1),
(7, 2, 'Trigonometric Table Trick', 'VIDEO', '{"provider": "YOUTUBE", "url": "https://youtu.be/trig-table"}', NULL, NULL, 600, 'APPROVED', NOW(), 'admin', FALSE, 2),
(7, 2, 'Trigonometry Quiz 1', 'QUIZ', NULL, NULL, '{"quiz_id": 5}', 900, 'APPROVED', NOW(), 'admin', FALSE, 3),

-- ==========================================================
-- COURSE 3: DSA for Interviews (Sections 8-11)
-- ==========================================================

-- Section 8: Time & Space Complexity
(8, 3, 'Big-O Notation Explained', 'VIDEO', '{"provider": "YOUTUBE", "url": "https://youtu.be/big-o"}', NULL, NULL, 1200, 'APPROVED', NOW(), 'admin', TRUE, 1),
(8, 3, 'Best, Average & Worst Case', 'VIDEO', '{"provider": "YOUTUBE", "url": "https://youtu.be/cases"}', NULL, NULL, 1000, 'APPROVED', NOW(), 'admin', FALSE, 2),

-- Section 9: Arrays & Strings
(9, 3, 'Sliding Window Technique', 'VIDEO', '{"provider": "VIMEO", "url": "https://vimeo.com/sliding-window"}', NULL, NULL, 1800, 'APPROVED', NOW(), 'admin', FALSE, 1),
(9, 3, 'Two Pointer Approach', 'VIDEO', '{"provider": "VIMEO", "url": "https://vimeo.com/two-pointer"}', NULL, NULL, 1600, 'APPROVED', NOW(), 'admin', FALSE, 2),
(9, 3, 'Top 50 Array Questions Sheet', 'DOCUMENT', NULL, 'https://cdn.example.com/docs/array-sheet.pdf', NULL, 0, 'APPROVED', NOW(), 'admin', FALSE, 3),

-- Section 10: Linked Lists
(10, 3, 'Reversing a Linked List', 'VIDEO', '{"provider": "YOUTUBE", "url": "https://youtu.be/reverse-ll"}', NULL, NULL, 1400, 'APPROVED', NOW(), 'admin', FALSE, 1),
(10, 3, 'Detecting a Cycle (Floyd’s Algo)', 'VIDEO', '{"provider": "YOUTUBE", "url": "https://youtu.be/detect-cycle"}', NULL, NULL, 1300, 'APPROVED', NOW(), 'admin', FALSE, 2),

-- Section 11: Trees & Graphs
(11, 3, 'BFS vs DFS Traversal', 'VIDEO', '{"provider": "VIMEO", "url": "https://vimeo.com/bfs-dfs"}', NULL, NULL, 2000, 'APPROVED', NOW(), 'admin', FALSE, 1),
(11, 3, 'Lowest Common Ancestor', 'VIDEO', '{"provider": "VIMEO", "url": "https://vimeo.com/lca-tree"}', NULL, NULL, 1800, 'APPROVED', NOW(), 'admin', FALSE, 2);