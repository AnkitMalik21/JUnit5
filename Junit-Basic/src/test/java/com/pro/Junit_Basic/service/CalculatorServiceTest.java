package com.pro.Junit_Basic.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
public class CalculatorServiceTest {

    private CalculatorService calculator;

    @BeforeEach
    void setup(){
        calculator = new CalculatorService();
    }

    // 1. assertEquals - Check if two values are equal
    @Test
    @DisplayName("Should add two numbers correctly")
    void testAdd(){
        int result = calculator.add(5,3);
        assertEquals(8, result);
        assertEquals(8,result,"5 + 3 should equal 8");
    }

    // 2. assertNotEquals - Check if 2 values are NOT equal
    @Test
    @DisplayName("Should not equal incorrect sum")
    void testAddNotEquals(){
        int result = calculator.add(5,3);
        assertNotEquals(10,result);
    }

    // 3. assertTrue - Check if condition is true
    @Test
    @DisplayName("Should return true for even number")
    void testIsEven_True(){
        boolean result = calculator.isEven(4);
        assertTrue(result);
    }

    // 4. assertFalse - Check if condition is false
    @Test
    @DisplayName("Should return false for odd number")
    void testIsEven(){
        boolean result = calculator.isEven(5);
        assertFalse(result); // 5 is not even
    }

    // 5. assertNull - Check is value is null
    @Test
    @DisplayName("Should return null when input is null")
    void testProcessValue_Null(){
        Integer result = calculator.processValue(null);
        assertNull(result);
    }

    // 6. assertNotNull - Check if value is NOT null
    @Test
    @DisplayName("Should return non-null when input is valid")
    void testProcessValue_NotNull(){
        Integer result = calculator.processValue(10);
        assertNotNull(result);
    }

    // 7. assertThrows - Check if exception is thrown
    @Test
    @DisplayName("Should throw exception when dividing by zero")
    void testDivide_ThrowsException(){
        ArithmeticException exception = assertThrows(
                ArithmeticException.class,
                () -> calculator.divide(10,0)
        );
        assertEquals("cannot divide by zero",exception.getMessage());
    }

    // 8. assertAll - Group multiple assertions
    @Test
    @DisplayName("Should verify multiple calculations together")
    void testMultipleAssertions(){
        assertAll("Calculator operators",
                () -> assertEquals(8,calculator.add(5,3)),
                () -> assertEquals(2,calculator.subtract(5,3)),
                () -> assertEquals(15, calculator.multiply(5,3)),
                () -> assertEquals(2.5,calculator.divide(5,2))
                );
        // All assertions run even if one fails!
    }
}
