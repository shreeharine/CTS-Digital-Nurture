-- Schema setup for Stored Procedures exercises.
-- Run this first before executing any stored procedure.

CREATE TABLE Accounts (
    account_id      NUMBER PRIMARY KEY,
    customer_name   VARCHAR2(100),
    account_type    VARCHAR2(20),
    balance         NUMBER
);

CREATE TABLE Employees (
    employee_id     NUMBER PRIMARY KEY,
    employee_name   VARCHAR2(100),
    department      VARCHAR2(50),
    salary          NUMBER
);

-- Sample data for Accounts
INSERT INTO Accounts VALUES (1, 'Ravi Kumar',   'Savings', 5000);
INSERT INTO Accounts VALUES (2, 'Anita Sharma', 'Savings', 12000);
INSERT INTO Accounts VALUES (3, 'Suresh Rao',   'Savings', 8000);
INSERT INTO Accounts VALUES (4, 'Priya Singh',  'Current', 15000);

-- Sample data for Employees
INSERT INTO Employees VALUES (1, 'Arjun Mehta',  'HR',      50000);
INSERT INTO Employees VALUES (2, 'Kavya Reddy',  'HR',      55000);
INSERT INTO Employees VALUES (3,'Vikram Nair',  'IT',      60000);
INSERT INTO Employees VALUES (4, 'Sneha Pillai', 'IT',      65000);

COMMIT;