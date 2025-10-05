package com.example.ramen.ui;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.TextArea;
import javafx.scene.input.Clipboard;
import javafx.scene.input.ClipboardContent;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;

public class TextOutputPanel extends VBox {
    private final TextArea textArea;

    public TextOutputPanel() {
        super(5);

        // テキストエリア
        textArea = new TextArea();
        textArea.setWrapText(true);
        textArea.setPrefHeight(300);
        textArea.setText("デフォルトの文章がここに入ります。\nURLの内容に応じて文章が変更されます。");
        VBox.setVgrow(textArea, Priority.ALWAYS);

        // コピーボタン
        Button copyButton = new Button("コピー");
        copyButton.setOnAction(e -> copyToClipboard());

        HBox copyButtonBox = new HBox(copyButton);
        copyButtonBox.setAlignment(Pos.CENTER_RIGHT);
        copyButtonBox.setPadding(new Insets(5, 0, 0, 0));

        this.getChildren().addAll(textArea, copyButtonBox);
    }

    private void copyToClipboard() {
        Clipboard clipboard = Clipboard.getSystemClipboard();
        ClipboardContent content = new ClipboardContent();
        content.putString(textArea.getText());
        clipboard.setContent(content);
    }

    public void setText(String text) {
        textArea.setText(text);
    }

    public String getText() {
        return textArea.getText();
    }
}
