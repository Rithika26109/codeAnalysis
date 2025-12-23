package com.example.codeanalysis;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.AfterEach;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    private final ByteArrayOutputStream outContent = new ByteArrayOutputStream();
    private final PrintStream originalOut = System.out;

    @BeforeEach
    void setUpStreams() {
        System.setOut(new PrintStream(outContent));
    }

    @AfterEach
    void restoreStreams() {
        System.setOut(originalOut);
    }

    @Test
    void testMainMethodExecutes() {
        // Test that main method runs without exceptions
        assertDoesNotThrow(() -> Main.main(new String[]{}));
    }

    @Test
    void testMainMethodProducesOutput() {
        Main.main(new String[]{});
        String output = outContent.toString();

        // Verify that expected output is present
        assertTrue(output.contains("Hello and welcome"), "Should contain welcome message");
        assertTrue(output.contains("Result for null list"), "Should handle null example");
        assertTrue(output.contains("Internal list size"), "Should show collections example");
    }

    @Test
    void testMainMethodWithNullArgs() {
        // Test that main can handle null args (though not recommended)
        assertDoesNotThrow(() -> Main.main(null));
    }

    @Test
    void testMainMethodHandlesFileReadError() {
        Main.main(new String[]{});
        String output = outContent.toString();

        // Should either show lines or error message
        assertTrue(output.contains("Lines in pom.xml") || output.contains("Error reading file"),
                "Should handle file operations");
    }
}

