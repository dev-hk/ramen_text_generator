package com.example.ramen.service;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class RamenShopDataTest {

    @Test
    void testConstructorAndGetters() {
        // Given
        String name = "ラーメン二郎";
        String station = "三田";

        // When
        RamenShopData data = new RamenShopData(name, station);

        // Then
        assertEquals(name, data.getName());
        assertEquals(station, data.getStation());
    }

    @Test
    void testToString() {
        // Given
        RamenShopData data = new RamenShopData("一蘭", "渋谷");

        // When
        String result = data.toString();

        // Then
        assertTrue(result.contains("一蘭"));
        assertTrue(result.contains("渋谷"));
    }

    @Test
    void testWithNullValues() {
        // Given & When
        RamenShopData data = new RamenShopData(null, null);

        // Then
        assertNull(data.getName());
        assertNull(data.getStation());
    }

    @Test
    void testWithEmptyStrings() {
        // Given
        RamenShopData data = new RamenShopData("", "");

        // When & Then
        assertEquals("", data.getName());
        assertEquals("", data.getStation());
    }
}
