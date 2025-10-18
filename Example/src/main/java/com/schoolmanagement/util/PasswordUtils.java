package com.schoolmanagement.util;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Base64;

public class PasswordUtils {
    public static String hash(String password) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] hashed = md.digest(password.getBytes());
            return Base64.getEncoder().encodeToString(hashed);
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException(e);
        }
    }

    public static boolean verify(String plain, String hash) {
        return hash(plain).equals(hash);
    }

    public static void main(String[] args) {
        
        System.out.println(hash("admin123"));    // for admin
        System.out.println(hash("staff123"));    // for staff
        System.out.println(hash("student123"));  // for student
        
    }
}
