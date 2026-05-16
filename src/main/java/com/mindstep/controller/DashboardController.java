package com.mindstep.controller;

import com.mindstep.model.Usuario;
import com.mindstep.util.AlertUtil;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.stage.Stage;

public class DashboardController {
    @FXML private Label lblNombreUsuario;
    @FXML private Label lblNivel;
    @FXML private Label lblXP;

    private Usuario usuario;

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
        lblNombreUsuario.setText("Bienvenido, " + usuario.getNombre());
        lblNivel.setText("Nivel: " + usuario.getNivel());
        lblXP.setText("XP: " + usuario.getXpTotal());
    }

    @FXML
    private void irACrearTema() {
        abrirVentana("crear-tema-view.fxml", "MindStep - Crear Tema");
    }

    @FXML
    private void irACrearPregunta() {
        abrirVentana("crear-pregunta-view.fxml", "MindStep - Crear Pregunta");
    }

    @FXML
    private void irASesionEstudio() {
        abrirVentana("sesion-estudio-view.fxml", "MindStep - Sesión de Estudio");
    }

    @FXML
    private void irAEstadisticas() {
        abrirVentana("estadisticas-view.fxml", "MindStep - Estadísticas");
    }

    @FXML
    private void irARecompensas() {
        abrirVentana("recompensas-view.fxml", "MindStep - Recompensas");
    }

    @FXML
    private void cerrarSesion() {
        try {
            Parent root = FXMLLoader.load(getClass().getResource("/com/mindstep/views/login-view.fxml"));
            Stage stage = (Stage) lblNombreUsuario.getScene().getWindow();
            stage.setScene(new Scene(root, 400, 500));
            stage.setTitle("MindStep - Login");
        } catch (Exception e) {
            AlertUtil.mostrarError("Error", "No se pudo volver al login.");
        }
    }

    private void abrirVentana(String fxml, String titulo) {
        try {
            var url = getClass().getResource("/com.mindstep.views/" + fxml);
            if (url == null) {
                AlertUtil.mostrarError("Error", "No se encontró el recurso: " + fxml);
                return;
            }
            FXMLLoader loader = new FXMLLoader(url);
            Parent root = loader.load();

            // Pasar usuario al controlador si es necesario
            if (loader.getController() instanceof SesionEstudioController) {
                ((SesionEstudioController) loader.getController()).setUsuario(usuario);
            } else if (loader.getController() instanceof EstadisticasController) {
                ((EstadisticasController) loader.getController()).setUsuario(usuario);
            } else if (loader.getController() instanceof RecompensasController) {
                ((RecompensasController) loader.getController()).setUsuario(usuario);
            } else if (loader.getController() instanceof CrearTemaController) {
                ((CrearTemaController) loader.getController()).setUsuario(usuario);
            } else if (loader.getController() instanceof CrearPreguntaController) {
                ((CrearPreguntaController) loader.getController()).setUsuario(usuario);
            }

            Stage stage = new Stage();
            stage.setScene(new Scene(root));
            stage.setTitle(titulo);
            stage.show();
        } catch (Exception e) {
            AlertUtil.mostrarError("Error al abrir ventana", e.getMessage() != null ? e.getMessage() : "Error desconocido");
        }
    }
}