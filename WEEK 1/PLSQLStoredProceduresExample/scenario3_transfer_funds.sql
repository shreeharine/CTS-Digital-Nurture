-- Scenario 3: Stored procedure to transfer funds between two accounts.
--             Checks that source account has sufficient balance first.

CREATE OR REPLACE PROCEDURE TransferFunds (
    p_from_account  IN NUMBER,
    p_to_account    IN NUMBER,
    p_amount        IN NUMBER
) AS
    v_balance NUMBER;
BEGIN
    -- Check source account balance
    SELECT balance INTO v_balance
    FROM Accounts
    WHERE account_id = p_from_account;

    IF v_balance < p_amount THEN
        DBMS_OUTPUT.PUT_LINE('Transfer failed: Insufficient balance in account '
                              || p_from_account);
    ELSE
        -- Deduct from source account
        UPDATE Accounts
        SET balance = balance - p_amount
        WHERE account_id = p_from_account;

        -- Add to destination account
        UPDATE Accounts
        SET balance = balance + p_amount
        WHERE account_id = p_to_account;

        COMMIT;

        DBMS_OUTPUT.PUT_LINE('Transfer of ' || p_amount || ' from account '
                              || p_from_account || ' to account '
                              || p_to_account || ' completed successfully.');
    END IF;

EXCEPTION
    WHEN NO_DATA_FOUND THEN
        DBMS_OUTPUT.PUT_LINE('Error: One or both account IDs do not exist.');
    WHEN OTHERS THEN
        ROLLBACK;
        DBMS_OUTPUT.PUT_LINE('Error: ' || SQLERRM);
END;
/

-- Execute the procedure (transfer 2000 from account 1 to account 2)
BEGIN
    TransferFunds(1, 2, 2000);
END;
/