package com.example.codeanalysis;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Class with collection-related patterns for static analysis.
 */
public class CollectionsExample {

    private final List<String> internal = new ArrayList<>();

    public void add(String value) {
        if (value == null || value.trim().length() == 0) {
            return;
        }
        internal.add(value);
    }

    public List<String> getInternalListDirectly() {
        // Returns internal mutable list directly (design smell)
        return internal;
    }

    public List<String> getUnmodifiableCopy() {
        // Better approach, but also creates an extra list
        return Collections.unmodifiableList(new ArrayList<>(internal));
    }
}

