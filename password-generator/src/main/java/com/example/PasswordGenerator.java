package com.example;

import java.security.SecureRandom;

public class PasswordGenerator {

    private static final String CHARS = "ABCDEFGHIJKLMNOPQRSTUVWXYZ"
            + "abcdefghijklmnopqrstuvwxyz"
            + "0123456789"
            + "!@#$%^&*()_-+=<>?";

    private final SecureRandom random = new SecureRandom();

    public String generatePassword(int length) {
        if (length <= 0) {
            throw new IllegalArgumentException("Password length must be > 0");
        }

        StringBuilder sb = new StringBuilder(length);

        for (int i = 0; i < length; i++) {
            int index = random.nextInt(CHARS.length());
            sb.append(CHARS.charAt(index));
        }

        return sb.toString();
    }
}
