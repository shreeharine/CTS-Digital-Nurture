package com.junit;

import org.junit.Test;
import org.junit.Before;
import org.junit.After;
import static org.junit.Assert.*;

public class BankAccountTest {

    private BankAccount account;

    // Setup method - runs BEFORE each test
    @Before
    public void setUp() {
        // Arrange: create a fresh BankAccount before every test
        account = new BankAccount("Shree", 1000.0);
        System.out.println("setUp: BankAccount created with balance 1000.0");
    }

    // Teardown method - runs AFTER each test
    @After
    public void tearDown() {
        // Clean up after each test
        account = null;
        System.out.println("tearDown: BankAccount cleared");
    }

    @Test
    public void testDeposit() {
        // Arrange
        double depositAmount = 500.0;

        // Act
        account.deposit(depositAmount);

        // Assert
        assertEquals(1500.0, account.getBalance(), 0.001);
        System.out.println("testDeposit passed: balance is 1500.0");
    }

    @Test
    public void testWithdraw() {
        // Arrange
        double withdrawAmount = 200.0;

        // Act
        account.withdraw(withdrawAmount);

        // Assert
        assertEquals(800.0, account.getBalance(), 0.001);
        System.out.println("testWithdraw passed: balance is 800.0");
    }

    @Test
    public void testDepositNegativeAmount() {
        // Arrange
        double negativeAmount = -100.0;

        // Act and Assert
        try {
            account.deposit(negativeAmount);
            fail("Expected IllegalArgumentException was not thrown");
        } catch (IllegalArgumentException e) {
            assertEquals("Deposit amount must be positive", e.getMessage());
            System.out.println("testDepositNegativeAmount passed: exception thrown correctly");
        }
    }

    @Test
    public void testWithdrawInsufficientBalance() {
        // Arrange
        double largeAmount = 5000.0;

        // Act and Assert
        try {
            account.withdraw(largeAmount);
            fail("Expected IllegalArgumentException was not thrown");
        } catch (IllegalArgumentException e) {
            assertEquals("Insufficient balance", e.getMessage());
            System.out.println("testWithdrawInsufficientBalance passed: exception thrown correctly");
        }
    }
}