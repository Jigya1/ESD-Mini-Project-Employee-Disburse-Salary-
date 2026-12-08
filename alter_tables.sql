-- 1. Add foreign key to Employee
ALTER TABLE Employee
ADD CONSTRAINT fk_employee_department
FOREIGN KEY (department_id)
REFERENCES Department(department_id);

ALTER TABLE Employee
ADD CONSTRAINT fk_employee_role
FOREIGN KEY (role_id)
REFERENCES Role(role_id);

-- 2. Add foreign key to Salary_Details
ALTER TABLE Salary_Details
ADD CONSTRAINT fk_salary_details_employee
FOREIGN KEY (employee_id)
REFERENCES Employee(employee_id);


-- 3. Add foreign key to Employee_Salary
ALTER TABLE Employee_Salary
ADD CONSTRAINT fk_employee_salary_employee
FOREIGN KEY (employee_id)
REFERENCES Employee(employee_id);

-- 4. Prevent duplicate monthly salary payments
ALTER TABLE Employee_Salary
ADD CONSTRAINT uq_employee_payment_month
UNIQUE (employee_id, payment_month);


-- 5. Prevent negative salary values
ALTER TABLE Salary_Details
ADD CONSTRAINT chk_basic_salary
CHECK (basic_salary >= 0);

ALTER TABLE Salary_Details
ADD CONSTRAINT chk_allowances
CHECK (allowances >= 0);

ALTER TABLE Salary_Details
ADD CONSTRAINT chk_deductions
CHECK (deductions >= 0);

ALTER TABLE Employee_Salary
ADD CONSTRAINT chk_payment_amount
CHECK (amount >= 0);