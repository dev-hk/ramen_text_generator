package com.example.ramen.service;

/**
 * ラーメン店の情報を表すデータモデル
 */
public class RamenShopData {
    private final String name;
    private final String station;

    public RamenShopData(String name, String station) {
        this.name = name;
        this.station = station;
    }

    public String getName() {
        return name;
    }

    public String getStation() {
        return station;
    }

    @Override
    public String toString() {
        return "RamenShopData{name='" + name + "', station='" + station + "'}";
    }
}
