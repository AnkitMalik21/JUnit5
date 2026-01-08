package com.pro.Junit_Basic.service;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

class ParameterizedExampleTest {

    private CalculatorService calculator = new CalculatorService();

    // Test with multiple integers
    @ParameterizedTest
    @ValueSource(ints = {2, 4, 6, 8, 10})
    @DisplayName("Should verify all numbers are even")
    void testEvenNumbers(int number) {
        assertTrue(calculator.isEven(number));
    }

    // Test with multiple strings
    @ParameterizedTest
    @ValueSource(strings = {"hello", "world", "junit"})
    @DisplayName("Should verify strings are not empty")
    void testNonEmptyStrings(String text) {
        assertNotNull(text);
        assertFalse(text.isEmpty());
    }

    @ParameterizedTest
    @CsvSource({
            "5, 3, 8",    // a=5, b=3, expected=8
            "10, 5, 15",  // a=10, b=5, expected=15
            "7, 2, 9"     // a=7, b=2, expected=9
    })
    @DisplayName("Should add numbers correctly for multiple inputs")
    void testAddWithMultipleInputs(int a,int b,int excepted){
        int result = calculator.add(a,b);
        assertEquals(excepted,result);
    }


    @ParameterizedTest
    @CsvSource({
            "10, 2, 5.0",
            "20, 4, 5.0",
            "15, 3, 5.0"
    })
    @DisplayName("Should divide numbers correctly")
    void testDivideParameterized(int a,int b,double excepted){
        double result = calculator.divide(a,b);
        assertEquals(excepted,result);
    }
}