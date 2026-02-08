INSERT INTO banner_config
(title, subtitle, cta_text, description, cta_href, image_url, bg_style, device_type, is_active, start_time, end_time)
VALUES
-- 1. One-to-One Enrollment
(
    'Personalized 1-on-1 Mentorship',
    'Accelerate your learning with dedicated expert guidance.',
    'Book Free Session',
    'Experience tailored learning paths designed just for you.',
    '/mentorship/one-to-one',
    'https://images.unsplash.com/photo-1544531586-fde5298cdd40?q=80&w=1600&auto=format&fit=crop',
    'from-blue-600 to-cyan-500',
    'ALL',
    TRUE,
    NOW(),
    DATE_ADD(NOW(), INTERVAL 30 DAY)
),

-- 2. Batch Enrollment
(
    'Join Our Live Batches',
    'Interactive classes with peer learning and real-time doubts.',
    'Enroll Now',
    'Master concepts together in our collaborative batch sessions.',
    '/batches/enrollment',
    'https://images.unsplash.com/photo-1524178232363-1fb2b075b655?q=80&w=1600&auto=format&fit=crop',
    'from-violet-600 to-indigo-600',
    'ALL',
    TRUE,
    NOW(),
    DATE_ADD(NOW(), INTERVAL 30 DAY)
),

-- 3. New Upcoming Batch
(
    'New Batches Starting Soon!',
    'Registration closing in 48 hours. Secure your seat today.',
    'View Schedule',
    'Fresh batches for Java, Python, and Data Science starting next week.',
    '/batches/upcoming',
    'https://images.unsplash.com/photo-1506784983877-45594efa4cbe?q=80&w=1600&auto=format&fit=crop',
    'from-orange-500 to-red-500',
    'ALL',
    TRUE,
    NOW(),
    DATE_ADD(NOW(), INTERVAL 7 DAY)
),

-- 4. Popular Courses
(
    'Trending & Popular Courses',
    'Explore the top-rated skills learners are mastering this month.',
    'Explore Top 10',
    'From AI Agents to Full Stack Development, find what is hot in the market.',
    '/courses/popular',
    'https://images.unsplash.com/photo-1498050108023-c5249f4df085?q=80&w=1600&auto=format&fit=crop',
    'from-emerald-500 to-teal-500',
    'ALL',
    TRUE,
    NOW(),
    DATE_ADD(NOW(), INTERVAL 30 DAY)
);