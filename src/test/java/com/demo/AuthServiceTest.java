package com.auth;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class AuthServiceTest {

    // ✅ Test valid login + OTP
    @Test
    void testValidAuthentication() {
        AuthService auth = new AuthService();

        // Step 1: login
        boolean login = auth.login("admin", "password123");
        assertTrue(login, "Login should be successful");

        // Step 2: generate OTP
        String otp = auth.generateOTP("admin");

        // Step 3: authenticate
        boolean result = auth.authenticate("admin", "password123", otp);
        assertTrue(result, "Authentication should succeed");
    }

    // ❌ Test wrong password
    @Test
    void testInvalidPassword() {
        AuthService auth = new AuthService();

        boolean result = auth.login("admin", "wrongpassword");
        assertFalse(result, "Login should fail with incorrect password");
    }

    // ❌ Test wrong OTP
    @Test
    void testInvalidOTP() {
        AuthService auth = new AuthService();

        auth.login("admin", "password123");
        auth.generateOTP("admin");

        boolean result = auth.authenticate("admin", "password123", "000000");
        assertFalse(result, "Authentication should fail with wrong OTP");
    }

    // ❌ Test unauthorized user
    @Test
    void testUnauthorizedUser() {
        AuthService auth = new AuthService();

        boolean result = auth.authenticate("hacker", "hack123", "123456");
        assertFalse(result, "Unauthorized user should not be authenticated");
    }
}