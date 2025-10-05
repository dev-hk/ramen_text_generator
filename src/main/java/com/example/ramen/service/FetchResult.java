package com.example.ramen.service;

import java.util.ArrayList;
import java.util.List;

/**
 * データ取得結果を保持するクラス
 */
public class FetchResult {
    private final List<RamenShopData> successData;
    private final List<String> errors;

    public FetchResult() {
        this.successData = new ArrayList<>();
        this.errors = new ArrayList<>();
    }

    public void addSuccess(RamenShopData data) {
        successData.add(data);
    }

    public void addError(String error) {
        errors.add(error);
    }

    public List<RamenShopData> getSuccessData() {
        return successData;
    }

    public List<String> getErrors() {
        return errors;
    }

    public boolean hasErrors() {
        return !errors.isEmpty();
    }

    public int getSuccessCount() {
        return successData.size();
    }

    public int getErrorCount() {
        return errors.size();
    }
}
