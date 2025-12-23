package com.example.codeanalysis;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class SmellyExampleTest {

    private SmellyExample smellyExample;
    private final ByteArrayOutputStream outContent = new ByteArrayOutputStream();
    private final PrintStream originalOut = System.out;

    @BeforeEach
    void setUp() {
        smellyExample = new SmellyExample();
        System.setOut(new PrintStream(outContent));
    }

    @org.junit.jupiter.api.AfterEach
    void tearDown() {
        System.setOut(originalOut);
    }

    @Test
    void testAddName() {
        smellyExample.addName("John");
        assertTrue(smellyExample.names.contains("John"));
    }

    @Test
    void testAddNameWithNull() {
        // This should throw NPE because of the bug in addName (trim() called on null)
        assertThrows(NullPointerException.class, () -> smellyExample.addName(null));
    }

    @Test
    void testGetNames() {
        smellyExample.addName("Alice");
        smellyExample.addName("Bob");
        List<String> names = smellyExample.getNames();
        assertEquals(2, names.size());
    }

    @Test
    void testOverlyComplexMethod() {
        assertDoesNotThrow(() -> smellyExample.overlyComplexMethod());
        String output = outContent.toString();
        assertTrue(output.contains("Divisible") || output.contains("Even") || output.contains("Odd"));
    }

    @Test
    void testRiskyOperation() {
        assertDoesNotThrow(() -> smellyExample.riskyOperation("nonexistent.txt"));
    }

    @Test
    void testTooManyParameters() {
        assertDoesNotThrow(() ->
            smellyExample.tooManyParameters("a", "b", "c", "d", "e", "f", "g", "h"));
    }

    @Test
    void testCalculateScore() {
        int score1 = smellyExample.calculateScore(150);
        assertEquals(150 * 3 + 50, score1);

        int score2 = smellyExample.calculateScore(75);
        assertEquals(75 * 2 + 25, score2);

        int score3 = smellyExample.calculateScore(30);
        assertEquals((int)(30 * 1.5 + 10), score3);

        int score4 = smellyExample.calculateScore(10);
        assertEquals(10, score4);
    }

    @Test
    void testGetDangerousStringThrowsNullPointer() {
        assertThrows(NullPointerException.class, () ->
            smellyExample.getDangerousString(null));
    }

    @Test
    void testGetDangerousStringWithValidObject() {
        String result = smellyExample.getDangerousString("test");
        assertEquals("TEST", result);
    }

    @Test
    void testSwitchWithFallthrough() {
        assertDoesNotThrow(() -> smellyExample.switchWithFallthrough(1));
        assertDoesNotThrow(() -> smellyExample.switchWithFallthrough(2));
        assertDoesNotThrow(() -> smellyExample.switchWithFallthrough(3));
    }

    @Test
    void testNestedTryCatch() {
        assertDoesNotThrow(() -> smellyExample.nestedTryCatch());
    }

    @Test
    void testModifyParameter() {
        List<String> testList = new ArrayList<>(Arrays.asList("a", "b", "c"));
        smellyExample.modifyParameter(testList);
        assertEquals(1, testList.size());
        assertEquals("modified", testList.get(0));
    }

    @Test
    void testInefficientConcat() {
        List<String> items = Arrays.asList("a", "b", "c");
        String result = smellyExample.inefficientConcat(items);
        assertTrue(result.contains("a,"));
        assertTrue(result.contains("b,"));
        assertTrue(result.contains("c,"));
    }

    @Test
    void testCompareObjects() {
        Integer a = 127;
        Integer b = 127;
        assertTrue(smellyExample.compareObjects(a, b));

        // Large integers may fail due to caching
        Integer c = 1000;
        Integer d = 1000;
        // This might be false due to == comparison
    }

    @Test
    void testGetNullableListReturnsNull() {
        List<String> result = smellyExample.getNullableList(false);
        assertNull(result, "Should return null when condition is false");
    }

    @Test
    void testGetNullableListReturnsNames() {
        smellyExample.addName("test");
        List<String> result = smellyExample.getNullableList(true);
        assertNotNull(result);
    }

    @Test
    void testClone() {
        Object cloned = smellyExample.clone();
        assertNotNull(cloned);
        assertNotSame(smellyExample, cloned);
        assertTrue(cloned instanceof SmellyExample);
    }

    @Test
    void testEquals() {
        SmellyExample other = new SmellyExample();
        smellyExample.addName("test");
        other.addName("test");

        assertTrue(smellyExample.equals(other));
    }

    @Test
    void testEqualsWithDifferentContent() {
        SmellyExample other = new SmellyExample();
        smellyExample.addName("test1");
        other.addName("test2");

        assertFalse(smellyExample.equals(other));
    }

    @Test
    void testGetFirstItemWithValidArray() {
        String[] array = {"first", "second", "third"};
        assertEquals("first", smellyExample.getFirstItem(array));
    }

    @Test
    void testGetFirstItemWithEmptyArrayThrows() {
        String[] array = {};
        assertThrows(ArrayIndexOutOfBoundsException.class, () ->
            smellyExample.getFirstItem(array));
    }

    @Test
    void testConnectToDatabase() {
        assertDoesNotThrow(() -> smellyExample.connectToDatabase());
        String output = outContent.toString();
        assertTrue(output.contains("admin"));
    }

    @Test
    void testUnsafeQuery() {
        String query = smellyExample.unsafeQuery("admin");
        assertTrue(query.contains("admin"));
        assertTrue(query.contains("SELECT"));
    }

    @Test
    void testWastefulLoop() {
        assertDoesNotThrow(() -> smellyExample.wastefulLoop());
    }

    @Test
    void testUseDeprecatedAPI() {
        assertDoesNotThrow(() -> smellyExample.useDeprecatedAPI());
    }

    @Test
    void testFactorialWithZero() {
        assertEquals(1, smellyExample.factorial(0));
    }

    @Test
    void testNeedlessComplexity() {
        assertTrue(smellyExample.needlessComplexity(true, false));
        assertFalse(smellyExample.needlessComplexity(false, false));
    }

    @Test
    void testCalculatePrice() {
        double price = smellyExample.calculatePrice(10);
        assertTrue(price > 0);
    }

    @Test
    void testIsNumeric() {
        assertTrue(smellyExample.isNumeric("123"));
        assertFalse(smellyExample.isNumeric("abc"));
    }

    @Test
    void testToString() {
        smellyExample.addName("test");
        String str = smellyExample.toString();
        assertNotNull(str);
        assertTrue(str.contains("SmellyExample"));
    }

    @Test
    void testComplexReturns() {
        assertEquals(-1, smellyExample.complexReturns(-5));
        assertEquals(0, smellyExample.complexReturns(0));
        assertEquals(1, smellyExample.complexReturns(5));
        assertEquals(2, smellyExample.complexReturns(50));
        assertEquals(3, smellyExample.complexReturns(500));
        assertEquals(4, smellyExample.complexReturns(5000));
    }

    @Test
    void testCatchEverything() {
        assertDoesNotThrow(() -> smellyExample.catchEverything());
    }

    @Test
    void testAssignmentInCondition() {
        assertDoesNotThrow(() -> smellyExample.assignmentInCondition("test"));
    }

    @Test
    void testEmptySync() {
        assertDoesNotThrow(() -> smellyExample.emptySync());
    }

    @Test
    void testBuildString() {
        String result = smellyExample.buildString();
        assertNotNull(result);
        assertTrue(result.length() > 0);
    }

    @Test
    void testPoorPolymorphism() {
        assertDoesNotThrow(() -> smellyExample.poorPolymorphism("test"));
        assertDoesNotThrow(() -> smellyExample.poorPolymorphism(123));
        assertDoesNotThrow(() -> smellyExample.poorPolymorphism(new Object()));
    }

    @Test
    void testRedundantBooleanCheck() {
        assertTrue(smellyExample.redundantBooleanCheck(true));
        assertFalse(smellyExample.redundantBooleanCheck(false));
    }

    @Test
    void testEmptyIf() {
        assertDoesNotThrow(() -> smellyExample.emptyIf(10));
        assertDoesNotThrow(() -> smellyExample.emptyIf(-10));
    }

    @Test
    void testPoorThreadHandling() {
        assertDoesNotThrow(() -> smellyExample.poorThreadHandling());
    }

    @Test
    void testGlobalCache() {
        // Test the static mutable field
        SmellyExample.globalCache.add("test");
        assertTrue(SmellyExample.globalCache.contains("test"));
        SmellyExample.globalCache.clear();
    }

    @Test
    void testPublicMutableField() {
        // Direct access to public field (design smell)
        smellyExample.names.add("direct");
        assertTrue(smellyExample.names.contains("direct"));
    }
}

