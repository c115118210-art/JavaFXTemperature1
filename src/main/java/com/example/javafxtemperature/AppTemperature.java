package com.example.javafxtemperature;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

public class AppTemperature extends Application {

    @Override
    public void start(Stage stage) {
        GridPane grid = new GridPane();
        grid.setAlignment(Pos.CENTER);
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setPadding(new Insets(20));

        Label lblInput = new Label("攝氏溫度 (°C)：");
        TextField txtCelsius = new TextField();
        Button btnConvert = new Button("換算");
        Label lblResult = new Label("請輸入溫度後按換算");

        grid.add(lblInput, 0, 0);
        grid.add(txtCelsius, 1, 0);
        grid.add(btnConvert, 1, 1);
        grid.add(lblResult, 0, 2, 2, 1);

        Temperature temp = new Temperature();

        btnConvert.setOnAction(e -> {
            try {
                double c = Double.parseDouble(txtCelsius.getText());
                temp.setCelsius(c);
                double f = temp.toFahrenheit();
                String feeling = temp.suggest();
                lblResult.setText(String.format("%.1f °F，%s", f, feeling));
            } catch (NumberFormatException ex) {
                lblResult.setText("請輸入數字！");
            }
        });

        Scene scene = new Scene(grid, 360, 200);
        scene.getStylesheets().add(getClass().getResource("/style.css").toExternalForm());

        stage.setTitle("溫度換算器");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}
