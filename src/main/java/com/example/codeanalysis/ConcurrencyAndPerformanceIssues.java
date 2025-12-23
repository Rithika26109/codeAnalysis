package com.example.codeanalysis;

import java.util.*;
import java.util.concurrent.*;

/**
 * Class with concurrency bugs and performance issues.
 * WARNING: This code contains intentional bugs for educational purposes.
 */
public class ConcurrencyAndPerformanceIssues {

    // ========== DEADLOCK VULNERABILITIES ==========

    private final Object lock1 = new Object();
    private final Object lock2 = new Object();

    public void method1() {
        synchronized (lock1) {
            System.out.println("Method1: Acquired lock1");
            try { Thread.sleep(50); } catch (InterruptedException e) {}
            synchronized (lock2) {
                System.out.println("Method1: Acquired lock2");
            }
        }
    }

    public void method2() {
        // Potential deadlock - locks acquired in different order
        synchronized (lock2) {
            System.out.println("Method2: Acquired lock2");
            try { Thread.sleep(50); } catch (InterruptedException e) {}
            synchronized (lock1) {
                System.out.println("Method2: Acquired lock1");
            }
        }
    }

    // ========== RACE CONDITIONS ==========

    private int counter = 0;

    public void incrementUnsafe() {
        // Not atomic - race condition
        counter++;
    }

    public int getCounter() {
        return counter;
    }

    private boolean initialized = false;
    private String data;

    public void initializeUnsafe() {
        if (!initialized) {
            // Race condition - multiple threads could initialize
            data = expensiveOperation();
            initialized = true;
        }
    }

    // ========== DOUBLE-CHECKED LOCKING (BROKEN) ==========

    private static ConcurrencyAndPerformanceIssues instance;

    public static ConcurrencyAndPerformanceIssues getInstanceBroken() {
        if (instance == null) {
            synchronized (ConcurrencyAndPerformanceIssues.class) {
                if (instance == null) {
                    // Without volatile, this is broken
                    instance = new ConcurrencyAndPerformanceIssues();
                }
            }
        }
        return instance;
    }

    // ========== SYNCHRONIZED ON MUTABLE OBJECT ==========

    private String lockObject = "lock";

    public void badSynchronization() {
        synchronized (lockObject) {
            // Synchronizing on mutable String - can be changed
            System.out.println("Synchronized block");
        }
    }

    // ========== NON-THREAD-SAFE COLLECTIONS ==========

    private Map<String, String> unsafeMap = new HashMap<>();

    public void putValue(String key, String value) {
        // HashMap is not thread-safe
        unsafeMap.put(key, value);
    }

    public String getValue(String key) {
        return unsafeMap.get(key);
    }

    // ========== PERFORMANCE: STRING CONCATENATION IN LOOP ==========

    public String concatenateStrings(List<String> strings) {
        String result = "";
        for (String s : strings) {
            // Inefficient - creates new String object each iteration
            result = result + s + ", ";
        }
        return result;
    }

    // ========== PERFORMANCE: CREATING OBJECTS IN LOOP ==========

    public void processItems(int count) {
        for (int i = 0; i < count; i++) {
            // Creating unnecessary objects
            String msg = new String("Processing item " + i);
            Integer num = new Integer(i);
            System.out.println(msg + " " + num);
        }
    }

    // ========== PERFORMANCE: INEFFICIENT COLLECTION OPERATIONS ==========

    public boolean containsValue(List<String> list, String value) {
        // O(n) operation in loop can be O(n²)
        for (String item : list) {
            if (list.contains(value)) {
                return true;
            }
        }
        return false;
    }

    public void removeElements(List<String> list) {
        // Modifying collection while iterating
        for (String item : list) {
            if (item.startsWith("temp")) {
                list.remove(item); // ConcurrentModificationException
            }
        }
    }

    // ========== WAIT/NOTIFY WITHOUT SYNCHRONIZATION ==========

    private final Object monitor = new Object();

    public void waitWithoutSync() throws InterruptedException {
        // wait() called outside synchronized block
        monitor.wait();
    }

    public void notifyWithoutSync() {
        // notify() called outside synchronized block
        monitor.notify();
    }

    // ========== THREAD START IN CONSTRUCTOR ==========

    private volatile String result;

    public ConcurrencyAndPerformanceIssues() {
        // Starting thread in constructor is dangerous
        new Thread(() -> {
            result = expensiveOperation();
        }).start();
    }

    // ========== SLEEP IN LOOP ==========

