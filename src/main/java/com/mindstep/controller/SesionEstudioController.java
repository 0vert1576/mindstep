package com.mindstep.controller;

import com.mindstep.dao.*;
import com.mindstep.model.*;
import com.mindstep.service.GamificacionService;
import com.mindstep.util.AlertUtil;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import java.util.List;

public class SesionEstudioController {
    @FXML private ComboBox<Tema> cbTema;
    @FXML private Label lblPregunta;
    @FXML private RadioButton rbOpcion1;
    @FXML private RadioButton rbOpcion2;
    @FXML private RadioButton rbOpcion3;
    @FXML private RadioButton rbOpcion4;
    @FXML private ToggleGroup grupoOpciones;
    @FXML private TextField txtRespuestaAbierta;
    @FXML private Label lblFeedback;
    @FXML private Label lblXP;
    @FXML private Label lblRacha;
    @FXML private Button btnResponder;

    private Usuario usuario;
    private Pregunta preguntaActual;
    private List<Pregunta> preguntasPendientes;
    private int indicePregunta = 0;
    private int racha = 0;
    private int xpGanadoSesion = 0;

    private final TemaDAO temaDAO = new TemaDAO();
    private final PreguntaDAO preguntaDAO = new PreguntaDAO();
    private final RespuestaDAO respuestaDAO = new RespuestaDAO();
    private final ProgresoDAO progresoDAO = new ProgresoDAO();
    private final UsuarioDAO usuarioDAO = new UsuarioDAO();
    private final GamificacionService gamificacionService = new GamificacionService();

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
        cargarTemas();
    }

    private void cargarTemas() {
        List<Tema> temas = temaDAO.obtenerPorUsuario(usuario.getIdUsuario());
        cbTema.setItems(javafx.collections.FXCollections.observableArrayList(temas));
    }

    @FXML
    private void iniciarSesion() {
        Tema tema = cbTema.getValue();
        if (tema == null) {
            AlertUtil.mostrarError("Error", "Selecciona un tema.");
            return;
        }
        preguntasPendientes = preguntaDAO.obtenerPendientesPorUsuario(usuario.getIdUsuario(), tema.getIdTema());
        if (preguntasPendientes.isEmpty()) {
            AlertUtil.mostrarInfo("Sin preguntas", "No hay preguntas pendientes para este tema.");
            return;
        }
        indicePregunta = 0;
        racha = 0;
        xpGanadoSesion = 0;
        mostrarPregunta();
    }

    private void mostrarPregunta() {
        if (indicePregunta >= preguntasPendientes.size()) {
            AlertUtil.mostrarInfo("Sesión completada", "Has respondido: " + preguntasPendientes.size() + " preguntas. XP ganado: " + xpGanadoSesion);
            return;
        }
        preguntaActual = preguntasPendientes.get(indicePregunta);
        lblPregunta.setText(preguntaActual.getEnunciado());
        lblFeedback.setText("");

        List<Respuesta> respuestas = respuestaDAO.obtenerPorPregunta(preguntaActual.getIdPregunta());

        if ("respuesta_abierta".equals(preguntaActual.getTipo())) {
            txtRespuestaAbierta.setVisible(true);
            rbOpcion1.setVisible(false);
            rbOpcion2.setVisible(false);
            rbOpcion3.setVisible(false);
            rbOpcion4.setVisible(false);
        } else {
            txtRespuestaAbierta.setVisible(false);
            rbOpcion1.setVisible(respuestas.size() > 0);
            rbOpcion2.setVisible(respuestas.size() > 1);
            rbOpcion3.setVisible(respuestas.size() > 2);
            rbOpcion4.setVisible(respuestas.size() > 3);

            if (respuestas.size() > 0) rbOpcion1.setText(respuestas.get(0).getContenido());
            if (respuestas.size() > 1) rbOpcion2.setText(respuestas.get(1).getContenido());
            if (respuestas.size() > 2) rbOpcion3.setText(respuestas.get(2).getContenido());
            if (respuestas.size() > 3) rbOpcion4.setText(respuestas.get(3).getContenido());
        }
    }

    @FXML
    private void responder() {
        if (preguntaActual == null) return;

        boolean correcta = false;
        List<Respuesta> respuestas = respuestaDAO.obtenerPorPregunta(preguntaActual.getIdPregunta());

        if ("respuesta_abierta".equals(preguntaActual.getTipo())) {
            String respuestaUsuario = txtRespuestaAbierta.getText().trim().toLowerCase();
            String respuestaCorrecta = respuestas.get(0).getContenido().trim().toLowerCase();
            correcta = respuestaUsuario.equals(respuestaCorrecta);
        } else {
            RadioButton seleccionado = (RadioButton) grupoOpciones.getSelectedToggle();
            if (seleccionado != null) {
                int indiceSeleccionado = grupoOpciones.getToggles().indexOf(seleccionado);
                correcta = respuestas.get(indiceSeleccionado).isEsCorrecta();
            }
        }

        if (correcta) {
            racha++;
            int xp = gamificacionService.calcularXPGanado(true, racha);
            xpGanadoSesion += xp;
            usuarioDAO.actualizarXP(usuario.getIdUsuario(), xp);
            usuario.setXpTotal(usuario.getXpTotal() + xp);
            usuario.setNivel(usuario.getXpTotal() / 100 + 1);
            lblFeedback.setText("¡Correcto! +" + xp + " XP");
            lblXP.setText("XP Sesión: " + xpGanadoSesion);
        } else {
            racha = 0;
            lblFeedback.setText("Incorrecto. La próxima vez será.");
        }

        lblRacha.setText("Racha: " + racha + "🔥");
        progresoDAO.registrarIntento(usuario.getIdUsuario(), preguntaActual.getIdPregunta(), correcta);

        indicePregunta++;
        mostrarPregunta();
    }
}