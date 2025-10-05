package com.example.ramen.service;

/**
 * ラーメン店データの取得時に発生する例外
 */
public class RamenDataFetchException extends Exception {
    public RamenDataFetchException(String message) {
        super(message);
    }

    public RamenDataFetchException(String message, Throwable cause) {
        super(message, cause);
    }
}
