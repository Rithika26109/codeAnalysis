package com.example.codeanalysis;

import java.util.List;

/**
 * Class with improved null-handling patterns for analysis tools.
 */
public class NullHandlingExample {

    public int countNames(List<String> names) {
        // Treat null as an empty list instead of returning a magic value
        if (names == null || names.isEmpty()) {
            return 0;
        }

        int count = 0;
        for (String n : names) {
            // Guard against null elements as well
            if (n != null && n.length() > 0) {
                count++;
            }
        }
        return count;
    }

    public String getDefaultIfNull(String input) {
        // Using ternary instead of java.util.Objects, could trigger style tools
        return input == null ? "" : input;
    }
}
