package com.example.ramen.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class TextGeneratorTest {

    private TextGenerator generator;

    @BeforeEach
    void setUp() {
        generator = new TextGenerator();
    }

    @Test
    void testGenerateText_WithEmptyList() {
        // Given
        List<RamenShopData> emptyList = new ArrayList<>();

        // When
        String result = generator.generateText(emptyList);

        // Then
        assertNotNull(result);
        assertTrue(result.contains("デフォルトの文章"));
    }

    @Test
    void testGenerateText_WithNullList() {
        // Given
        List<RamenShopData> nullList = null;

        // When
        String result = generator.generateText(nullList);

        // Then
        assertNotNull(result);
        assertTrue(result.contains("デフォルトの文章"));
    }

    @Test
    void testGenerateText_WithSingleShop() {
        // Given
        List<RamenShopData> dataList = List.of(
            new RamenShopData("ラーメン二郎", "三田")
        );

        // When
        String result = generator.generateText(dataList);

        // Then
        assertNotNull(result);
        assertTrue(result.contains("ここ2ヶ月で食べたラーメン"));
        assertTrue(result.contains("1. ラーメン二郎(三田)"));
        assertTrue(result.contains("#麺スタグラム"));
    }

    @Test
    void testGenerateText_WithMultipleShops() {
        // Given
        List<RamenShopData> dataList = List.of(
            new RamenShopData("ラーメン二郎", "三田"),
            new RamenShopData("一蘭", "渋谷"),
            new RamenShopData("天下一品", "新宿")
        );

        // When
        String result = generator.generateText(dataList);

        // Then
        assertNotNull(result);
        assertTrue(result.contains("1. ラーメン二郎(三田)"));
        assertTrue(result.contains("2. 一蘭(渋谷)"));
        assertTrue(result.contains("3. 天下一品(新宿)"));
        assertTrue(result.contains("#麺スタグラム"));
    }

    @Test
    void testGenerateText_ContainsHeader() {
        // Given
        List<RamenShopData> dataList = List.of(
            new RamenShopData("ラーメン二郎", "三田")
        );

        // When
        String result = generator.generateText(dataList);

        // Then
        assertTrue(result.startsWith("ここ2ヶ月で食べたラーメンをまとめてみるシリーズ第n弾です。"));
    }

    @Test
    void testGenerateText_ContainsFooter() {
        // Given
        List<RamenShopData> dataList = List.of(
            new RamenShopData("ラーメン二郎", "三田")
        );

        // When
        String result = generator.generateText(dataList);

        // Then
        assertTrue(result.endsWith("#麺スタグラム"));
    }

    @Test
    void testGenerateText_NumberOfPlaceholders() {
        // Given
        List<RamenShopData> dataList = List.of(
            new RamenShopData("ラーメン二郎", "三田"),
            new RamenShopData("一蘭", "渋谷")
        );

        // When
        String result = generator.generateText(dataList);

        // Then
        // プレースホルダー（"1.", "2."など）が2回ずつ現れることを確認
        int count1 = result.split("1\\.", -1).length - 1;
        int count2 = result.split("2\\.", -1).length - 1;

        assertEquals(2, count1); // リスト部分と詳細セクション
        assertEquals(2, count2);
    }

    @Test
    void testGenerateText_WithSpecialCharacters() {
        // Given
        List<RamenShopData> dataList = List.of(
            new RamenShopData("ラーメン「二郎」", "三田・品川")
        );

        // When
        String result = generator.generateText(dataList);

        // Then
        assertTrue(result.contains("ラーメン「二郎」"));
        assertTrue(result.contains("三田・品川"));
    }
}
