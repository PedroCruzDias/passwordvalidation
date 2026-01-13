package com.example.passwordvalidator.service;

import java.util.HashSet;
import java.util.Set;

public class DefaultPasswordValidator implements PasswordValidator {

    private static final String SPECIAL_CHARS = "!@#$%^&*()-+";

    @Override
    public boolean isValid(String password) {
        if (password == null || password.length() < 9) {
            return false;
        }

        boolean hasDigit = false;
        boolean hasLower = false;
        boolean hasUpper = false;
        boolean hasSpecial = false;

        Set<Character> chars = new HashSet<>();

        for (char c : password.toCharArray()) {

            if (Character.isWhitespace(c)) {
                return false;
            }

            if (!chars.add(c)) {
                return false; // caractere repetido
            }

            if (Character.isDigit(c)) hasDigit = true;
            else if (Character.isLowerCase(c)) hasLower = true;
            else if (Character.isUpperCase(c)) hasUpper = true;
            else if (SPECIAL_CHARS.indexOf(c) >= 0) hasSpecial = true;
            else return false; // caractere inválido
        }

        return hasDigit && hasLower && hasUpper && hasSpecial;
    }
}
