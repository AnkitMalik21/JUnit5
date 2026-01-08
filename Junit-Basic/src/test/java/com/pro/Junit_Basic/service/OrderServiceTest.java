package com.pro.Junit_Basic.service;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

public class OrderServiceTest {

    private OrderService orderService;

    @BeforeEach
    void setup(){
        orderService = new OrderService();
    }

    @Test
    @DisplayName("Should calculate total without discount")
    void testCalculateTotal_NoDiscount(){
        // price=10, qty=5 → subtotal=50
        // No discount (< 100)
        // Tax = 50 * 0.10 = 5
        // Total = 50 + 5 = 55
        double result = orderService.calculateTotal(10.0,5);
        assertEquals(55.0,result,0.01);
    }
    //assertEquals(140.25, result); // NO DELTA
    //The test might FAIL because 140.25 != 140.25000000000003.

    @Test
    @DisplayName("Should calculate total with discount")
    void testCalculateTotal_WithDiscount() {
        // price=50, qty=3 → subtotal=150
        // Discount = 150 * 0.15 = 22.5
        // After discount = 150 - 22.5 = 127.5
        // Tax = 127.5 * 0.10 = 12.75
        // Total = 127.5 + 12.75 = 140.25
        double result = orderService.calculateTotal(50.0, 3);
        assertEquals(140.25, result, 0.01);
    }

    @Test
    @DisplayName("Should throw exception for negative price")
    void testCalcualteTotal_NegativePrice(){
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> orderService.calculateTotal(-10.0,5)
        );
        assertEquals("Price cannot be negative",exception.getMessage());
    }

    @Test
    @DisplayName("Should throw exception for zero quantity")
    void testCalculateTotal_ZeroQuantity() {
        assertThrows(IllegalArgumentException.class,
                () -> orderService.calculateTotal(10.0, 0));
    }

    @Test
    @DisplayName("Should handle exactly at discount threshild")
    void testCalculateTotal_ExactThreshold(){
        assertTrue(orderService.isEligibleForDiscount(100.0));
    }

    @Test
    @DisplayName("Should handle just below discount threshold")
    void testCalculateTotal_BelowThreshold() {
        assertFalse(orderService.isEligibleForDiscount(99.99));
    }

    // 📊 PARAMETERIZED TESTS

    @ParameterizedTest
    @CsvSource({
            "10, 5, 55.0",      // No discount
            "50, 3, 140.25",    // With discount
            "20, 2, 44.0",      // No discount
            "100, 1, 93.5"      // With discount (100 * 0.85 * 1.10)
    })
    @DisplayName("Should calculate total for various inputs")
    void testCalculateTotal_Parameterized(double price, int qty, double expected) {
        double result = orderService.calculateTotal(price, qty);
        assertEquals(expected, result, 0.01);
    }
}
