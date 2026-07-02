-- Scenario 1: Stored procedure to process monthly interest
--             for all savings accounts at 1% interest rate.

CREATE OR REPLACE PROCEDURE ProcessMonthlyInterest AS
BEGIN
    UPDATE Accounts
    SET balance = balance + (balance * 0.01)
    WHERE account_type = 'Savings';

    COMMIT;

    DBMS_OUTPUT.PUT_LINE('Monthly interest of 1% applied to all savings accounts.');
END;
/

-- Execute the procedure
BEGIN
    ProcessMonthlyInterest;
END;
/