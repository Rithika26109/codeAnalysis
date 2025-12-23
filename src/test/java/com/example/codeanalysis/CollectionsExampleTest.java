package com.example.codeanalysis;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class CollectionsExampleTest {

    private CollectionsExample collectionsExample;

    @BeforeEach
    void setUp() {
        collectionsExample = new CollectionsExample();
    }

    @Test
    void testAddValidString() {
        collectionsExample.add("test");
        assertEquals(1, collectionsExample.getInternalListDirectly().size());
    }

    @Test
    void testAddMultipleStrings() {
        collectionsExample.add("first");
        collectionsExample.add("second");
        collectionsExample.add("third");
        assertEquals(3, collectionsExample.getInternalListDirectly().size());
    }

    @Test
    void testAddNullDoesNotAddToList() {
        collectionsExample.add(null);
        assertEquals(0, collectionsExample.getInternalListDirectly().size());
    }

    @Test
    void testAddEmptyStringDoesNotAddToList() {
        collectionsExample.add("");
        assertEquals(0, collectionsExample.getInternalListDirectly().size());
    }

    @Test
    void testAddWhitespaceOnlyDoesNotAddToList() {
        collectionsExample.add("   ");
        assertEquals(0, collectionsExample.getInternalListDirectly().size());
    }

    @Test
    void testAddStringWithWhitespaceAddsToList() {
        collectionsExample.add("  test  ");
        assertEquals(1, collectionsExample.getInternalListDirectly().size());
        assertEquals("  test  ", collectionsExample.getInternalListDirectly().get(0));
    }

    @Test
    void testGetInternalListDirectlyReturnsSameInstance() {
        collectionsExample.add("test");
        List<String> list1 = collectionsExample.getInternalListDirectly();
        List<String> list2 = collectionsExample.getInternalListDirectly();
        assertSame(list1, list2, "Should return same instance (design smell)");
    }

    @Test
    void testGetInternalListDirectlyIsMutable() {
        collectionsExample.add("test");
        List<String> list = collectionsExample.getInternalListDirectly();

        // This demonstrates the design smell - external modification possible
        list.add("external");
        assertEquals(2, collectionsExample.getInternalListDirectly().size());
    }

    @Test
    void testGetUnmodifiableCopyReturnsNewInstance() {
        collectionsExample.add("test");
        List<String> list1 = collectionsExample.getUnmodifiableCopy();
        List<String> list2 = collectionsExample.getUnmodifiableCopy();
        assertNotSame(list1, list2, "Should return new instance each time");
    }

    @Test
    void testGetUnmodifiableCopyIsImmutable() {
        collectionsExample.add("test");
        List<String> list = collectionsExample.getUnmodifiableCopy();

        assertThrows(UnsupportedOperationException.class, () -> {
            list.add("external");
        }, "Should not allow modification");
    }

    @Test
    void testGetUnmodifiableCopyContainsCorrectElements() {
        collectionsExample.add("first");
        collectionsExample.add("second");

        List<String> list = collectionsExample.getUnmodifiableCopy();
        assertEquals(2, list.size());
        assertTrue(list.contains("first"));
        assertTrue(list.contains("second"));
    }

    @Test
    void testEmptyCollection() {
        assertEquals(0, collectionsExample.getInternalListDirectly().size());
        assertEquals(0, collectionsExample.getUnmodifiableCopy().size());
    }
}

