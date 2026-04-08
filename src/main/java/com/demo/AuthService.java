package com.demo;

public class AuthService {

    private static final String CORRECT_PASSWORD = "admin123";
    private static final String CORRECT_OTP = "123456";

    public boolean authenticate(String password, String otp) {
        if (password == null || otp == null) {
            throw new IllegalArgumentException("Invalid input");
        }

        return password.equals(CORRECT_PASSWORD) && otp.equals(CORRECT_OTP);
    }

    public static void main(String[] args) {
        AuthService auth = new AuthService();
        boolean result = auth.authenticate("admin123", "123456");
        System.out.println("Authentication: " + result);
    }
}