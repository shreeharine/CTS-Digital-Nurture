# PL/SQL Stored Procedures Example

## Exercise 3: Stored Procedures

### Scenario 1: Process Monthly Interest
A stored procedure `ProcessMonthlyInterest` that applies a 1% interest
rate to the current balance of all savings accounts.

### Scenario 2: Update Employee Bonus
A stored procedure `UpdateEmployeeBonus` that takes a department name
and a bonus percentage as parameters and updates the salary of all
employees in that department accordingly.

### Scenario 3: Transfer Funds
A stored procedure `TransferFunds` that transfers a specified amount
from one account to another, after verifying that the source account
has sufficient balance. Rolls back automatically on any unexpected error.

### Files
- `setup_tables.sql` – Creates Accounts and Employees tables with
  sample data. Run this first.
- `scenario1_process_interest.sql` – Stored procedure for Scenario 1.
- `scenario2_employee_bonus.sql` – Stored procedure for Scenario 2.
- `scenario3_transfer_funds.sql` – Stored procedure for Scenario 3.

### Key Concepts Used
- **CREATE OR REPLACE PROCEDURE** – Creates a reusable stored procedure
  in the database that can be called anytime.
- **IN parameters** – Values passed into the procedure by the caller.
- **UPDATE with WHERE** – Targets only the relevant rows for each
  business operation.
- **Balance check with IF** – Prevents invalid transfers when funds
  are insufficient.
- **EXCEPTION block** – Handles runtime errors like missing accounts
  or unexpected failures, with ROLLBACK to undo partial changes.
- **COMMIT** – Saves changes permanently after each successful operation.

### How to run
1. Run `setup_tables.sql` first to create and populate the tables.
2. Run `SET SERVEROUTPUT ON;` so output is visible.
3. Run each scenario script individually in order.