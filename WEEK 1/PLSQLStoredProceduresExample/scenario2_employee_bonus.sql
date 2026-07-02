-- Scenario 2: Stored procedure to update employee salary
--             by adding a bonus percentage for a given department.

CREATE OR REPLACE PROCEDURE UpdateEmployeeBonus (
    p_department    IN VARCHAR2,
    p_bonus_percent IN NUMBER
) AS
BEGIN
    UPDATE Employees
    SET salary = salary + (salary * p_bonus_percent / 100)
    WHERE department = p_department;

    COMMIT;

    DBMS_OUTPUT.PUT_LINE('Bonus of ' || p_bonus_percent || '% applied to ' ||
                          p_department || ' department employees.');
END;
/

-- Execute the procedure (10% bonus for IT department)
BEGIN
    UpdateEmployeeBonus('IT', 10);
END;
/