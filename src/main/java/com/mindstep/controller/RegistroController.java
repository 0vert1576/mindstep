package com.mindstep.controller;

import com.mindstep.service.AuthService;
import com.mindstep.util.AlertUtil;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class RegistroController {
    @FXML private TextField txtNombre;
    @FXML private TextField txtCorreo;
    @FXML private PasswordField txtContraseña;
    @FXML private PasswordField txtConfirmarContraseña;

    private final AuthService authService = new AuthService();

    @FXML
    private void registrar() {
        String nombre = txtNombre.getText();
        String correo = txtCorreo.getText();
        String contraseña = txtContraseña.getText();
        String confirmar = txtConfirmarContraseña.getText();

        if (nombre.isEmpty() || correo.isEmpty() || contraseña.isEmpty()) {
            AlertUtil.mostrarError("Error", "Todos los campos son obligatorios.");
            return;
        }

        if (!contraseña.equals(confirmar)) {
            AlertUtil.mostrarError("Error", "Las contraseñas no coinciden.");
            return;
        }

        int id = authService.registrar(nombre, correo, contraseña);
        if (id > 0) {
            AlertUtil.mostrarInfo("Éxito", "Registro exitoso. Ahora inicia sesión.");
            volverLogin();
        } else {
            AlertUtil.mostrarError("Error", "El correo ya está registrado.");
        }
    }

    @FXML
    private void volverLogin() {
        try {
            Parent root = FXMLLoader.load(getClass().getResource("/com.mindstep.views/login-view.fxml"));
            Stage stage = (Stage) txtNombre.getScene().getWindow();
            stage.setScene(new Scene(root, 400, 500));
            stage.setTitle("MindStep - Login");
        } catch (Exception e) {
            AlertUtil.mostrarError("Error", "No se pudo volver al login.");
        }
    }
}