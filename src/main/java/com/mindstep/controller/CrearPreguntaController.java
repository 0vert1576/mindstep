package com.mindstep.controller;

import com.mindstep.dao.PreguntaDAO;
import com.mindstep.dao.RespuestaDAO;
import com.mindstep.dao.TemaDAO;
import com.mindstep.model.Pregunta;
import com.mindstep.model.Respuesta;
import com.mindstep.model.Tema;
import com.mindstep.model.Usuario;
import com.mindstep.util.AlertUtil;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.Stage;
import java.util.List;

public class CrearPreguntaController {
    @FXML private ComboBox<Tema> cbTema;
    @FXML private ComboBox<String> cbTipoPregunta;
    @FXML private TextArea txtEnunciado;
    @FXML private TextField txtOpcion1;
    @FXML private TextField txtOpcion2;
    @FXML private TextField txtOpcion3;
    @FXML private TextField txtOpcion4;
    @FXML private CheckBox chkCorrecta1;
    @FXML private CheckBox chkCorrecta2;
    @FXML private CheckBox chkCorrecta3;
    @FXML private CheckBox chkCorrecta4;
    @FXML private Label lblOpciones;

    private Usuario usuario;
    private final TemaDAO temaDAO = new TemaDAO();
    private final PreguntaDAO preguntaDAO = new PreguntaDAO();
    private final RespuestaDAO respuestaDAO = new RespuestaDAO();

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
        cargarTemas();
    }

    @FXML
    private void initialize() {
        cbTipoPregunta.setItems(FXCollections.observableArrayList(
                "opcion_multiple", "verdadero_falso", "respuesta_abierta"
        ));
        cbTipoPregunta.setOnAction(e -> actualizarTipoPregunta());
    }

    private void cargarTemas() {
        List<Tema> temas = temaDAO.obtenerPorUsuario(usuario.getIdUsuario());
        cbTema.setItems(FXCollections.observableArrayList(temas));
    }

    private void actualizarTipoPregunta() {
        String tipo = cbTipoPregunta.getValue();
        if ("respuesta_abierta".equals(tipo)) {
            lblOpciones.setText("Respuesta correcta:");
            txtOpcion2.setVisible(false);
            txtOpcion3.setVisible(false);
            txtOpcion4.setVisible(false);
            chkCorrecta2.setVisible(false);
            chkCorrecta3.setVisible(false);
            chkCorrecta4.setVisible(false);
        } else if ("verdadero_falso".equals(tipo)) {
            lblOpciones.setText("Opciones:");
            txtOpcion1.setText("Verdadero");
            txtOpcion2.setText("Falso");
            txtOpcion3.setVisible(false);
            txtOpcion4.setVisible(false);
            chkCorrecta3.setVisible(false);
            chkCorrecta4.setVisible(false);
        }
    }

    @FXML
    private void guardarPregunta() {
        Tema tema = cbTema.getValue();
        String tipo = cbTipoPregunta.getValue();
        String enunciado = txtEnunciado.getText();

        if (tema == null || tipo == null || enunciado.isEmpty()) {
            AlertUtil.mostrarError("Error", "Completa todos los campos obligatorios.");
            return;
        }

        Pregunta pregunta = new Pregunta(0, tipo, enunciado, tema.getIdTema());
        int idPregunta = preguntaDAO.crear(pregunta);

        if (idPregunta > 0) {
            guardarRespuestas(idPregunta, tipo);
            AlertUtil.mostrarInfo("Éxito", "Pregunta creada exitosamente.");
            cerrarVentana();
        }
    }

    private void guardarRespuestas(int idPregunta, String tipo) {
        switch (tipo) {
            case "opcion_multiple":
                guardarOpcion(idPregunta, txtOpcion1.getText(), chkCorrecta1.isSelected());
                guardarOpcion(idPregunta, txtOpcion2.getText(), chkCorrecta2.isSelected());
                guardarOpcion(idPregunta, txtOpcion3.getText(), chkCorrecta3.isSelected());
                guardarOpcion(idPregunta, txtOpcion4.getText(), chkCorrecta4.isSelected());
                break;
            case "verdadero_falso":
                guardarOpcion(idPregunta, "Verdadero", chkCorrecta1.isSelected());
                guardarOpcion(idPregunta, "Falso", chkCorrecta2.isSelected());
                break;
            case "respuesta_abierta":
                guardarOpcion(idPregunta, txtOpcion1.getText(), true);
                break;
        }
    }

    private void guardarOpcion(int idPregunta, String contenido, boolean correcta) {
        if (!contenido.isEmpty()) {
            Respuesta respuesta = new Respuesta(0, contenido, correcta, idPregunta);
            respuestaDAO.crear(respuesta);
        }
    }

    @FXML
    private void cancelar() {
        cerrarVentana();
    }

    private void cerrarVentana() {
        Stage stage = (Stage) txtEnunciado.getScene().getWindow();
        stage.close();
    }
}