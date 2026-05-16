package com.mindstep.controller;

import com.mindstep.dao.TemaDAO;
import com.mindstep.model.Tema;
import com.mindstep.model.Usuario;
import com.mindstep.util.AlertUtil;
import javafx.fxml.FXML;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class CrearTemaController {
    @FXML private TextField txtNombreTema;
    @FXML private TextArea txtDescripcion;

    private Usuario usuario;
    private final TemaDAO temaDAO = new TemaDAO();

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    @FXML
    private void guardarTema() {
        String nombre = txtNombreTema.getText();
        String descripcion = txtDescripcion.getText();

        if (nombre.isEmpty()) {
            AlertUtil.mostrarError("Error", "El nombre del tema es obligatorio.");
            return;
        }

        Tema tema = new Tema(0, nombre, descripcion, usuario.getIdUsuario());
        int id = temaDAO.crear(tema);
        if (id > 0) {
            AlertUtil.mostrarInfo("Éxito", "Tema creado exitosamente.");
            cerrarVentana();
        } else {
            AlertUtil.mostrarError("Error", "No se pudo crear el tema.");
        }
    }

    @FXML
    private void cancelar() {
        cerrarVentana();
    }

    private void cerrarVentana() {
        Stage stage = (Stage) txtNombreTema.getScene().getWindow();
        stage.close();
    }
}