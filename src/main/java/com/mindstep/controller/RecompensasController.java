package com.mindstep.controller;

import com.mindstep.dao.RecompensaDAO;
import com.mindstep.model.Recompensa;
import com.mindstep.model.Usuario;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import java.util.List;

public class RecompensasController {
    @FXML private VBox contenedorRecompensas;

    private Usuario usuario;
    private final RecompensaDAO recompensaDAO = new RecompensaDAO();

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
        cargarRecompensas();
    }

    private void cargarRecompensas() {
        contenedorRecompensas.getChildren().clear();
        List<Recompensa> todas = recompensaDAO.obtenerTodas();
        List<Recompensa> desbloqueadas = recompensaDAO.obtenerDesbloqueadas(usuario.getXpTotal());

        for (Recompensa recompensa : todas) {
            Label lblRecompensa = new Label();
            Circle icono = new Circle(20);

            if (desbloqueadas.contains(recompensa)) {
                icono.setFill(Color.GOLD);
                lblRecompensa.setText("🏆 " + recompensa.getNombre() + " - " + recompensa.getDescripcion());
            } else {
                icono.setFill(Color.GRAY);
                lblRecompensa.setText("🔒 " + recompensa.getNombre() + " (" + recompensa.getXpRequerido() + " XP necesarios)");
            }

            lblRecompensa.setStyle("-fx-font-size: 14px; -fx-padding: 10px;");
            contenedorRecompensas.getChildren().add(lblRecompensa);
        }
    }
}