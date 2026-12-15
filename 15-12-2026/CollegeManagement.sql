CREATE DATABASE college_db;
USE college_db;

CREATE TABLE students (
    student_id INT PRIMARY KEY AUTO_INCREMENT,
    student_name VARCHAR(100) NOT NULL,
    email VARCHAR(100) NOT NULL,
    city VARCHAR(50) NOT NULL
);

CREATE TABLE departments (
    department_id INT PRIMARY KEY AUTO_INCREMENT,
    department_name VARCHAR(100) NOT NULL,
    hod_name VARCHAR(100) NOT NULL
);

CREATE TABLE courses (
    course_id INT PRIMARY KEY AUTO_INCREMENT,
    department_id INT NOT NULL,
    course_name VARCHAR(100) NOT NULL,
    credits INT NOT NULL,
    FOREIGN KEY (department_id) REFERENCES departments(department_id)
);

CREATE TABLE enrollments (
    enrollment_id INT PRIMARY KEY AUTO_INCREMENT,
    student_id INT NOT NULL,
    course_id INT NOT NULL,
    enrollment_date DATE NOT NULL,
    status VARCHAR(30) NOT NULL,
    FOREIGN KEY (student_id) REFERENCES students(student_id),
    FOREIGN KEY (course_id) REFERENCES courses(course_id)
);

CREATE TABLE fees (
    fee_id INT PRIMARY KEY AUTO_INCREMENT,
    student_id INT NOT NULL UNIQUE,
    amount DECIMAL(10,2) NOT NULL,
    payment_status VARCHAR(30) NOT NULL,
    FOREIGN KEY (student_id) REFERENCES students(student_id)
);

INSERT INTO students (student_name, email, city)
VALUES
('Ravi', 'ravi@example.com', 'Vijayawada'),
('Kiran', 'kiran@example.com', 'Guntur'),
('Anjali', 'anjali@example.com', 'Hyderabad'),
('Sai', 'sai@example.com', 'Chennai');

INSERT INTO departments (department_name, hod_name)
VALUES
('Computer Science', 'Dr. Rao'),
('Electronics', 'Dr. Prasad'),
('Mechanical', 'Dr. Reddy');

INSERT INTO courses (department_id, course_name, credits)
VALUES
(1, 'Java Programming', 4),
(1, 'DBMS', 3),
(2, 'Digital Circuits', 3),
(3, 'Engineering Mechanics', 4);

INSERT INTO enrollments
(student_id, course_id, enrollment_date, status)
VALUES
(1, 1, '2026-12-10', 'Active'),
(1, 2, '2026-12-10', 'Active'),
(2, 2, '2026-12-11', 'Completed'),
(3, 3, '2026-12-12', 'Active'),
(4, 4, '2026-12-12', 'Active');

INSERT INTO fees (student_id, amount, payment_status)
VALUES
(1, 45000, 'Paid'),
(2, 50000, 'Pending'),
(3, 48000, 'Paid'),
(4, 42000, 'Pending');

SELECT * FROM students;
SELECT * FROM departments;
SELECT * FROM courses;
SELECT * FROM enrollments;
SELECT * FROM fees;

-- Student course details
SELECT s.student_name, c.course_name,
       e.enrollment_date, e.status
FROM students s
JOIN enrollments e ON s.student_id = e.student_id
JOIN courses c ON e.course_id = c.course_id;

-- Student fee details
SELECT s.student_name, f.amount, f.payment_status
FROM students s
JOIN fees f ON s.student_id = f.student_id;
