package com.example.ramen.service;

import java.util.List;

/**
 * 取得したラーメン情報から出力テキストを生成するサービスクラス
 */
public class TextGenerator {

    /**
     * ラーメン情報のリストから最終的な出力テキストを生成する
     *
     * @param dataList ラーメン店情報のリスト
     * @return 生成されたテキスト
     */
    public String generateText(List<RamenShopData> dataList) {
        if (dataList == null || dataList.isEmpty()) {
            return "デフォルトの文章がここに入ります。\nURLの内容に応じて文章が変更されます。";
        }

        StringBuilder sb = new StringBuilder();
        sb.append("ここ2ヶ月で食べたラーメンをまとめてみるシリーズ第n弾です。\n\n");

        // 店舗リストを出力
        for (int i = 0; i < dataList.size(); i++) {
            RamenShopData data = dataList.get(i);
            sb.append(String.format("%d. %s", i + 1, data.getName()));
            sb.append(String.format("(%s)", data.getStation()));
            if (i != dataList.size() - 1) {
                sb.append("\n");
            }
        }

        // 各店舗の詳細セクションのプレースホルダー
        for (int i = 0; i < dataList.size(); i++) {
            sb.append("\n\n");
            sb.append(String.format("%d.", i + 1));
        }

        sb.append("\n\n");
        sb.append("#麺スタグラム");

        return sb.toString();
    }

}
