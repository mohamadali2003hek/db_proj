package com.example.portmanagementsystem;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Main extends Application {

    @Override
    public void start(Stage stage) throws Exception {
        FXMLLoader loader = new FXMLLoader(
                getClass().getResource("/com/example/portmanagementsystem/view/ships.fxml")
        );
        stage.setScene(new Scene(loader.load(), 600, 400));
        stage.setTitle("Port Management System");
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}
