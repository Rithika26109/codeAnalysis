package com.example.codeanalysis;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

/**
 * Class with a method that may leak resources or mishandle IO.
 */
public class ResourceLeakExample {

    public int countLines(String path) throws IOException {
        // Intentionally not using try-with-resources to hint at leak patterns
        BufferedReader reader = new BufferedReader(new FileReader(path));
        int lines = 0;
        try {
            String line;
            while ((line = reader.readLine()) != null) {
                lines++;
            }
        } finally {
            // Intentionally naive close without null-check
            reader.close();
        }
        return lines;
    }
}

