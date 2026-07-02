package com.junit;

import org.junit.Test;
import static org.junit.Assert.*;

public class AssertionsTest {

    @Test
    public void testAssertions() {

        // Assert equals - checks if two values are equal
        assertEquals(5, 2 + 3);
        System.out.println("assertEquals passed: 2 + 3 = 5");

        // Assert true - checks if condition is true
        assertTrue(5 > 3);
        System.out.println("assertTrue passed: 5 > 3 is true");

        // Assert false - checks if condition is false
        assertFalse(5 < 3);
        System.out.println("assertFalse passed: 5 < 3 is false");

        // Assert null - checks if object is null
        assertNull(null);
        System.out.println("assertNull passed: value is null");

        // Assert not null - checks if object is not null
        assertNotNull(new Object());
        System.out.println("assertNotNull passed: object is not null");
    }
}