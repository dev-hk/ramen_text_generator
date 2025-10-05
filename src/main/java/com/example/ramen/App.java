package com.example.ramen;

import com.example.ramen.service.FetchResult;
import com.example.ramen.service.RamenDataFetcher;
import com.example.ramen.service.TextGenerator;
import com.example.ramen.ui.TextOutputPanel;
import com.example.ramen.ui.UrlInputPanel;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.util.List;

public class App extends Application {

    @Override
    public void start(Stage stage) {
        // メインレイアウト
        VBox root = new VBox(10);
        root.setPadding(new Insets(10));

        // サービスの初期化
        RamenDataFetcher fetcher = new RamenDataFetcher();
        TextGenerator generator = new TextGenerator();

        // UIコンポーネントの初期化
        UrlInputPanel urlInputPanel = new UrlInputPanel();
        TextOutputPanel textOutputPanel = new TextOutputPanel();

        // 文章生成ボタンのアクション
        urlInputPanel.setOnGenerateAction(() -> {
            List<String> validUrls = urlInputPanel.getValidUrls();
            if (!validUrls.isEmpty()) {
                // 各URLからデータを取得（エラー情報付き）
                FetchResult result = fetcher.fetchMultipleDataWithErrors(validUrls);

                // テキストを生成して表示
                String generatedText = generator.generateText(result.getSuccessData());
                textOutputPanel.setText(generatedText);

                // エラーがあればダイアログを表示
                if (result.hasErrors()) {
                    showErrorDialog(result);
                }
            }
        });

        // 全体を組み立て
        root.getChildren().addAll(urlInputPanel, textOutputPanel);

        Scene scene = new Scene(root, 800, 600);

        // CSSを適用
        scene.getStylesheets().add(getClass().getResource("/style.css").toExternalForm());

        stage.setTitle("Ramen Application");
        stage.setScene(scene);
        stage.show();
    }

    /**
     * エラーダイアログを表示する
     *
     * @param result データ取得結果
     */
    private void showErrorDialog(FetchResult result) {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle("データ取得エラー");
        alert.setHeaderText(String.format(
            "一部のURLからデータを取得できませんでした\n成功: %d件 / 失敗: %d件",
            result.getSuccessCount(),
            result.getErrorCount()
        ));

        // エラー詳細を作成
        StringBuilder errorDetails = new StringBuilder();
        for (String error : result.getErrors()) {
            errorDetails.append(error).append("\n\n");
        }
        alert.setContentText(errorDetails.toString());

        // ダイアログのサイズを調整
        alert.getDialogPane().setPrefWidth(600);

        alert.showAndWait();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
