-- 1. Insert Departments
INSERT INTO Department (name, capacity)
VALUES
    ('Accounts', 10),
    ('Human Resources', 15),
    ('Engineering', 50);


-- 2. Insert Roles
INSERT INTO Role (role_name)
VALUES
    ('ADMIN'),
    ('NORMAL_USER');


-- 3. Insert Employees
INSERT INTO Employee
    (first_name, last_name, email, title, department_id, role_id)
VALUES
    ('Amit', 'Sharma', 'jigya.taneja@gmail.com',
     'Accounts Executive',
     (SELECT department_id FROM Department WHERE name = 'Accounts'),
     (SELECT role_id FROM Role WHERE role_name = 'NORMAL_USER')),

    ('Priya', 'Verma', 'priya.verma@example.com',
     'HR Manager',
     (SELECT department_id FROM Department WHERE name = 'Human Resources'),
     (SELECT role_id FROM Role WHERE role_name = 'NORMAL_USER')),

    ('Rahul', 'Mehta', 'rahul.mehta@example.com',
     'Software Engineer',
     (SELECT department_id FROM Department WHERE name = 'Engineering'),
     (SELECT role_id FROM Role WHERE role_name = 'NORMAL_USER')),

    ('Salary', 'Admin', 'salary.admin.demo@gmail.com',
     'System Administrator',
     (SELECT department_id FROM Department WHERE name = 'Engineering'),
     (SELECT role_id FROM Role WHERE role_name = 'ADMIN')),

    ('Neha', 'Kapoor', 'neha.kapoor@example.com',
     'HR Executive',
     (SELECT department_id FROM Department WHERE name = 'Human Resources'),
     (SELECT role_id FROM Role WHERE role_name = 'NORMAL_USER')),

    ('Arjun', 'Malhotra', 'arjun.malhotra@example.com',
     'Software Developer',
     (SELECT department_id FROM Department WHERE name = 'Engineering'),
     (SELECT role_id FROM Role WHERE role_name = 'NORMAL_USER')),

    ('Sneha', 'Iyer', 'sneha.iyer@example.com',
     'Software Engineer',
     (SELECT department_id FROM Department WHERE name = 'Engineering'),
     (SELECT role_id FROM Role WHERE role_name = 'NORMAL_USER'));


-- 4. Insert Salary Details
INSERT INTO Salary_Details
    (employee_id, basic_salary, allowances, deductions, last_updated)
SELECT
    e.employee_id,
    s.basic_salary,
    s.allowances,
    s.deductions,
    CURRENT_DATE
FROM Employee e
JOIN (
    VALUES
        ('jigya.taneja@gmail.com', 50000, 10005, 5000),
        ('priya.verma@example.com', 45500, 10006, 3000),
        ('rahul.mehta@example.com', 60200, 12007, 6000),
        ('neha.kapoor@example.com', 40000, 8000, 3000),
        ('arjun.malhotra@example.com', 55000, 10000, 5000),
        ('sneha.iyer@example.com', 48000, 9000, 4000)
) AS s(email, basic_salary, allowances, deductions)
ON e.email = s.email;