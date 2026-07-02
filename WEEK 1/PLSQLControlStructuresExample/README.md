# PL/SQL Control Structures Example

## Exercise 1: Control Structures

### Scenario 1: Senior Citizen Loan Discount
Loops through all customers and applies a 1% discount to the loan
interest rate for customers above 60 years old.

### Scenario 2: VIP Status Promotion
Loops through all customers and sets `is_vip = TRUE` for customers
with a balance over $10,000.

### Scenario 3: Loan Due Reminders
Fetches all loans due within the next 30 days and prints a reminder
message for each customer, including their name and due date.

### Files
- `setup_tables.sql` – Creates Customers and Loans tables with sample data.
  Run this first before executing any scenario script.
- `scenario1_senior_discount.sql` – PL/SQL block for Scenario 1.
- `scenario2_vip_status.sql` – PL/SQL block for Scenario 2.
- `scenario3_loan_reminders.sql` – PL/SQL block for Scenario 3.

### Key Concepts Used
- **Cursor** – Used to loop through query results row by row.
- **FOR loop over cursor** – Implicitly opens, fetches, and closes
  the cursor automatically.
- **IF condition** – Applies business logic on each row.
- **DBMS_OUTPUT.PUT_LINE** – Prints messages to the output console,
  used here for logging and confirmation.

### How to run
1. Run `setup_tables.sql` first to create and populate the tables.
2. Run `SET SERVEROUTPUT ON;` in your SQL tool so output is visible.
3. Run each scenario script individually in order.