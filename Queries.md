-- =====================================================
-- School Management System - Database Queries
-- =====================================================

-- =====================================================
-- 1. USERS TABLE QUERIES
-- =====================================================

-- Create sample users
INSERT INTO users (username, password) VALUES
('admin', '$2a$10$encrypted_password_hash'),
('john_student', '$2a$10$encrypted_password_hash'),
('jane_teacher', '$2a$10$encrypted_password_hash'),
('alice_student', '$2a$10$encrypted_password_hash'),
('bob_teacher', '$2a$10$encrypted_password_hash');

-- Select all users
SELECT * FROM users;

-- Find user by username
SELECT * FROM users WHERE username = 'john_student';

-- Count users by role (requires join with user_roles)
SELECT COUNT(*) as total_users FROM users;

-- Update user password
UPDATE users SET password = '$2a$10$new_encrypted_password' WHERE username = 'john_student';

-- Delete user
DELETE FROM users WHERE username = 'old_user';

-- =====================================================
-- 2. USER_ROLES TABLE QUERIES (ElementCollection)
-- =====================================================

-- Insert user roles
INSERT INTO user_roles (user_id, roles) VALUES
(1, 'ROLE_ADMIN'),
(2, 'ROLE_STUDENT'),
(3, 'ROLE_TEACHER'),
(4, 'ROLE_STUDENT'),
(5, 'ROLE_TEACHER');

-- Select all user roles
SELECT * FROM user_roles;

-- Find users with specific role
SELECT u.* FROM users u
JOIN user_roles ur ON u.id = ur.user_id
WHERE ur.roles = 'ROLE_STUDENT';

-- Count users by role
SELECT ur.roles, COUNT(*) as count
FROM user_roles ur
GROUP BY ur.roles;

-- Find user roles by username
SELECT ur.roles FROM users u
JOIN user_roles ur ON u.id = ur.user_id
WHERE u.username = 'john_student';

-- =====================================================
-- 3. STUDENTS TABLE QUERIES
-- =====================================================

-- Insert sample students
INSERT INTO students (first_name, last_name, email, grade, user_account_id) VALUES
('John', 'Doe', 'john.doe@school.com', '10th', 2),
('Alice', 'Johnson', 'alice.johnson@school.com', '9th', 4),
('Mike', 'Wilson', 'mike.wilson@school.com', '11th', NULL),
('Sarah', 'Brown', 'sarah.brown@school.com', '10th', NULL),
('David', 'Davis', 'david.davis@school.com', '12th', NULL);

-- Select all students
SELECT * FROM students;

-- Select students with user accounts
SELECT s.*, u.username
FROM students s
LEFT JOIN users u ON s.user_account_id = u.id;

-- Find student by email
SELECT * FROM students WHERE email = 'john.doe@school.com';

-- Find students by grade
SELECT * FROM students WHERE grade = '10th';

-- Count students by grade
SELECT grade, COUNT(*) as student_count
FROM students
GROUP BY grade
ORDER BY grade;

-- Update student information
UPDATE students
SET first_name = 'Johnny', grade = '11th'
WHERE email = 'john.doe@school.com';

-- Delete student
DELETE FROM students WHERE id = 1;

-- Find students without user accounts
SELECT * FROM students WHERE user_account_id IS NULL;

-- =====================================================
-- 4. TEACHERS TABLE QUERIES
-- =====================================================

-- Insert sample teachers
INSERT INTO teachers (name, subject) VALUES
('Dr. Jane Smith', 'Mathematics'),
('Prof. Bob Johnson', 'Physics'),
('Ms. Carol White', 'English Literature'),
('Mr. David Brown', 'Chemistry'),
('Dr. Emily Davis', 'Biology');

-- Select all teachers
SELECT * FROM teachers;

-- Find teacher by subject
SELECT * FROM teachers WHERE subject = 'Mathematics';

-- Find teachers by name pattern
SELECT * FROM teachers WHERE name LIKE '%Dr.%';

-- Count teachers by subject
SELECT subject, COUNT(*) as teacher_count
FROM teachers
GROUP BY subject
ORDER BY subject;

-- Update teacher information
UPDATE teachers
SET name = 'Dr. Jane Johnson', subject = 'Advanced Mathematics'
WHERE id = 1;

-- Delete teacher
DELETE FROM teachers WHERE id = 1;

-- Find all unique subjects
SELECT DISTINCT subject FROM teachers ORDER BY subject;

-- =====================================================
-- 5. COMPLEX QUERIES (JOINS & ANALYTICS)
-- =====================================================

