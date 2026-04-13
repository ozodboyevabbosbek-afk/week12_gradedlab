package com.example.week12_gradedlab;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;

public class SimpleCalc extends Application {

    @Override
    public void start(Stage primaryStage) {

        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setPadding(new Insets(20));
        grid.setAlignment(Pos.CENTER);

        TextField num1Field = new TextField();
        TextField num2Field = new TextField();

        grid.add(new Label("Number 1:"), 0, 0);
        grid.add(num1Field, 1, 0);
        grid.add(new Label("Number 2:"), 0, 1);
        grid.add(num2Field, 1, 1);

        TextField resultField = new TextField();
        resultField.setEditable(false);
        grid.add(new Label("Result:"), 0, 2);
        grid.add(resultField, 1, 2);

        // Buttons
        Button calcButton = new Button("Calculate");
        Button clearButton = new Button("Clear");
        HBox buttonBox = new HBox(10, calcButton, clearButton);
        grid.add(buttonBox, 1, 3);

        calcButton.setOnAction(e -> {
            try {
                double val1 = Double.parseDouble(num1Field.getText());
                double val2 = Double.parseDouble(num2Field.getText());
                double sum = val1 + val2;

                resultField.setText(String.format("Sum: %.2f", sum));
            } catch (NumberFormatException ex) {
                resultField.setText("Invalid input!");
            }
        });
        clearButton.setOnAction(e -> {
            num1Field.clear();
            num2Field.clear();
            resultField.clear();
        });

        Scene scene = new Scene(grid, 350, 250);
        primaryStage.setTitle("Simple Calculator");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}