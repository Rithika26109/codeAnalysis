package com.example.codeanalysis;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;

class ResourceLeakExampleTest {

    private ResourceLeakExample resourceLeakExample;

    @BeforeEach
    void setUp() {
        resourceLeakExample = new ResourceLeakExample();
    }

    @Test
    void testCountLinesWithValidFile(@TempDir Path tempDir) throws IOException {
        // Create a temporary file with known content
        Path testFile = tempDir.resolve("test.txt");
        Files.writeString(testFile, "Line 1\nLine 2\nLine 3\n");

        int lines = resourceLeakExample.countLines(testFile.toString());
        assertEquals(3, lines, "Should count 3 lines");
    }

    @Test
    void testCountLinesWithEmptyFile(@TempDir Path tempDir) throws IOException {
        // Create an empty file
        Path testFile = tempDir.resolve("empty.txt");
        Files.writeString(testFile, "");

        int lines = resourceLeakExample.countLines(testFile.toString());
        assertEquals(0, lines, "Empty file should have 0 lines");
    }

    @Test
    void testCountLinesWithSingleLine(@TempDir Path tempDir) throws IOException {
        Path testFile = tempDir.resolve("single.txt");
        Files.writeString(testFile, "Single line without newline");

        int lines = resourceLeakExample.countLines(testFile.toString());
        assertEquals(1, lines, "Should count 1 line");
    }

    @Test
    void testCountLinesWithMultipleEmptyLines(@TempDir Path tempDir) throws IOException {
        Path testFile = tempDir.resolve("empty-lines.txt");
        Files.writeString(testFile, "\n\n\n\n");

        int lines = resourceLeakExample.countLines(testFile.toString());
        assertEquals(4, lines, "Should count empty lines");
    }

    @Test
    void testCountLinesWithMixedContent(@TempDir Path tempDir) throws IOException {
        Path testFile = tempDir.resolve("mixed.txt");
        Files.writeString(testFile, "First line\n\nThird line\n   \nFifth line");

        int lines = resourceLeakExample.countLines(testFile.toString());
        assertEquals(5, lines, "Should count all lines including empty and whitespace");
    }

    @Test
    void testCountLinesWithNonExistentFile() {
        String nonExistentFile = "/path/to/nonexistent/file.txt";

        assertThrows(IOException.class, () -> {
            resourceLeakExample.countLines(nonExistentFile);
        }, "Should throw IOException for non-existent file");
    }

    @Test
    void testCountLinesWithNullPath() {
        assertThrows(Exception.class, () -> {
            resourceLeakExample.countLines(null);
        }, "Should throw exception for null path");
    }

    @Test
    void testCountLinesWithLargeFile(@TempDir Path tempDir) throws IOException {
        Path testFile = tempDir.resolve("large.txt");

        // Create a file with many lines
        StringBuilder content = new StringBuilder();
        for (int i = 0; i < 1000; i++) {
            content.append("Line ").append(i).append("\n");
        }
        Files.writeString(testFile, content.toString());

        int lines = resourceLeakExample.countLines(testFile.toString());
        assertEquals(1000, lines, "Should count all 1000 lines");
    }

    @Test
    void testCountLinesWithSpecialCharacters(@TempDir Path tempDir) throws IOException {
        Path testFile = tempDir.resolve("special.txt");
        Files.writeString(testFile, "Line with 日本語\nLine with émojis 🎉\nLine with symbols @#$%\n");

        int lines = resourceLeakExample.countLines(testFile.toString());
        assertEquals(3, lines, "Should handle special characters");
    }

    @Test
    void testCountLinesClosesResourceProperly(@TempDir Path tempDir) throws IOException {
        // This test verifies the file can be read multiple times
        // If resources aren't closed properly, this might fail on some systems
        Path testFile = tempDir.resolve("reread.txt");
        Files.writeString(testFile, "Line 1\nLine 2\n");

        // Read the file multiple times
        for (int i = 0; i < 5; i++) {
            int lines = resourceLeakExample.countLines(testFile.toString());
            assertEquals(2, lines, "Should consistently count 2 lines on read " + (i + 1));
        }
    }

    @Test
    void testCountLinesWithDirectory(@TempDir Path tempDir) {
        // Trying to read a directory should throw an exception
        assertThrows(IOException.class, () -> {
            resourceLeakExample.countLines(tempDir.toString());
        }, "Should throw IOException when trying to read a directory");
    }

    @Test
    void testCountLinesWithLineEndingVariations(@TempDir Path tempDir) throws IOException {
        Path testFile = tempDir.resolve("endings.txt");

        // Create file with explicit line content
        try (FileWriter writer = new FileWriter(testFile.toFile())) {
            writer.write("Line 1\n");
            writer.write("Line 2\r\n");
            writer.write("Line 3\n");
            writer.write("Line 4");
        }

        int lines = resourceLeakExample.countLines(testFile.toString());
        assertTrue(lines >= 4, "Should count at least 4 lines regardless of line ending style");
    }
}

