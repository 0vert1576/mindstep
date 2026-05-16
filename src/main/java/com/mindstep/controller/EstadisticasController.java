package com.mindstep.controller;

import com.mindstep.service.EstadisticasService;
import com.mindstep.dao.TemaDAO;
import com.mindstep.model.Tema;
import com.mindstep.model.Usuario;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import java.util.List;

public class EstadisticasController {
    @FXML private TableView<TemaEstadistica> tablaEstadisticas;
    @FXML private TableColumn<TemaEstadistica, String> colTema;
    @FXML private TableColumn<TemaEstadistica, Integer> colPreguntas;
    @FXML private TableColumn<TemaEstadistica, Integer> colAciertos;
    @FXML private TableColumn<TemaEstadistica, Double> colPorcentaje;

    private Usuario usuario;
    private final EstadisticasService estadisticasService = new EstadisticasService();
    private final TemaDAO temaDAO = new TemaDAO();

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
        cargarEstadisticas();
    }

    private void cargarEstadisticas() {
        colTema.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getTema().getNombre()));
        colPreguntas.setCellValueFactory(data -> new SimpleIntegerProperty(data.getValue().getTotalPreguntas()).asObject());
        colAciertos.setCellValueFactory(data -> new SimpleIntegerProperty(data.getValue().getAciertos()).asObject());
        colPorcentaje.setCellValueFactory(data -> new SimpleDoubleProperty(data.getValue().getPorcentaje()).asObject());

        List<Tema> temas = temaDAO.obtenerPorUsuario(usuario.getIdUsuario());
        List<TemaEstadistica> estadisticas = FXCollections.observableArrayList();

        for (Tema tema : temas) {
            int aciertos = estadisticasService.contarAciertosPorTema(usuario.getIdUsuario(), tema.getIdTema());
            int total = estadisticasService.contarPreguntasTema(tema.getIdTema());
            double porcentaje = total > 0 ? (aciertos * 100.0 / total) : 0;
            estadisticas.add(new TemaEstadistica(tema, total, aciertos, porcentaje));
        }

        tablaEstadisticas.setItems(FXCollections.observableArrayList(estadisticas));
    }

    public static class TemaEstadistica {
        private final Tema tema;
        private final int totalPreguntas;
        private final int aciertos;
        private final double porcentaje;

        public TemaEstadistica(Tema tema, int totalPreguntas, int aciertos, double porcentaje) {
            this.tema = tema;
            this.totalPreguntas = totalPreguntas;
            this.aciertos = aciertos;
            this.porcentaje = porcentaje;
        }

        public Tema getTema() { return tema; }
        public int getTotalPreguntas() { return totalPreguntas; }
        public int getAciertos() { return aciertos; }
        public double getPorcentaje() { return porcentaje; }
    }
}