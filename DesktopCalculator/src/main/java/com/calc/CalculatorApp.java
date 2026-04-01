package com.calc;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.StackPane;
import javafx.scene.web.WebEngine;
import javafx.scene.web.WebView;
import javafx.stage.Stage;

public class CalculatorApp extends Application {
    @Override
    public void start(Stage primaryStage) {
        WebView webView = new WebView();
        WebEngine webEngine = webView.getEngine();
        
        // Load your local HTML file
        String url = getClass().getResource("/Calculator.html").toExternalForm();
        webEngine.load(url);

        StackPane root = new StackPane();
        root.getChildren().add(webView);

        // Setting window size to match your 463px CSS width + a little padding
        Scene scene = new Scene(root, 478, 375);

        primaryStage.setTitle("Scientific Calculator");
        primaryStage.setScene(scene);
        primaryStage.setResizable(false);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}