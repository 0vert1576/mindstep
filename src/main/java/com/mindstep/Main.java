package com.mindstep;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import com.mindstep.config.DatabaseConnection;

public class Main extends Application {

    @Override
    public void start(Stage primaryStage) {
        try {
            // Verificar conexión a base de datos
            DatabaseConnection.getConnection();

            Parent root = FXMLLoader.load(getClass().getResource("/com.mindstep.views/login-view.fxml"));
            primaryStage.setTitle("MindStep - Aprendizaje Gamificado");
            primaryStage.setScene(new Scene(root, 400, 500));
            primaryStage.show();
        } catch (Exception e) {
            System.err.println("Error al iniciar la aplicación: " + e.getMessage());
            e.printStackTrace();
        }
    }

    @Override
    public void stop() {
        DatabaseConnection.closeConnection();
    }

    public static void main(String[] args) {
        launch(args);
    }
}