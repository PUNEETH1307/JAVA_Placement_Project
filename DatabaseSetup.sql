-- ============================================================
--  Smart Placement & Internship Management System
--  Database Setup Script - Run this in MySQL Workbench or CLI
--  Command: mysql -u root -p < DatabaseSetup.sql
-- ============================================================

-- Step 1: Create and use the database
CREATE DATABASE IF NOT EXISTS placement_db;
USE placement_db;

-- Step 2: Students Table
DROP TABLE IF EXISTS applications;
DROP TABLE IF EXISTS students;
DROP TABLE IF EXISTS internships;

CREATE TABLE students (
    student_id   INT AUTO_INCREMENT PRIMARY KEY,
    name         VARCHAR(100)   NOT NULL,
    email        VARCHAR(100)   UNIQUE NOT NULL,
    phone        VARCHAR(15)    NOT NULL,
    department   VARCHAR(50)    NOT NULL,
    cgpa         DECIMAL(4, 2)  NOT NULL DEFAULT 0.00,
    skills       TEXT,
    resume_link  VARCHAR(255),
    status       ENUM('Active', 'Placed', 'Inactive') DEFAULT 'Active',
    created_at   TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Step 3: Internships Table
CREATE TABLE internships (
    internship_id  INT AUTO_INCREMENT PRIMARY KEY,
    company_name   VARCHAR(100) NOT NULL,
    role           VARCHAR(100) NOT NULL,
    location       VARCHAR(100),
    required_skills TEXT,
    stipend        DECIMAL(10, 2) DEFAULT 0.00,
    duration       VARCHAR(50),
    apply_deadline VARCHAR(20),
    description    TEXT,
    openings       INT DEFAULT 1,
    status         ENUM('Open', 'Closed') DEFAULT 'Open',
    posted_at      TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Step 4: Applications Table (links students and internships)
CREATE TABLE applications (
    application_id     INT AUTO_INCREMENT PRIMARY KEY,
    student_id         INT NOT NULL,
    internship_id      INT NOT NULL,
    applied_date       DATE,
    application_status ENUM('Pending', 'Shortlisted', 'Selected', 'Rejected') DEFAULT 'Pending',
    remarks            TEXT,
    FOREIGN KEY (student_id)    REFERENCES students(student_id)    ON DELETE CASCADE,
    FOREIGN KEY (internship_id) REFERENCES internships(internship_id) ON DELETE CASCADE,
    UNIQUE KEY unique_application (student_id, internship_id)
);

-- Step 5: Sample Data for testing

-- Sample Students
INSERT INTO students (name, email, phone, department, cgpa, skills, resume_link, status) VALUES
('Puneeth Kumar',   'puneeth@vvce.ac.in',  '9876543210', 'CSE', 9.2, 'Python, Machine Learning, OpenCV',    'https://resume.link/puneeth',  'Active'),
('Priya Sharma',    'priya@vvce.ac.in',    '9876543211', 'ISE', 8.7, 'Java, Spring Boot, MySQL',            'https://resume.link/priya',    'Active'),
('Rahul Nair',      'rahul@vvce.ac.in',    '9876543212', 'ECE', 7.9, 'Embedded Systems, Arduino, C',        'https://resume.link/rahul',    'Active'),
('Ananya Bhat',     'ananya@vvce.ac.in',   '9876543213', 'CSE', 9.5, 'Deep Learning, TensorFlow, Python',   'https://resume.link/ananya',   'Active'),
('Kiran Raj',       'kiran@vvce.ac.in',    '9876543214', 'ME',  7.2, 'AutoCAD, SolidWorks, ANSYS',          'https://resume.link/kiran',    'Active'),
('Divya Menon',     'divya@vvce.ac.in',    '9876543215', 'ISE', 8.3, 'React, Node.js, MongoDB',             'https://resume.link/divya',    'Placed'),
('Suresh Kumar',    'suresh@vvce.ac.in',   '9876543216', 'CSE', 8.0, 'Android, Kotlin, Firebase',           'https://resume.link/suresh',   'Active');

-- Sample Internships
INSERT INTO internships (company_name, role, location, required_skills, stipend, duration, apply_deadline, description, openings, status) VALUES
('Infosys',         'Software Developer Intern',    'Bengaluru',  'Java, Spring Boot, SQL',       15000, '6 months', '2026-06-30', 'Work on enterprise software solutions.', 5, 'Open'),
('TCS',             'Data Science Intern',          'Chennai',    'Python, ML, Data Analysis',    12000, '3 months', '2026-05-31', 'Analyze large datasets and build models.', 3, 'Open'),
('Wipro',           'Frontend Intern',              'Pune',       'React, JavaScript, CSS',       10000, '4 months', '2026-07-15', 'Build responsive web interfaces.', 4, 'Open'),
('ISRO',            'Embedded Systems Intern',      'Bengaluru',  'C, Embedded, RTOS',            8000,  '2 months', '2026-06-01', 'Work on satellite subsystems.', 2, 'Open'),
('Google',          'ML Research Intern',           'Hyderabad',  'Python, TensorFlow, Research', 50000, '3 months', '2026-05-20', 'Work on cutting-edge ML research.', 2, 'Open'),
('Duality AI',      'Computer Vision Intern',       'Remote',     'Python, OpenCV, Deep Learning',25000, '3 months', '2026-06-15', 'Build CV pipelines on synthetic data.', 3, 'Open'),
('Amazon',          'Backend Engineer Intern',      'Bengaluru',  'Java, AWS, Distributed Systems',40000, '6 months', '2026-07-01', 'Work on AWS microservices.', 4, 'Open');

-- Sample Applications
INSERT INTO applications (student_id, internship_id, applied_date, application_status, remarks) VALUES
(1, 6, '2026-04-10', 'Shortlisted', 'Strong CV pipeline experience'),
(2, 1, '2026-04-12', 'Selected',    'Excellent Java skills'),
(3, 4, '2026-04-15', 'Pending',     ''),
(4, 5, '2026-04-16', 'Shortlisted', 'Impressive DL projects'),
(5, 3, '2026-04-18', 'Rejected',    'Skills mismatch'),
(6, 7, '2026-04-19', 'Selected',    'Great React portfolio'),
(1, 2, '2026-04-20', 'Pending',     '');

-- Verify
SELECT 'Students' AS Table_Name, COUNT(*) AS Count FROM students
UNION ALL
SELECT 'Internships', COUNT(*) FROM internships
UNION ALL
SELECT 'Applications', COUNT(*) FROM applications;

-- ============================================================
--  Setup complete! Now run the Java project from Eclipse.
-- ============================================================
