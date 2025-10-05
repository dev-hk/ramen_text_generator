package com.example.ramen.ui;

import com.example.ramen.validation.UrlValidator;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

import java.util.ArrayList;
import java.util.List;

public class UrlInputPanel extends VBox {
    private static final int MAX_URL_FIELDS = 15;
    private static final int INITIAL_URL_FIELDS = 5;

    private final List<TextField> urlFields = new ArrayList<>();
    private final VBox urlContainer;
    private final Button addButton;
    private final Button removeButton;
    private final Button generateButton;
    private final Label errorLabel;
    private final UrlValidator urlValidator;
    private Runnable onGenerateAction;

    public UrlInputPanel() {
        super(5);

        this.urlValidator = new UrlValidator();

        // エラーメッセージラベル
        errorLabel = new Label();
        errorLabel.setStyle("-fx-text-fill: red; -fx-font-weight: bold;");
        errorLabel.setVisible(false);
        errorLabel.setManaged(false);

        // URL入力フォームエリア
        urlContainer = new VBox(5);
        urlContainer.setPadding(new Insets(10));

        // +ボタンと-ボタン
        addButton = new Button("+");
        addButton.setOnAction(e -> addUrlField());

        removeButton = new Button("-");
        removeButton.setOnAction(e -> removeUrlField());
        removeButton.setDisable(true);

        // 文章生成ボタン
        generateButton = new Button("文章生成");
        generateButton.setOnAction(e -> {
            if (onGenerateAction != null) {
                onGenerateAction.run();
            }
        });

        // 初期URLフィールド
        for (int i = 0; i < INITIAL_URL_FIELDS; i++) {
            addUrlField();
        }

        HBox buttonBox = new HBox(10, addButton, removeButton, generateButton);
        buttonBox.setAlignment(Pos.CENTER_LEFT);
        buttonBox.setPadding(new Insets(5, 0, 5, 0));

        // URLエリアをスクロール可能に
        ScrollPane urlScrollPane = new ScrollPane(urlContainer);
        urlScrollPane.setFitToWidth(true);
        urlScrollPane.setPrefHeight(200);

        // パネルに追加
        this.getChildren().addAll(errorLabel, urlScrollPane, buttonBox);
    }

    private void addUrlField() {
        if (urlFields.size() >= MAX_URL_FIELDS) {
            addButton.setDisable(true);
            return;
        }

        TextField urlField = new TextField();
        urlField.setPromptText("https://ramendb.supleks.jp/s/[0-9].html");
        urlField.setPrefWidth(700);

        // URLが変更されるたびにバリデーション
        urlField.textProperty().addListener((observable, oldValue, newValue) -> validateUrls());

        urlFields.add(urlField);
        urlContainer.getChildren().add(urlField);

        if (urlFields.size() >= MAX_URL_FIELDS) {
            addButton.setDisable(true);
        }

        if (urlFields.size() > 1) {
            removeButton.setDisable(false);
        }
    }

    private void removeUrlField() {
        if (urlFields.isEmpty()) {
            return;
        }

        int lastIndex = urlFields.size() - 1;
        TextField lastField = urlFields.remove(lastIndex);
        urlContainer.getChildren().remove(lastField);

        if (urlFields.size() <= 1) {
            removeButton.setDisable(true);
        }

        if (urlFields.size() < MAX_URL_FIELDS) {
            addButton.setDisable(false);
        }

        validateUrls();
    }

    private void validateUrls() {
        List<String> invalidUrls = new ArrayList<>();

        for (int i = 0; i < urlFields.size(); i++) {
            String url = urlFields.get(i).getText().trim();
            if (!url.isEmpty() && !urlValidator.isValid(url)) {
                invalidUrls.add("フォーム" + (i + 1));
            }
        }

        if (invalidUrls.isEmpty()) {
            errorLabel.setVisible(false);
            errorLabel.setManaged(false);
            generateButton.setDisable(false);
        } else {
            errorLabel.setText("エラー: " + String.join(", ", invalidUrls) + " のURLの形式が正しくありません");
            errorLabel.setVisible(true);
            errorLabel.setManaged(true);
            generateButton.setDisable(true);
        }
    }

    public List<String> getValidUrls() {
        List<String> validUrls = new ArrayList<>();
        for (TextField field : urlFields) {
            String url = field.getText().trim();
            if (!url.isEmpty() && urlValidator.isValid(url)) {
                validUrls.add(url);
            }
        }
        return validUrls;
    }

    public void setOnGenerateAction(Runnable action) {
        this.onGenerateAction = action;
    }
}
