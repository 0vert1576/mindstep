package com.mindstep.service;

import com.mindstep.dao.PreguntaDAO;
import com.mindstep.dao.ProgresoDAO;
import com.mindstep.dao.TemaDAO;

public class EstadisticasService {
    private final ProgresoDAO progresoDAO;
    private final TemaDAO temaDAO;
    private final PreguntaDAO preguntaDAO;

    public EstadisticasService() {
        this.progresoDAO = new ProgresoDAO();
        this.temaDAO = new TemaDAO();
        this.preguntaDAO = new PreguntaDAO();
    }

    /**
     * Obtiene la cantidad de respuestas correctas del usuario en un tema específico.
     */
    public int contarAciertosPorTema(int idUsuario, int idTema) {
        // Delegamos la responsabilidad al DAO de progreso
        return progresoDAO.contarAciertosPorTema(idUsuario, idTema);
    }

    /**
     * Obtiene el total de preguntas registradas para un tema.
     */
    public int contarPreguntasTema(int idTema) {
        // Obtenemos la lista de preguntas y retornamos su tamaño
        return preguntaDAO.obtenerPorTema(idTema).size();
    }

    /**
     * Calcula el porcentaje de progreso (útil si quieres centralizar la lógica aquí)
     */
    public double calcularPorcentajeAciertos(int idUsuario, int idTema) {
        int total = contarPreguntasTema(idTema);
        if (total == 0) return 0.0;

        int aciertos = contarAciertosPorTema(idUsuario, idTema);
        return (aciertos * 100.0) / total;
    }
}