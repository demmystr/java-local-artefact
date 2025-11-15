package com.example;

public class Main {
    public static void main(String[] args) {
        PasswordGenerator generator = new PasswordGenerator();

        String password = generator.generatePassword(16);

        System.out.println("Generated password: " + password);
    }
}
