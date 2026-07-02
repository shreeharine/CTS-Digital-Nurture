-- Scenario 1: Apply a 1% discount to loan interest rates
--             for customers above 60 years old.

DECLARE
    CURSOR cust_cursor IS
        SELECT customer_id, age FROM Customers;
BEGIN
    FOR cust_rec IN cust_cursor LOOP
        IF cust_rec.age > 60 THEN
            UPDATE Loans
            SET interest_rate = interest_rate - (interest_rate * 0.01)
            WHERE customer_id = cust_rec.customer_id;

            DBMS_OUTPUT.PUT_LINE('Discount applied for customer ID: '
                                  || cust_rec.customer_id);
        END IF;
    END LOOP;

    COMMIT;
    DBMS_OUTPUT.PUT_LINE('Senior citizen discount process completed.');
END;
/