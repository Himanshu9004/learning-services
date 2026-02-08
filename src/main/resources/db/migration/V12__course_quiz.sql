-- Add quiz_id column to courses table
ALTER TABLE courses
ADD COLUMN quiz_id INT;

-- Add foreign key constraint for quiz_id in courses table
ALTER TABLE courses
ADD CONSTRAINT fk_courses_quiz FOREIGN KEY (quiz_id) REFERENCES quizzes(id) ON DELETE CASCADE;

-- Add quiz_id column to course_sections table
ALTER TABLE course_sections
ADD COLUMN quiz_id INT;

-- Add foreign key constraint for quiz_id in course_sections table
ALTER TABLE course_sections
ADD CONSTRAINT fk_course_sections_quiz FOREIGN KEY (quiz_id) REFERENCES quizzes(id) ON DELETE CASCADE;

-- Add quiz_id column to course_lessons table
ALTER TABLE course_lessons
ADD COLUMN quiz_id INT;

-- Add foreign key constraint for quiz_id in course_lessons table
ALTER TABLE course_lessons
ADD CONSTRAINT fk_course_lessons_quiz FOREIGN KEY (quiz_id) REFERENCES quizzes(id) ON DELETE CASCADE;
