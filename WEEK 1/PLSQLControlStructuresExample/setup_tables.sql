-- Sample schema assumed for these PL/SQL exercises.
-- Run this first before executing any scenario scripts.

CREATE TABLE Customers (
    customer_id     NUMBER PRIMARY KEY,
    customer_name   VARCHAR2(100),
    age             NUMBER,
    balance         NUMBER,
    is_vip          VARCHAR2(5) DEFAULT 'FALSE'
);

CREATE TABLE Loans (
    loan_id         NUMBER PRIMARY KEY,
    customer_id     NUMBER REFERENCES Customers(customer_id),
    interest_rate   NUMBER,
    due_date        DATE
);

-- Sample data
INSERT INTO Customers VALUES (1, 'Ravi Kumar',   65, 5000,  'FALSE');
INSERT INTO Customers VALUES (2, 'Anita Sharma', 45, 12000, 'FALSE');
INSERT INTO Customers VALUES (3, 'Suresh Rao',   70, 8000,  'FALSE');
INSERT INTO Customers VALUES (4, 'Priya Singh',  30, 15000, 'FALSE');

INSERT INTO Loans VALUES (101, 1, 9.5,  SYSDATE + 10);
INSERT INTO Loans VALUES (102, 2, 8.0,  SYSDATE + 45);
INSERT INTO Loans VALUES (103, 3, 10.0, SYSDATE + 20);

COMMIT;