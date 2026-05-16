package com.mindstep.model;

import java.time.LocalDate;

public class Progreso {
    private int idProgreso;
    private int idUsuario;
    private int idPregunta;
    private int aciertos;
    private LocalDate fechaUltimoIntento;
    private int intervaloRepeticion;

    public Progreso() {}

    public Progreso(int idProgreso, int idUsuario, int idPregunta, int aciertos,
                    LocalDate fechaUltimoIntento, int intervaloRepeticion) {
        this.idProgreso = idProgreso;
        this.idUsuario = idUsuario;
        this.idPregunta = idPregunta;
        this.aciertos = aciertos;
        this.fechaUltimoIntento = fechaUltimoIntento;
        this.intervaloRepeticion = intervaloRepeticion;
    }

    public int getIdProgreso() { return idProgreso; }
    public void setIdProgreso(int idProgreso) { this.idProgreso = idProgreso; }
    public int getIdUsuario() { return idUsuario; }
    public void setIdUsuario(int idUsuario) { this.idUsuario = idUsuario; }
    public int getIdPregunta() { return idPregunta; }
    public void setIdPregunta(int idPregunta) { this.idPregunta = idPregunta; }
    public int getAciertos() { return aciertos; }
    public void setAciertos(int aciertos) { this.aciertos = aciertos; }
    public LocalDate getFechaUltimoIntento() { return fechaUltimoIntento; }
    public void setFechaUltimoIntento(LocalDate fechaUltimoIntento) { this.fechaUltimoIntento = fechaUltimoIntento; }
    public int getIntervaloRepeticion() { return intervaloRepeticion; }
    public void setIntervaloRepeticion(int intervaloRepeticion) { this.intervaloRepeticion = intervaloRepeticion; }
}