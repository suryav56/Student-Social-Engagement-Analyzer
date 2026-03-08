INSERT INTO students (name, email, password_hash, role, created_at)
SELECT 'Admin User', 'admin@ssa.local', 'admin123', 'ADMIN', NOW()
WHERE NOT EXISTS (SELECT 1 FROM students WHERE email = 'admin@ssa.local');

INSERT INTO students (name, email, password_hash, role, created_at)
SELECT 'Instructor User', 'instructor@ssa.local', 'instructor123', 'INSTRUCTOR', NOW()
WHERE NOT EXISTS (SELECT 1 FROM students WHERE email = 'instructor@ssa.local');

INSERT INTO students (name, email, password_hash, role, created_at)
SELECT 'Student One', 'student1@ssa.local', 'student123', 'STUDENT', NOW()
WHERE NOT EXISTS (SELECT 1 FROM students WHERE email = 'student1@ssa.local');

INSERT INTO students (name, email, password_hash, role, created_at)
SELECT 'Student Two', 'student2@ssa.local', 'student123', 'STUDENT', NOW()
WHERE NOT EXISTS (SELECT 1 FROM students WHERE email = 'student2@ssa.local');

INSERT INTO problems (title, difficulty, created_at)
SELECT 'Two Sum', 'EASY', NOW()
WHERE NOT EXISTS (SELECT 1 FROM problems WHERE title = 'Two Sum');

INSERT INTO problems (title, difficulty, created_at)
SELECT 'Longest Substring Without Repeating Characters', 'MEDIUM', NOW()
WHERE NOT EXISTS (SELECT 1 FROM problems WHERE title = 'Longest Substring Without Repeating Characters');

INSERT INTO problems (title, difficulty, created_at)
SELECT 'Median of Two Sorted Arrays', 'HARD', NOW()
WHERE NOT EXISTS (SELECT 1 FROM problems WHERE title = 'Median of Two Sorted Arrays');

INSERT INTO contests (name, contest_date)
SELECT 'Weekly Contest 1', CURDATE()
WHERE NOT EXISTS (SELECT 1 FROM contests WHERE name = 'Weekly Contest 1');
