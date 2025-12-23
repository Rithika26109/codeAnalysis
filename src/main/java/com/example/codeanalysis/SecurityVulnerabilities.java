package com.example.codeanalysis;

import java.io.*;
import java.net.*;
import java.sql.*;
import java.util.*;
import javax.crypto.*;
import javax.crypto.spec.*;

/**
 * Class with various security vulnerabilities for static analysis tools to detect.
 * WARNING: This code contains intentional security flaws for educational purposes.
 * DO NOT use in production!
 */
public class SecurityVulnerabilities {

    // ========== SQL INJECTION VULNERABILITIES ==========

    public ResultSet unsafeSQLQuery(Connection conn, String userId) throws SQLException {
        // SQL Injection - Direct string concatenation
        Statement stmt = conn.createStatement();
        String query = "SELECT * FROM users WHERE id = '" + userId + "'";
        return stmt.executeQuery(query);
    }

    public void deleteUserUnsafe(Connection conn, String username) throws SQLException {
        // SQL Injection in DELETE statement
        Statement stmt = conn.createStatement();
        stmt.execute("DELETE FROM users WHERE username = '" + username + "'");
    }

    // ========== CROSS-SITE SCRIPTING (XSS) ==========

    public String reflectedXSS(String userInput) {
        // No encoding or sanitization
        return "<html><h1>Hello " + userInput + "!</h1></html>";
    }

    public void writeToResponse(javax.servlet.http.HttpServletResponse response, String data)
            throws IOException {
        PrintWriter out = response.getWriter();
        // Direct output of untrusted data
        out.println("<html><body>" + data + "</body></html>");
    }

    // ========== DIRECTORY TRAVERSAL ==========

    public File getFileUnsafe(String filename) {
        // Path traversal vulnerability - no validation
        return new File("/var/www/files/" + filename);
    }

    public String readUserFile(String path) throws IOException {
        // No canonicalization or validation
        BufferedReader reader = new BufferedReader(new FileReader(path));
        return reader.readLine();
    }

    // ========== WEAK CRYPTOGRAPHY ==========

    public String encryptWithDES(String data, String key) throws Exception {
        // DES is deprecated and weak
        Cipher cipher = Cipher.getInstance("DES");
        SecretKeySpec keySpec = new SecretKeySpec(key.getBytes(), "DES");
        cipher.init(Cipher.ENCRYPT_MODE, keySpec);
        byte[] encrypted = cipher.doFinal(data.getBytes());
        return Base64.getEncoder().encodeToString(encrypted);
    }

    public String generateWeakKey() {
        // Predictable key generation
        return "password" + System.currentTimeMillis();
    }

    // ========== INSECURE DESERIALIZATION ==========

    public Object readObjectUnsafe(InputStream input) throws Exception {
        ObjectInputStream ois = new ObjectInputStream(input);
        // Deserializing untrusted data
        return ois.readObject();
    }

    // ========== LDAP INJECTION ==========

    public String buildLDAPFilter(String username, String department) {
        // LDAP injection vulnerability
        return "(&(uid=" + username + ")(department=" + department + "))";
    }

    // ========== XML EXTERNAL ENTITY (XXE) ==========

    public org.w3c.dom.Document parseXML(String xml) throws Exception {
        javax.xml.parsers.DocumentBuilderFactory factory =
            javax.xml.parsers.DocumentBuilderFactory.newInstance();
        // XXE vulnerability - external entities enabled
        javax.xml.parsers.DocumentBuilder builder = factory.newDocumentBuilder();
        return builder.parse(new org.xml.sax.InputSource(new StringReader(xml)));
    }

    // ========== COMMAND INJECTION ==========

    public void runCommand(String filename) throws IOException {
        // Command injection via user input
        Runtime.getRuntime().exec("cat " + filename);
    }

    public void pingHost(String host) throws IOException {
        // No validation of host parameter
        Process p = Runtime.getRuntime().exec("ping -c 1 " + host);
    }

    // ========== SESSION MANAGEMENT ISSUES ==========

    public void createInsecureSession(javax.servlet.http.HttpSession session, String userId) {
        // Storing sensitive data in session without encryption
        session.setAttribute("password", "user_password_123");
        session.setAttribute("creditCard", "1234-5678-9012-3456");

        // Session timeout not set
        // No session fixation protection
    }

    public String generateSessionToken() {
        // Weak session token generation
        return "SESSION_" + new Random().nextInt(10000);
    }

    // ========== AUTHENTICATION BYPASS ==========

    public boolean authenticateUser(String username, String password) {
        // Hardcoded credentials
        if (username.equals("admin") && password.equals("admin123")) {
            return true;
        }

        // Timing attack vulnerability
        String storedPassword = lookupPassword(username);
        return password.equals(storedPassword);
    }

