package com.example.ramen.validation;

import java.util.regex.Pattern;

public class UrlValidator {
    private static final Pattern URL_PATTERN = Pattern.compile("^https://ramendb\\.supleks\\.jp/s/\\d+\\.html$");

    public boolean isValid(String url) {
        if (url == null || url.trim().isEmpty()) {
            return true; // 空のURLは有効とする
        }
        return URL_PATTERN.matcher(url.trim()).matches();
    }

    public boolean isValidNonEmpty(String url) {
        if (url == null || url.trim().isEmpty()) {
            return false;
        }
        return URL_PATTERN.matcher(url.trim()).matches();
    }
}
