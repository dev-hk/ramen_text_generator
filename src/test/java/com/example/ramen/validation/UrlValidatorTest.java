package com.example.ramen.validation;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class UrlValidatorTest {

    private UrlValidator validator;

    @BeforeEach
    void setUp() {
        validator = new UrlValidator();
    }

    @Test
    void testValidUrl() {
        // Given
        String validUrl = "https://ramendb.supleks.jp/s/12345.html";

        // When
        boolean result = validator.isValid(validUrl);

        // Then
        assertTrue(result);
    }

    @Test
    void testValidUrlWithDifferentNumber() {
        // Given
        String validUrl = "https://ramendb.supleks.jp/s/999999.html";

        // When
        boolean result = validator.isValid(validUrl);

        // Then
        assertTrue(result);
    }

    @Test
    void testInvalidUrl_WrongDomain() {
        // Given
        String invalidUrl = "https://example.com/s/12345.html";

        // When
        boolean result = validator.isValid(invalidUrl);

        // Then
        assertFalse(result);
    }

    @Test
    void testInvalidUrl_WrongProtocol() {
        // Given
        String invalidUrl = "http://ramendb.supleks.jp/s/12345.html";

        // When
        boolean result = validator.isValid(invalidUrl);

        // Then
        assertFalse(result);
    }

    @Test
    void testInvalidUrl_WrongPath() {
        // Given
        String invalidUrl = "https://ramendb.supleks.jp/r/12345.html";

        // When
        boolean result = validator.isValid(invalidUrl);

        // Then
        assertFalse(result);
    }

    @Test
    void testInvalidUrl_NoExtension() {
        // Given
        String invalidUrl = "https://ramendb.supleks.jp/s/12345";

        // When
        boolean result = validator.isValid(invalidUrl);

        // Then
        assertFalse(result);
    }

    @Test
    void testInvalidUrl_NotNumeric() {
        // Given
        String invalidUrl = "https://ramendb.supleks.jp/s/abc.html";

        // When
        boolean result = validator.isValid(invalidUrl);

        // Then
        assertFalse(result);
    }

    @Test
    void testEmptyUrl() {
        // Given
        String emptyUrl = "";

        // When
        boolean result = validator.isValid(emptyUrl);

        // Then
        assertTrue(result); // 空のURLは有効として扱う
    }

    @Test
    void testNullUrl() {
        // Given
        String nullUrl = null;

        // When
        boolean result = validator.isValid(nullUrl);

        // Then
        assertTrue(result); // nullは有効として扱う
    }

    @Test
    void testUrlWithWhitespace() {
        // Given
        String urlWithWhitespace = "  https://ramendb.supleks.jp/s/12345.html  ";

        // When
        boolean result = validator.isValid(urlWithWhitespace);

        // Then
        assertTrue(result); // trimされて有効
    }

    @Test
    void testIsValidNonEmpty_WithValidUrl() {
        // Given
        String validUrl = "https://ramendb.supleks.jp/s/12345.html";

        // When
        boolean result = validator.isValidNonEmpty(validUrl);

        // Then
        assertTrue(result);
    }

    @Test
    void testIsValidNonEmpty_WithEmptyUrl() {
        // Given
        String emptyUrl = "";

        // When
        boolean result = validator.isValidNonEmpty(emptyUrl);

        // Then
        assertFalse(result); // 空は無効
    }

    @Test
    void testIsValidNonEmpty_WithNullUrl() {
        // Given
        String nullUrl = null;

        // When
        boolean result = validator.isValidNonEmpty(nullUrl);

        // Then
        assertFalse(result); // nullは無効
    }
}
