package com.example.codeanalysis;

import java.util.ArrayList;
import java.util.List;
import java.io.*;

/**
 * Class with intentional code smells for static analysis tools to detect.
 */
public class SmellyExample {

    // public mutable field (generally bad practice)
    public List<String> names = new ArrayList<>();

    // static non-final field
    private static int counter = 0;

    // Mutable static collection (bad practice)
    public static List<String> globalCache = new ArrayList<>();

    public void addName(String name) {
        // Unused local variable
        int unused = 42;

        // Useless assignment - demonstrates PMD "UnusedAssignment"-style checks
        String temp = name;
        temp = "overwritten";

        // Using == for string comparison (SpotBugs should flag this)
        if (name == "") {
            System.out.println("Empty name");
        }

        // Redundant null check followed by dereference anyway
        if (name != null) {
            if (name.length() == 0) {
                System.out.println("Also empty");
            }
        }

        // Ignoring the result of trim()
        name.trim();

        names.add(name);
        counter++;
    }

    public List<String> getNames() {
        // Exposes internal mutable list directly
        return names;
    }

    // Empty catch block - swallows exceptions
    public void riskyOperation(String filename) {
        try {
            FileReader reader = new FileReader(filename);
            // Missing close - resource leak
        } catch (Exception e) {
            // Empty catch block - bad practice
        }
    }

    // Method with too many parameters
    public void tooManyParameters(String a, String b, String c, String d, String e, String f, String g, String h) {
        System.out.println("Too many params");
    }

    // Magic numbers everywhere
    public int calculateScore(int points) {
        if (points > 100) {
            return points * 3 + 50;
        } else if (points > 50) {
            return points * 2 + 25;
        } else if (points > 25) {
            return (int) (points * 1.5 + 10); // Explicit cast, potential precision loss
        }
        return points;
    }

    // Potential null pointer dereference
    public String getDangerousString(Object obj) {
        String result = obj.toString(); // No null check!
        return result.toUpperCase();
    }

    // Switch with fallthrough
    public void switchWithFallthrough(int value) {
        switch (value) {
            case 1:
                System.out.println("One");
                // Missing break - fallthrough
            case 2:
                System.out.println("Two");
                break;
            case 3:
                System.out.println("Three");
                // Missing break
            default:
                System.out.println("Default");
        }
    }

