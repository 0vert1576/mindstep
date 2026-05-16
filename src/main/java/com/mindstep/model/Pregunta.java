package com.mindstep.model;

public class Pregunta {
    private int idPregunta;
    private String tipo; // "opcion_multiple", "verdadero_falso", "respuesta_abierta"
    private String enunciado;
    private int idTema;

    public Pregunta() {}

    public Pregunta(int idPregunta, String tipo, String enunciado, int idTema) {
        this.idPregunta = idPregunta;
        this.tipo = tipo;
        this.enunciado = enunciado;
        this.idTema = idTema;
    }

    public int getIdPregunta() { return idPregunta; }
    public void setIdPregunta(int idPregunta) { this.idPregunta = idPregunta; }
    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }
    public String getEnunciado() { return enunciado; }
    public void setEnunciado(String enunciado) { this.enunciado = enunciado; }
    public int getIdTema() { return idTema; }
    public void setIdTema(int idTema) { this.idTema = idTema; }
}