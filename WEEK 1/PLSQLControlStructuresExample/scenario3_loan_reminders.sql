-- Scenario 3: Print reminders for loans due within the next 30 days.

DECLARE
    CURSOR loan_cursor IS
        SELECT l.loan_id, l.customer_id, l.due_date, c.customer_name
        FROM Loans l
        JOIN Customers c ON l.customer_id = c.customer_id
        WHERE l.due_date BETWEEN SYSDATE AND SYSDATE + 30;
BEGIN
    FOR loan_rec IN loan_cursor LOOP
        DBMS_OUTPUT.PUT_LINE('Reminder: Loan ID ' || loan_rec.loan_id
                              || ' for customer ' || loan_rec.customer_name
                              || ' is due on '
                              || TO_CHAR(loan_rec.due_date, 'DD-MON-YYYY'));
    END LOOP;

    DBMS_OUTPUT.PUT_LINE('Loan reminder process completed.');
END;
/