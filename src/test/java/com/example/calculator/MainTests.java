package com.example.calculator;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.*;

class MainTests {
    private final PrintStream standardOut = System.out;
    private ByteArrayOutputStream outputStreamCaptor;

    @BeforeEach
    void setUp() {
        outputStreamCaptor = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outputStreamCaptor));
    }

    @AfterEach
    void tearDown() {
        System.setOut(standardOut);
    }

    @Test
    void testMainOutputContainsAllExpectedResults() {
        Main.main(new String[0]);

        String output = outputStreamCaptor.toString();

        assertTrue(output.contains("Calculator Demo"));
        assertTrue(output.contains("10 + 5 = 15"));
        assertTrue(output.contains("10 - 5 = 5"));
        assertTrue(output.contains("10 * 5 = 50"));
        assertTrue(output.contains("10 / 5 = 2"));
        assertTrue(output.contains("Division by zero error: / by zero"));
    }

    @Test
    void testMainDoesNotThrowException() {
        assertDoesNotThrow(() -> Main.main(new String[0]));
    }

    @Test
    void testMainWithNullArgs() {
        assertDoesNotThrow(() -> Main.main(null));
    }
}