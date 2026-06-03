package com.example.calculator;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class MainTests {
    private final Main.Calculator calc = new Main.Calculator();

    @Test
    void addPositiveNumbers() {
        assertEquals(15, calc.add(10, 5));
    }

    @Test
    void subtractPositiveNumbers() {
        assertEquals(5, calc.subtract(10, 5));
    }

    @Test
    void multiplyPositiveNumbers() {
        assertEquals(50, calc.multiply(10, 5));
    }

    @Test
    void multiplyWithZero() {
        assertEquals(0, calc.multiply(10, 0));
    }

    @Test
    void divideIntegerRounding() {
        assertEquals(2, calc.divide(10, 4)); // integer division truncates
    }

    @Test
    void divideByZeroThrowsException() {
        assertThrows(ArithmeticException.class, () -> calc.divide(10, 0));
    }
}