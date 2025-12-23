package com.example.codeanalysis;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class NullHandlingExampleTest {

    private NullHandlingExample nullHandlingExample;

    @BeforeEach
    void setUp() {
        nullHandlingExample = new NullHandlingExample();
    }

    @Test
    void testCountNamesWithNullList() {
        int result = nullHandlingExample.countNames(null);
        assertEquals(0, result, "Null list should return 0");
    }

    @Test
    void testCountNamesWithEmptyList() {
        List<String> emptyList = new ArrayList<>();
        int result = nullHandlingExample.countNames(emptyList);
        assertEquals(0, result, "Empty list should return 0");
    }

    @Test
    void testCountNamesWithValidNames() {
        List<String> names = Arrays.asList("Alice", "Bob", "Charlie");
        int result = nullHandlingExample.countNames(names);
        assertEquals(3, result, "Should count all valid names");
    }

    @Test
    void testCountNamesWithNullElements() {
        List<String> names = Arrays.asList("Alice", null, "Charlie");
        int result = nullHandlingExample.countNames(names);
        assertEquals(2, result, "Should skip null elements");
    }

    @Test
    void testCountNamesWithEmptyStringElements() {
        List<String> names = Arrays.asList("Alice", "", "Charlie");
        int result = nullHandlingExample.countNames(names);
        assertEquals(2, result, "Should skip empty string elements");
    }

    @Test
    void testCountNamesWithMixedContent() {
        List<String> names = Arrays.asList("Alice", null, "", "Bob", "   ", "Charlie");
        int result = nullHandlingExample.countNames(names);
        // Only "Alice", "Bob", "   " (has length), and "Charlie" are counted
        assertEquals(4, result, "Should count only valid non-empty strings");
    }

    @Test
    void testCountNamesWithAllNullElements() {
        List<String> names = Arrays.asList(null, null, null);
        int result = nullHandlingExample.countNames(names);
        assertEquals(0, result, "All null elements should return 0");
    }

    @Test
    void testCountNamesWithAllEmptyElements() {
        List<String> names = Arrays.asList("", "", "");
        int result = nullHandlingExample.countNames(names);
        assertEquals(0, result, "All empty string elements should return 0");
    }

    @Test
    void testCountNamesWithSingleValidName() {
        List<String> names = Collections.singletonList("Alice");
        int result = nullHandlingExample.countNames(names);
        assertEquals(1, result, "Single valid name should return 1");
    }

    @Test
    void testGetDefaultIfNullWithNullInput() {
        String result = nullHandlingExample.getDefaultIfNull(null);
        assertEquals("", result, "Null input should return empty string");
        assertNotNull(result, "Result should never be null");
    }

    @Test
    void testGetDefaultIfNullWithValidInput() {
        String input = "test";
        String result = nullHandlingExample.getDefaultIfNull(input);
        assertEquals("test", result, "Valid input should be returned as-is");
    }

    @Test
    void testGetDefaultIfNullWithEmptyString() {
        String result = nullHandlingExample.getDefaultIfNull("");
        assertEquals("", result, "Empty string input should return empty string");
    }

    @Test
    void testGetDefaultIfNullWithWhitespace() {
        String input = "   ";
        String result = nullHandlingExample.getDefaultIfNull(input);
        assertEquals("   ", result, "Whitespace should be preserved");
    }

    @Test
    void testGetDefaultIfNullReturnsOriginalReference() {
        String input = "test";
        String result = nullHandlingExample.getDefaultIfNull(input);
        assertSame(input, result, "Should return same reference for non-null input");
    }
}

