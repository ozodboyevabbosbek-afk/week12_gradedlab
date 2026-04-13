package com.example.week12_gradedlab;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;

public class KeyboardMove extends Application {

    private double x = 220;
    private double y = 180;
    private final double WIDTH = 60;
    private final double HEIGHT = 40;
    private final double PANE_WIDTH = 500;
    private final double PANE_HEIGHT = 400;

    @Override
    public void start(Stage primaryStage) {

        Pane gamePane = new Pane();
        Rectangle rect = new Rectangle(x, y, WIDTH, HEIGHT);
        rect.setFill(Color.BLUE);
        gamePane.getChildren().add(rect);


        TextField posField = new TextField(String.format("X: %.0f Y: %.0f", x, y));
        posField.setEditable(false);
        posField.setFocusTraversable(false);

        BorderPane root = new BorderPane();
        root.setCenter(gamePane);
        root.setBottom(posField);

        Scene scene = new Scene(root, PANE_WIDTH, PANE_HEIGHT + 30);


        scene.setOnKeyPressed(e -> {
            switch (e.getCode()) {
                case UP:    y = Math.max(0, y - 10); break;
                case DOWN:  y = Math.min(PANE_HEIGHT - HEIGHT, y + 10); break;
                case LEFT:  x = Math.max(0, x - 10); break;
                case RIGHT: x = Math.min(PANE_WIDTH - WIDTH, x + 10); break;
                default: return; // Ignore other keys
            }


            rect.setX(x);
            rect.setY(y);
            posField.setText(String.format("X: %.0f Y: %.0f", x, y));
        });

        primaryStage.setTitle("Keyboard Move");
        primaryStage.setScene(scene);
        primaryStage.show();

        root.requestFocus();
    }

    public static void main(String[] args) {
        launch(args);
    }
}