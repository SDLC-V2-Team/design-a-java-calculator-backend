package com.example.calculator;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CalculatorTests {

    private final Calculator calculator = new Calculator();

    @Test
    void testAdd() {
        assertEquals(5.0, calculator.add(2.0, 3.0), 0.0001);
    }

    @Test
    void testSubtract() {
        assertEquals(2.0, calculator.subtract(5.0, 3.0), 0.0001);
    }

    @Test
    void testMultiply() {
        assertEquals(15.0, calculator.multiply(3.0, 5.0), 0.0001);
    }

    @Test
    void testDivide() {
        assertEquals(2.0, calculator.divide(10.0, 5.0), 0.0001);
    }

    @Test
    void testDivideByZero() {
        ArithmeticException exception = assertThrows(ArithmeticException.class, () -> calculator.divide(10.0, 0.0));
        assertEquals("Division by zero is not allowed.", exception.getMessage());
    }
}