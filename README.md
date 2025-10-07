# Ramen Text Generator

RamenDBから複数のラーメン店情報を取得し、SNS投稿用のテキストを生成するJavaFXアプリケーション

## 概要

このアプリケーションは、RamenDB（ラーメンデータベース）のURLからラーメン店の情報（店名・最寄り駅）をスクレイピングし、ブログやSNS投稿用のフォーマット済みテキストを自動生成します。
使ったことのない技術要素の学習目的で1,2日で作ったアプリです。

## 主な機能

- **複数URL対応**: 複数のRamenDB URLから一括でデータを取得
- **URL検証**: 入力されたURLの形式を自動検証
- **データ取得**: Jsoupを使用したHTMLスクレイピング
- **テキスト生成**: 取得したデータから「ラーメンまとめ」形式のテキストを自動生成
- **エラーハンドリング**: 取得失敗時のエラー情報表示

## 必要要件

- Java 21以上
- Gradle 7.0以上

## 依存ライブラリ

- JavaFX 21 (UI)
- Jsoup 1.18.1 (HTMLパース)
- JUnit Jupiter 5.10.0 (テスト)

## セットアップ

### リポジトリのクローン

```bash
git clone https://github.com/dev-hk/ramen_text_generator.git
cd ramen_text_generator
```

### ビルド

```bash
./gradlew build
```

### 実行

```bash
./gradlew run
```

## 使い方

1. アプリケーションを起動
2. テキストエリアに RamenDB の URL を入力（1行に1つ）
   - 例: `https://ramendb.supleks.jp/s/12345.html`
3. 「生成」ボタンをクリック
4. 生成されたテキストが下部のテキストエリアに表示されます
5. エラーがあった場合は、ダイアログでエラー詳細を確認できます

## プロジェクト構成

```
src/main/java/com/example/ramen/
├── App.java                          # メインアプリケーションクラス
├── service/
│   ├── RamenDataFetcher.java        # データ取得サービス
│   ├── RamenShopData.java           # ラーメン店データモデル
│   ├── TextGenerator.java           # テキスト生成サービス
│   ├── FetchResult.java             # 取得結果（成功/失敗情報）
│   └── RamenDataFetchException.java # データ取得例外
├── ui/
│   ├── UrlInputPanel.java           # URL入力UI
│   └── TextOutputPanel.java         # テキスト出力UI
└── validation/
    └── UrlValidator.java            # URL検証ロジック
```

## テスト

```bash
./gradlew test
```

## 技術スタック

- **言語**: Java 21
- **UIフレームワーク**: JavaFX 21
- **ビルドツール**: Gradle
- **HTMLパーサー**: Jsoup
- **テストフレームワーク**: JUnit 5

## ライセンス

MIT License

## 作者

dev-hk
