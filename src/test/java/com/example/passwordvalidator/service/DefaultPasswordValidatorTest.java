package com.example.passwordvalidator.service;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class DefaultPasswordValidatorTest {

    private final PasswordValidator validator = new DefaultPasswordValidator();

    @Test
    void shouldReturnFalseWhenPasswordIsNull() {
        assertFalse(validator.isValid(null));
    }

    @Test
    void shouldReturnFalseForEmptyPassword() {
        assertFalse(validator.isValid(""));
    }

    @Test
    void shouldReturnFalseWhenPasswordHasLessThanNineCharacters() {
        assertFalse(validator.isValid("AbTp9!fo"));
    }

    @Test
    void shouldReturnFalseWhenPasswordHasRepeatedChars() {
        assertFalse(validator.isValid("AbTp9!foA"));
    }

    @Test
    void shouldReturnFalseWhenMissingDigit() {
        assertFalse(validator.isValid("AbTp!fokA"));
    }

    @Test
    void shouldReturnFalseWhenMissingLowercaseLetter() {
        assertFalse(validator.isValid("ABTP9!FOK"));
    }

    @Test
    void shouldReturnFalseWhenMissingUppercaseLetter() {
        assertFalse(validator.isValid("abtp9!fok"));
    }

    @Test
    void shouldReturnFalseWhenMissingSpecialCharacter() {
        assertFalse(validator.isValid("AbTp9fokA"));
    }

    @Test
    void shouldReturnFalseWhenContainsWhitespace() {
        assertFalse(validator.isValid("AbTp9 fok"));
    }

    @Test
    void shouldReturnFalseWhenContainsInvalidCharacter() {
        assertFalse(validator.isValid("AbTp9!fo,"));
    }

    @Test
    void shouldReturnTrueForValidPasswordWithExactlyNineCharacters() {
        assertTrue(validator.isValid("AbTp9!fok"));
    }
}
