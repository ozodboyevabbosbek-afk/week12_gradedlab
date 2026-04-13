package com.example.week12_gradedlab;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

import java.util.Random;

public class MouseCoords extends Application {

    @Override
    public void start(Stage primaryStage) {

        StackPane coloredPane = new StackPane();
        coloredPane.setPrefSize(400, 300);
        coloredPane.setStyle("-fx-background-color: lightblue;");

        Label coordLabel = new Label("Move the mouse over the pane");

        coloredPane.setOnMouseMoved(e -> {
            coordLabel.setText(String.format("X: %.1f Y: %.1f", e.getX(), e.getY()));
        });

        Random rand = new Random();
        coloredPane.setOnMouseClicked(e -> {
            int r = rand.nextInt(256);
            int g = rand.nextInt(256);
            int b = rand.nextInt(256);
            coloredPane.setStyle(String.format("-fx-background-color: rgb(%d,%d,%d);", r, g, b));
        });

        coloredPane.setOnMouseExited(e -> {
            coordLabel.setText("Move the mouse over the pane");
        });

        BorderPane root = new BorderPane();
        root.setCenter(coloredPane);
        root.setBottom(coordLabel);

        Scene scene = new Scene(root);
        primaryStage.setTitle("Mouse Tracker");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}