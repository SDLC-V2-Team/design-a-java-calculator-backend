package com.example.calculator;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CalculatorTests {

    @Test
    void testAdd() {
        Calculator calculator = new Calculator();
        assertEquals(5.0, calculator.add(2.0, 3.0), 0.0001);
    }

    @Test
    void testSubtract() {
        Calculator calculator = new Calculator();
        assertEquals(3.0, calculator.subtract(5.0, 2.0), 0.0001);
    }

    @Test
    void testMultiply() {
        Calculator calculator = new Calculator();
        assertEquals(6.0, calculator.multiply(2.0, 3.0), 0.0001);
    }

    @Test
    void testDivide() {
        Calculator calculator = new Calculator();
        assertEquals(3.0, calculator.divide(6.0, 2.0), 0.0001);
    }

    @Test
    void testDivideByZeroThrowsException() {
        Calculator calculator = new Calculator();
        assertThrows(ArithmeticException.class, () -> calculator.divide(1.0, 0.0));
    }

    @Test
    void testDivideWithNegativeNumbers() {
        Calculator calculator = new Calculator();
        assertEquals(-2.0, calculator.divide(-6.0, 3.0), 0.0001);
        assertEquals(2.0, calculator.divide(-6.0, -3.0), 0.0001);
        assertEquals(0.0, calculator.divide(0.0, 5.0), 0.0001);
    }
}