package com.example.week12_gradedlab;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.stage.Stage;

public class DraggableCircle extends Application {


    private double offsetX;
    private double offsetY;

    @Override
    public void start(Stage primaryStage) {

        Pane root = new Pane();
        Circle circle = new Circle(40, Color.CORAL);


        circle.setCenterX(250);
        circle.setCenterY(200);


        circle.setOnMousePressed(e -> {
            offsetX = e.getSceneX() - circle.getCenterX();
            offsetY = e.getSceneY() - circle.getCenterY();
        });


        circle.setOnMouseDragged(e -> {
            circle.setCenterX(e.getSceneX() - offsetX);
            circle.setCenterY(e.getSceneY() - offsetY);

            circle.setFill(Color.TOMATO);
        });


        circle.setOnMouseReleased(e -> {
            circle.setFill(Color.CORAL);
        });

        root.getChildren().add(circle);

        Scene scene = new Scene(root, 500, 400);
        primaryStage.setTitle("Draggable Circle");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}