    private String lookupPassword(String username) {
        return "stored_password";
    }

    // ========== INFORMATION DISCLOSURE ==========

    public void handleException(Exception e) {
        // Exposing stack trace to user
        e.printStackTrace();
        System.out.println("Error: " + e.getMessage());
    }

    public String getDatabaseError(SQLException e) {
        // Exposing database structure in error message
        return "Database error: " + e.getMessage() + " at " + e.getStackTrace()[0];
    }

    // ========== INSUFFICIENT ENTROPY ==========

    public String generatePassword() {
        Random random = new Random(System.currentTimeMillis());
        // Predictable password generation
        return "Pass" + random.nextInt(1000);
    }

    // ========== RACE CONDITIONS ==========

    private int balance = 1000;

    public void withdraw(int amount) {
        // Race condition - not thread-safe
        if (balance >= amount) {
            // Another thread could modify balance here
            balance -= amount;
            System.out.println("Withdrew: " + amount);
        }
    }

    // ========== NULL POINTER DEREFERENCE ==========

    public int getLength(String str) {
        // No null check
        return str.length();
    }

    public void processUser(User user) {
        // Potential NPE
        System.out.println(user.getName().toUpperCase());
    }

    // ========== BUFFER OVERFLOW ==========

    public void copyData(byte[] source, byte[] dest) {
        // No bounds checking
        for (int i = 0; i < source.length; i++) {
            dest[i] = source[i];
        }
    }

    // ========== UNVALIDATED REDIRECT ==========

    public String buildRedirectURL(String target) {
        // No validation of redirect target
        return "redirect:" + target;
    }

    // ========== CLEARTEXT STORAGE ==========

    private String userPassword = "plaintext_password"; // Stored in plaintext
    private String apiKey = "sk_live_abc123xyz"; // Hardcoded API key

    public void saveCredentials(String username, String password) throws IOException {
        // Writing credentials to file in plaintext
        FileWriter fw = new FileWriter("credentials.txt");
        fw.write(username + ":" + password);
        fw.close();
    }

    // ========== TRUST BOUNDARY VIOLATION ==========

    public void processRequest(javax.servlet.http.HttpServletRequest request) {
        // Trusting user input without validation
        String role = request.getParameter("role");
        if ("admin".equals(role)) {
            // Grant admin privileges based on user input
            grantAdminAccess();
        }
    }

    private void grantAdminAccess() {
        System.out.println("Admin access granted");
    }

    // ========== INSECURE RANDOM ==========

    public int generateOTP() {
        // Using Math.random() for security-critical operation
        return (int) (Math.random() * 900000) + 100000;
    }

    // ========== RESOURCE EXHAUSTION ==========

    public void processLargeFile(String filename) throws IOException {
        // No size limit - can cause OutOfMemoryError
        FileInputStream fis = new FileInputStream(filename);
        byte[] data = new byte[fis.available()];
        fis.read(data);
    }

    public void createThreads(int count) {
        // No limit on thread creation
        for (int i = 0; i < count; i++) {
            new Thread(() -> {
                try {
                    Thread.sleep(60000);
                } catch (InterruptedException e) {
                    // Ignored
                }
            }).start();
        }
    }

    // ========== FORMAT STRING VULNERABILITY ==========

    public void logMessage(String message) {
        // Format string vulnerability
        System.out.printf(message);
    }

    // ========== DOUBLE FREE / USE AFTER FREE ==========

    private InputStream stream;

    public void closeStream() throws IOException {
        if (stream != null) {
            stream.close();
            // Stream reference not nulled - could be closed again
        }
    }

    public void useClosedStream() throws IOException {
        closeStream();
        // Using stream after closing
        stream.read();
    }

    // ========== INSECURE COOKIE ==========

    public void setInsecureCookie(javax.servlet.http.HttpServletResponse response) {
        javax.servlet.http.Cookie cookie = new javax.servlet.http.Cookie("token", "secret123");
        cookie.setSecure(false); // Not secure
        cookie.setHttpOnly(false); // Accessible via JavaScript
        cookie.setMaxAge(-1); // Session cookie
        // No SameSite attribute
        response.addCookie(cookie);
    }

    // ========== MISSING AUTHORIZATION ==========

    public void deleteAccount(String accountId) {
        // No authorization check
        System.out.println("Deleting account: " + accountId);
    }

    public void viewSensitiveData(String userId) {
        // No access control verification
        System.out.println("Showing data for user: " + userId);
    }

    // Helper class for demonstration
    static class User {
        private String name;

        public String getName() {
            return name;
        }
    }
}

