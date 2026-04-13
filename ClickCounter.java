package com.example.week12_gradedlab;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

public class ClickCounter extends Application {

    private int count = 0;

    @Override
    public void start(Stage primaryStage) {

        Label countLabel = new Label("Clicks: 0");
        countLabel.setFont(Font.font("System", FontWeight.BOLD, 24));


        Button clickButton = new Button("Click me!");


        clickButton.setOnAction(e -> {
            count++;
            countLabel.setText("Clicks: " + count);
        });


        VBox root = new VBox(20); // Spacing 20
        root.setPadding(new Insets(30)); // Padding 30
        root.setAlignment(Pos.CENTER); // Centered
        root.getChildren().addAll(countLabel, clickButton);


        Scene scene = new Scene(root, 300, 200);
        primaryStage.setTitle("Click Counter");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}