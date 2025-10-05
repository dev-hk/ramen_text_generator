package com.example.ramen.service;

import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;

import java.io.IOException;
import java.util.List;
import java.util.Objects;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * RamenDBのURLからデータを取得するサービスクラス
 */
public class RamenDataFetcher {

    private static final Pattern STATION_PATTERN = Pattern.compile("『([^』]+)』");

    /**
     * 指定されたURLからラーメン情報を取得する
     *
     * @param url RamenDBのURL
     * @return ラーメン店の情報
     * @throws RamenDataFetchException データ取得に失敗した場合
     */
    public RamenShopData fetchData(String url) throws RamenDataFetchException {
        try {
            // HTMLを取得
            Document doc = Jsoup.connect(url).get();

            // shop-data-tableから情報を取得
            Element table = doc.getElementById("shop-data-table");
            if (table == null) {
                throw new RamenDataFetchException("shop-data-tableが見つかりません: " + url);
            }

            // 店名を取得
            String shopName = extractShopName(table);
            if (shopName == null) {
                throw new RamenDataFetchException("店名が見つかりません: " + url);
            }

            // 最寄り駅を取得
            String station = extractStation(table);
            if (station == null) {
                throw new RamenDataFetchException("最寄り駅が見つかりません: " + url);
            }

            return new RamenShopData(shopName, station);

        } catch (IOException e) {
            throw new RamenDataFetchException("URL取得エラー: " + url, e);
        }
    }

    /**
     * テーブルから店名を抽出
     */
    private String extractShopName(Element table) {
        Elements rows = table.select("tr");
        for (Element row : rows) {
            Element th = row.selectFirst("th");
            if (th != null && "店名".equals(th.text())) {
                Element td = row.selectFirst("td");
                if (td != null) {
                    Element strong = td.selectFirst("strong");
                    return strong != null ? strong.text() : td.text();
                }
            }
        }
        return null;
    }

    /**
     * テーブルから最寄り駅を抽出（『』で囲まれた部分）
     * 駅名の末尾に「駅」が付いている場合は除去する
     */
    private String extractStation(Element table) {
        Elements rows = table.select("tr");
        for (Element row : rows) {
            Element th = row.selectFirst("th");
            if (th != null && "アクセス".equals(th.text())) {
                Element td = row.selectFirst("td");
                if (td != null) {
                    String accessText = td.text();
                    Matcher matcher = STATION_PATTERN.matcher(accessText);
                    if (matcher.find()) {
                        String station = matcher.group(1);
                        // 末尾の「駅」を除去
                        if (station != null && station.endsWith("駅")) {
                            return station.substring(0, station.length() - 1);
                        }
                        return station;
                    }
                }
            }
        }
        return null;
    }

    /**
     * 複数のURLから一括でデータを取得する
     *
     * @param urls RamenDBのURLリスト
     * @return 各URLごとのラーメン店情報のリスト（エラーがあった場合はスキップ）
     */
    public List<RamenShopData> fetchMultipleData(List<String> urls) {
        return urls.stream()
                .map(url -> {
                    try {
                        return fetchData(url);
                    } catch (RamenDataFetchException e) {
                        // エラーログを出力してnullを返す
                        System.err.println("データ取得エラー: " + e.getMessage());
                        return null;
                    }
                })
                .filter(Objects::nonNull)  // エラーで取得できなかったものを除外
                .toList();
    }

    /**
     * 複数のURLから一括でデータを取得する（エラー情報付き）
     *
     * @param urls RamenDBのURLリスト
     * @return 取得結果（成功データとエラー情報）
     */
    public FetchResult fetchMultipleDataWithErrors(List<String> urls) {
        FetchResult result = new FetchResult();

        for (String url : urls) {
            try {
                RamenShopData data = fetchData(url);
                result.addSuccess(data);
            } catch (RamenDataFetchException e) {
                // エラーログを出力
                System.err.println("データ取得エラー: " + e.getMessage());
                result.addError("URL: " + url + "\nエラー: " + e.getMessage());
            }
        }

        return result;
    }
}