-- Get complete student information with user account
SELECT
s.id,
s.first_name,
s.last_name,
s.email,
s.grade,
u.username,
STRING_AGG(ur.roles, ', ') as roles
FROM students s
LEFT JOIN users u ON s.user_account_id = u.id
LEFT JOIN user_roles ur ON u.id = ur.user_id
GROUP BY s.id, s.first_name, s.last_name, s.email, s.grade, u.username;

-- Count total entities in system
SELECT
(SELECT COUNT(*) FROM users) as total_users,
(SELECT COUNT(*) FROM students) as total_students,
(SELECT COUNT(*) FROM teachers) as total_teachers;

-- Find students and teachers with accounts
SELECT 'Student' as type, s.first_name || ' ' || s.last_name as name, u.username
FROM students s
JOIN users u ON s.user_account_id = u.id
UNION ALL
SELECT 'Teacher' as type, t.name, NULL as username
FROM teachers t;

-- Grade distribution analysis
SELECT
grade,
COUNT(*) as student_count,
ROUND(COUNT(*) * 100.0 / (SELECT COUNT(*) FROM students), 2) as percentage
FROM students
GROUP BY grade
ORDER BY grade;

-- =====================================================
-- 6. ADMINISTRATIVE QUERIES
-- =====================================================

-- Check table sizes
SELECT
'users' as table_name, COUNT(*) as record_count FROM users
UNION ALL
SELECT 'students', COUNT(*) FROM students
UNION ALL
SELECT 'teachers', COUNT(*) FROM teachers
UNION ALL
SELECT 'user_roles', COUNT(*) FROM user_roles;

-- Find orphaned records
SELECT 'Students without users' as issue, COUNT(*) as count
FROM students WHERE user_account_id IS NULL
UNION ALL
SELECT 'Users without roles', COUNT(*)
FROM users u
LEFT JOIN user_roles ur ON u.id = ur.user_id
WHERE ur.user_id IS NULL;

-- Data integrity checks
SELECT
s.id as student_id,
s.email,
s.user_account_id,
CASE
WHEN u.id IS NULL THEN 'Missing User Account'
ELSE 'OK'
END as status
FROM students s
LEFT JOIN users u ON s.user_account_id = u.id
WHERE s.user_account_id IS NOT NULL;

-- =====================================================
-- 7. CLEANUP QUERIES
-- =====================================================

-- Delete all test data
DELETE FROM user_roles;
DELETE FROM students;
DELETE FROM teachers;
DELETE FROM users;

-- Reset sequences (PostgreSQL)
ALTER SEQUENCE users_id_seq RESTART WITH 1;
ALTER SEQUENCE students_id_seq RESTART WITH 1;
ALTER SEQUENCE teachers_id_seq RESTART WITH 1;

-- =====================================================
-- 8. PERFORMANCE QUERIES
-- =====================================================

-- Create indexes for better performance
CREATE INDEX idx_users_username ON users(username);
CREATE INDEX idx_students_email ON students(email);
CREATE INDEX idx_students_grade ON students(grade);
CREATE INDEX idx_teachers_subject ON teachers(subject);
CREATE INDEX idx_user_roles_user_id ON user_roles(user_id);

-- Query execution plans (PostgreSQL)
EXPLAIN ANALYZE SELECT * FROM students WHERE grade = '10th';
EXPLAIN ANALYZE SELECT * FROM users WHERE username = 'john_student';

-- =====================================================
-- 9. BACKUP & RESTORE QUERIES
-- =====================================================

-- Export data (PostgreSQL command line)
-- pg_dump -h localhost -U postgres -d school_management > backup.sql

-- Import data (PostgreSQL command line)  
-- psql -h localhost -U postgres -d school_management < backup.sql

-- =====================================================
-- 10. SAMPLE DATA FOR TESTING
-- =====================================================

-- Complete test dataset
INSERT INTO users (username, password) VALUES
('test_student', '$2a$10$test_hash'),
('test_teacher', '$2a$10$test_hash');

INSERT INTO user_roles (user_id, roles) VALUES
((SELECT id FROM users WHERE username = 'test_student'), 'ROLE_STUDENT'),
((SELECT id FROM users WHERE username = 'test_teacher'), 'ROLE_TEACHER');

INSERT INTO students (first_name, last_name, email, grade, user_account_id) VALUES
('Test', 'Student', 'test.student@school.com', '10th',
(SELECT id FROM users WHERE username = 'test_student'));

INSERT INTO teachers (name, subject) VALUES
('Test Teacher', 'Test Subject');