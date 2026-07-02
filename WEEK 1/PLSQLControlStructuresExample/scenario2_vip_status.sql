-- Scenario 2: Set is_vip = TRUE for customers with balance over $10,000.

DECLARE
    CURSOR cust_cursor IS
        SELECT customer_id, balance FROM Customers;
BEGIN
    FOR cust_rec IN cust_cursor LOOP
        IF cust_rec.balance > 10000 THEN
            UPDATE Customers
            SET is_vip = 'TRUE'
            WHERE customer_id = cust_rec.customer_id;

            DBMS_OUTPUT.PUT_LINE('Customer ID ' || cust_rec.customer_id
                                  || ' promoted to VIP.');
        END IF;
    END LOOP;

    COMMIT;
    DBMS_OUTPUT.PUT_LINE('VIP status update process completed.');
END;
/