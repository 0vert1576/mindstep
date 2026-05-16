package com.mindstep.controller;

import com.mindstep.model.Usuario;
import com.mindstep.service.AuthService;
import com.mindstep.util.AlertUtil;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class LoginController {
    @FXML private TextField txtCorreo;
    @FXML private PasswordField txtContrasena;

    private final AuthService authService = new AuthService();

    @FXML
    private void iniciarSesion() {
        String correo = txtCorreo.getText();
        String contrasena = txtContrasena.getText();

        if (correo.isEmpty() || contrasena.isEmpty()) {
            AlertUtil.mostrarError("Error", "Todos los campos son obligatorios.");
            return;
        }

        Usuario usuario = authService.login(correo, contrasena);
        if (usuario != null) {
            abrirDashboard(usuario);
        } else {
            AlertUtil.mostrarError("Error", "Credenciales incorrectas.");
        }
    }

    @FXML
    private void irARegistro() {
        try {
            Parent root = FXMLLoader.load(getClass().getResource("/com.mindstep.views/registro-view.fxml"));
            Stage stage = (Stage) txtCorreo.getScene().getWindow();
            stage.setScene(new Scene(root, 400, 500));
            stage.setTitle("MindStep - Registro");
        } catch (Exception e) {
            AlertUtil.mostrarError("Error", "No se pudo cargar la pantalla de registro.");
        }
    }

    private void abrirDashboard(Usuario usuario) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com.mindstep.views/dashboard-view.fxml"));
            Parent root = loader.load();
            DashboardController controller = loader.getController();
            controller.setUsuario(usuario);
            Stage stage = (Stage) txtCorreo.getScene().getWindow();
            stage.setScene(new Scene(root, 800, 600));
            stage.setTitle("MindStep - Dashboard");
        } catch (Exception e) {
            AlertUtil.mostrarError("Error", "No se pudo cargar el dashboard.");
        }
    }
}