    public void pollWithSleep() throws InterruptedException {
        while (true) {
            // Busy waiting with sleep
            if (checkCondition()) {
                break;
            }
            Thread.sleep(100);
        }
    }

    // ========== PERFORMANCE: BOXING IN LOOP ==========

    public long sumNumbers(int count) {
        Long sum = 0L; // Using wrapper instead of primitive
        for (int i = 0; i < count; i++) {
            sum += i; // Unnecessary boxing/unboxing
        }
        return sum;
    }

    // ========== PERFORMANCE: INEFFICIENT REGEX ==========

    public boolean validateInputs(List<String> inputs) {
        for (String input : inputs) {
            // Compiling regex in loop - should be compiled once
            if (!input.matches("[a-zA-Z0-9]+")) {
                return false;
            }
        }
        return true;
    }

    // ========== THREAD POOL NOT SHUT DOWN ==========

    public void runTasksWithoutShutdown() {
        ExecutorService executor = Executors.newFixedThreadPool(10);
        for (int i = 0; i < 100; i++) {
            executor.submit(() -> System.out.println("Task"));
        }
        // executor.shutdown() not called - resource leak
    }

    // ========== VOLATILE WITHOUT SYNCHRONIZATION ==========

    private volatile int volatileCounter = 0;

    public void incrementVolatile() {
        // volatile doesn't make ++ atomic
        volatileCounter++;
    }

    // ========== NESTED SYNCHRONIZATION ==========

    private final Object outerLock = new Object();
    private final Object innerLock = new Object();

    public void nestedSync() {
        synchronized (outerLock) {
            synchronized (innerLock) {
                synchronized (outerLock) {
                    // Redundant nested synchronization
                    System.out.println("Deeply nested");
                }
            }
        }
    }

    // ========== SPIN WAIT ==========

    public void spinWait() {
        while (!checkCondition()) {
            // Busy waiting - wastes CPU
        }
    }

    // ========== PERFORMANCE: UNNECESSARY EXCEPTION CREATION ==========

    public boolean isValidNumber(String str) {
        try {
            Integer.parseInt(str);
            return true;
        } catch (NumberFormatException e) {
            // Using exceptions for control flow - expensive
            return false;
        }
    }

    // ========== STATIC INITIALIZATION DEADLOCK ==========

    static class ClassA {
        static ClassB b = new ClassB();
        static int x = 1;
    }

    static class ClassB {
        static ClassA a = new ClassA();
        static int y = 2;
    }

    // ========== THREAD UNSAFE LAZY INITIALIZATION ==========

    private Map<String, String> lazyMap;

    public Map<String, String> getLazyMap() {
        if (lazyMap == null) {
            // Not thread-safe initialization
            lazyMap = new HashMap<>();
        }
        return lazyMap;
    }

    // ========== IMPROPER USE OF THREAD.STOP() ==========

    private Thread workerThread;

    @SuppressWarnings("deprecation")
    public void stopThread() {
        if (workerThread != null) {
            // Thread.stop() is deprecated and unsafe
            workerThread.stop();
        }
    }

    // ========== SHARED MUTABLE STATE ==========

    public static List<String> sharedList = new ArrayList<>();

    public void addToSharedList(String item) {
        // Sharing mutable state without synchronization
        sharedList.add(item);
    }

    // ========== PERFORMANCE: LARGE OBJECT ALLOCATION ==========

    public void allocateLargeArrays() {
        for (int i = 0; i < 1000; i++) {
            // Allocating large arrays repeatedly
            byte[] largeArray = new byte[1024 * 1024 * 10]; // 10 MB
            System.out.println("Allocated array " + i);
        }
    }

    // ========== SYNCHRONIZING ON BOXED PRIMITIVE ==========

    private Integer lockValue = 42;

    public void badPrimitiveLock() {
        synchronized (lockValue) {
            // Synchronizing on Integer - can be shared
            System.out.println("Locked");
        }
    }

    // ========== THREAD UNSAFE DATE FORMATTER ==========

    private static final java.text.SimpleDateFormat dateFormat =
        new java.text.SimpleDateFormat("yyyy-MM-dd");

    public String formatDate(Date date) {
        // SimpleDateFormat is not thread-safe
        return dateFormat.format(date);
    }

    // ========== IMPROPER SYNCHRONIZED METHOD ==========

    public synchronized void longRunningTask() {
        // Holding lock for too long
        try {
            Thread.sleep(10000); // 10 seconds
            expensiveOperation();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    // Helper methods
    private String expensiveOperation() {
        try {
            Thread.sleep(100);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        return "result";
    }

    private boolean checkCondition() {
        return Math.random() > 0.99;
    }
}