    // Nested try-catch blocks
    public void nestedTryCatch() {
        try {
            try {
                try {
                    riskyOperation("test.txt");
                } catch (Exception e) {
                    e.printStackTrace(); // Using printStackTrace instead of logger
                }
            } catch (Exception e) {
                // Empty catch
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    // Method that modifies parameter
    public void modifyParameter(List<String> list) {
        list.clear(); // Modifying the passed-in collection
        list.add("modified");
    }

    // String concatenation in loop
    public String inefficientConcat(List<String> items) {
        String result = "";
        for (String item : items) {
            result = result + item + ","; // Should use StringBuilder
        }
        return result;
    }

    // Comparing objects with ==
    public boolean compareObjects(Integer a, Integer b) {
        return a == b; // Should use equals()
    }

    // Returning null from method
    public List<String> getNullableList(boolean condition) {
        if (condition) {
            return names;
        }
        return null; // Returning null instead of empty collection
    }

    public void overlyComplexMethod() {
        for (int i = 0; i < 10; i++) {
            if (i % 2 == 0) {
                if (i % 3 == 0) {
                    System.out.println("Divisible by 6: " + i);
                } else if (i % 5 == 0) {
                    System.out.println("Divisible by 10? almost: " + i);
                } else {
                    System.out.println("Even: " + i);
                }
            } else {
                if (i % 3 == 0) {
                    System.out.println("Odd and divisible by 3: " + i);
                } else {
                    System.out.println("Odd: " + i);
                }
            }
        }

        // Dead code after a return, another smell PMD can point out
        if (true) {
            return;
        }
        System.out.println("Unreachable");
    }

    // Clone method without calling super.clone()
    @Override
    public Object clone() {
        return new SmellyExample(); // Wrong way to implement clone
    }

    // equals() without hashCode()
    @Override
    public boolean equals(Object obj) {
        if (obj instanceof SmellyExample) {
            return this.names.equals(((SmellyExample) obj).names);
        }
        return false;
    }
    // Missing hashCode() override!

    // Array indexing without bounds check
    public String getFirstItem(String[] array) {
        return array[0]; // No check if array is empty or null
    }

    // Hardcoded credentials (security issue)
    public void connectToDatabase() {
        String username = "admin";
        String password = "password123"; // Hardcoded password!
        String jdbcUrl = "jdbc:mysql://localhost:3306/mydb";
        System.out.println("Connecting with " + username + ":" + password);
    }

    // SQL Injection vulnerability
    public String unsafeQuery(String userInput) {
        String query = "SELECT * FROM users WHERE username = '" + userInput + "'";
        return query; // Direct concatenation of user input - SQL injection risk!
    }

    // Creating objects in a loop
    public void wastefulLoop() {
        for (int i = 0; i < 1000; i++) {
            String msg = new String("Iteration " + i); // Wasteful object creation
            ArrayList<String> list = new ArrayList<>(); // Creating new list each iteration
            list.add(msg);
        }
    }

    // Using deprecated Date API
    @SuppressWarnings("deprecation")
    public void useDeprecatedAPI() {
        java.util.Date date = new java.util.Date();
        int year = date.getYear(); // Deprecated method
        int month = date.getMonth(); // Deprecated method
        System.out.println(year + "-" + month);
    }

    // finalize method (deprecated and bad practice)
    @Override
    protected void finalize() throws Throwable {
        System.out.println("Finalizing...");
        super.finalize();
    }

    // Infinite recursion bug
    public int factorial(int n) {
        if (n == 0) {
            return 1;
        }
        return n * factorial(n); // Bug: should be n-1, causes infinite recursion!
    }

    // Boolean expression can be simplified
    public boolean needlessComplexity(boolean a, boolean b) {
        if (a == true && b == false) {
            return true;
        } else {
            return false;
        }
    }

    // Using float for financial calculations
    public double calculatePrice(int quantity) {
        float price = 19.99f; // Should use BigDecimal for money
        float tax = 0.08f;
        return price * quantity * (1 + tax);
    }

    // Exception used for flow control
    public boolean isNumeric(String str) {
        try {
            Integer.parseInt(str);
            return true;
        } catch (NumberFormatException e) {
            return false; // Using exceptions for control flow
        }
    }

    // Missing @Override annotation
    public String toString() { // Should have @Override
        return "SmellyExample with " + names.size() + " names";
    }

    // Multiple return statements in complex method
    public int complexReturns(int value) {
        if (value < 0) {
            return -1;
        }
        if (value == 0) {
            return 0;
        }
        if (value < 10) {
            return 1;
        }
        if (value < 100) {
            return 2;
        }
        if (value < 1000) {
            return 3;
        }
        return 4;
    }

    // Catching Throwable (too broad)
    public void catchEverything() {
        try {
            riskyOperation("test.txt");
        } catch (Throwable t) { // Catching Throwable is bad practice
            System.out.println("Something went wrong");
        }
    }

    // Assignment in condition
    public void assignmentInCondition(String value) {
        String result = "";
        if ((result = value) != null) { // Assignment in condition
            System.out.println(result);
        }
    }

    // Empty synchronized block
    public synchronized void emptySync() {
        // Empty method body
    }

    // String buffer/builder instantiation with small capacity
    public String buildString() {
        StringBuilder sb = new StringBuilder(2); // Too small capacity
        for (int i = 0; i < 100; i++) {
            sb.append("Long string that will cause multiple reallocations ");
        }
        return sb.toString();
    }

    // instanceof followed by casting
    public void poorPolymorphism(Object obj) {
        if (obj instanceof String) {
            String str = (String) obj; // Can use pattern matching in modern Java
            System.out.println(str.toUpperCase());
        }
        if (obj instanceof Integer) {
            Integer num = (Integer) obj;
            System.out.println(num * 2);
        }
    }

    // Literal boolean comparison
    public boolean redundantBooleanCheck(boolean flag) {
        if (flag == true) { // Should just use 'if (flag)'
            return true;
        }
        return false;
    }

    // Empty if statement
    public void emptyIf(int value) {
        if (value > 0) {
            // TODO: implement this
        }
    }

    // Ignoring InterruptedException
    public void poorThreadHandling() {
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            // Ignoring interruption - bad practice
        }
    }

    // ========== ADDITIONAL SECURITY VULNERABILITIES AND BUGS ==========

    // XXE (XML External Entity) Vulnerability
    public void parseXMLUnsafely(String xmlContent) {
        try {
            javax.xml.parsers.DocumentBuilderFactory factory =
                javax.xml.parsers.DocumentBuilderFactory.newInstance();
            // XXE vulnerability - external entities not disabled
            javax.xml.parsers.DocumentBuilder builder = factory.newDocumentBuilder();
            java.io.StringReader reader = new java.io.StringReader(xmlContent);
            builder.parse(new org.xml.sax.InputSource(reader));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Command Injection Vulnerability
    public void executeCommand(String userInput) {
        try {
            // Direct use of user input in command execution
            Runtime.getRuntime().exec("ls -la " + userInput);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // Path Traversal Vulnerability
    public String readFile(String filename) {
        try {
            // No validation of filename - allows path traversal
            FileReader reader = new FileReader("/data/" + filename);
            BufferedReader br = new BufferedReader(reader);
            return br.readLine();
        } catch (IOException e) {
            return null;
        }
    }

    // Weak Cryptography
    public String weakEncryption(String data) {
        try {
            // MD5 is cryptographically broken
            java.security.MessageDigest md = java.security.MessageDigest.getInstance("MD5");
            byte[] hash = md.digest(data.getBytes());
            return java.util.Base64.getEncoder().encodeToString(hash);
        } catch (Exception e) {
            return null;
        }
    }

    // Insecure Random Number Generation
    public int generateToken() {
        // Using Math.random() for security-sensitive operations
        return (int) (Math.random() * 1000000);
    }

    // Race Condition
    private int sharedCounter = 0;

    public void incrementCounter() {
        // Not synchronized - race condition
        sharedCounter++;
        System.out.println(sharedCounter);
    }

    // LDAP Injection Vulnerability
    public String ldapQuery(String username) {
        // Direct concatenation without escaping
        return "(&(uid=" + username + ")(objectClass=person))";
    }

    // Cookie Security Issue
    public void setCookie(javax.servlet.http.HttpServletResponse response) {
        javax.servlet.http.Cookie cookie = new javax.servlet.http.Cookie("sessionId", "12345");
        // Cookie without secure flag
        cookie.setHttpOnly(false);
        response.addCookie(cookie);
    }

    // Regex Denial of Service (ReDoS)
    public boolean validateEmail(String email) {
        // Catastrophic backtracking possible
        return email.matches("^([a-zA-Z0-9])+@([a-zA-Z0-9])+\\.([a-zA-Z0-9])+$");
    }

    // Serialization Vulnerability
    public Object deserialize(byte[] data) {
        try {
            ObjectInputStream ois = new ObjectInputStream(new ByteArrayInputStream(data));
            return ois.readObject(); // Unsafe deserialization
        } catch (Exception e) {
            return null;
        }
    }

    // Double-Checked Locking Bug
    private static volatile SmellyExample instance;

    public static SmellyExample getInstanceBroken() {
        if (instance == null) {
            synchronized (SmellyExample.class) {
                if (instance == null) {
                    instance = new SmellyExample();
                }
            }
        }
        return instance;
    }

    // Integer Overflow
    public int multiplyNumbers(int a, int b) {
        // No overflow check
        return a * b;
    }

    // Division by Zero
    public int divide(int a, int b) {
        return a / b; // No check for b == 0
    }

    // Buffer Overflow Potential
    public void copyArray(int[] source) {
        int[] dest = new int[5];
        for (int i = 0; i < source.length; i++) {
            dest[i] = source[i]; // No bounds check
        }
    }

    // Trust Boundary Violation
    public void storeUserData(javax.servlet.http.HttpSession session, String userData) {
        // Storing untrusted data directly in session
        session.setAttribute("userData", userData);
    }

    // Missing Input Validation
    public void transferMoney(String amount, String accountNumber) {
        // No validation of input
        double transferAmount = Double.parseDouble(amount);
        System.out.println("Transferring " + transferAmount + " to " + accountNumber);
    }

    // Predictable Pseudorandom Number Generator
    public long generateSessionId() {
        java.util.Random random = new java.util.Random();
        return random.nextLong(); // Predictable for security purposes
    }

    // Improper Certificate Validation
    public void disableSSLValidation() throws Exception {
        javax.net.ssl.TrustManager[] trustAllCerts = new javax.net.ssl.TrustManager[] {
            new javax.net.ssl.X509TrustManager() {
                public java.security.cert.X509Certificate[] getAcceptedIssuers() {
                    return null;
                }
                public void checkClientTrusted(
                    java.security.cert.X509Certificate[] certs, String authType) {
                }
                public void checkServerTrusted(
                    java.security.cert.X509Certificate[] certs, String authType) {
                }
            }
        };

        javax.net.ssl.SSLContext sc = javax.net.ssl.SSLContext.getInstance("SSL");
        sc.init(null, trustAllCerts, new java.security.SecureRandom());
        javax.net.ssl.HttpsURLConnection.setDefaultSSLSocketFactory(sc.getSocketFactory());
    }

    // Zip Slip Vulnerability
    public void extractZip(java.util.zip.ZipInputStream zis, String destDir) throws IOException {
        java.util.zip.ZipEntry entry;
        while ((entry = zis.getNextEntry()) != null) {
            // No path validation - allows zip slip
            File file = new File(destDir, entry.getName());
            FileOutputStream fos = new FileOutputStream(file);
            byte[] buffer = new byte[1024];
            int len;
            while ((len = zis.read(buffer)) > 0) {
                fos.write(buffer, 0, len);
            }
            fos.close();
        }
    }

    // Open Redirect
    public void redirect(javax.servlet.http.HttpServletResponse response, String url)
            throws IOException {
        // No validation of redirect URL
        response.sendRedirect(url);
    }

    // Missing Encryption
    public void sendPassword(String password) {
        // Sending password in plain text
        System.out.println("Sending password: " + password);
    }

    // Weak Hash for Password
    public String hashPassword(String password) {
        try {
            java.security.MessageDigest md = java.security.MessageDigest.getInstance("SHA-1");
            // SHA-1 is weak for password hashing, no salt
            byte[] hash = md.digest(password.getBytes());
            return new String(hash);
        } catch (Exception e) {
            return null;
        }
    }

    // Cross-Site Scripting (XSS) Vulnerability
    public String displayUserInput(String userInput) {
        // No sanitization of user input before display
        return "<html><body>Welcome " + userInput + "</body></html>";
    }

    // Memory Leak
    private static List<byte[]> leakingList = new ArrayList<>();

    public void causeMemoryLeak() {
        // Continuously adding to static list without cleanup
        leakingList.add(new byte[1024 * 1024]); // 1MB
    }

    // Unclosed Resources
    public String readFileUnclosed(String path) {
        try {
            FileInputStream fis = new FileInputStream(path);
            BufferedReader reader = new BufferedReader(new InputStreamReader(fis));
            return reader.readLine(); // Resources not closed
        } catch (Exception e) {
            return null;
        }
    }

    // Time-of-Check Time-of-Use (TOCTOU)
    public void deleteFileInsecurely(String filename) {
        File file = new File(filename);
        if (file.exists()) {
            // File could be deleted/modified between check and use
            file.delete();
        }
    }

    // Hardcoded IP Address
    public void connectToServer() {
        String serverIP = "192.168.1.100"; // Hardcoded IP
        System.out.println("Connecting to " + serverIP);
    }

    // Missing Access Control
    public void deleteUser(String userId) {
        // No authorization check
        System.out.println("Deleting user: " + userId);
    }

    // Insecure File Permissions
    public void createFileWithWeakPermissions(String filename) throws IOException {
        File file = new File(filename);
        file.createNewFile();
        // File created with default permissions, might be too permissive
        file.setReadable(true, false); // World-readable
        file.setWritable(true, false); // World-writable
    }
}
