package com.mindstep.model;

public class Respuesta {
    private int idRespuesta;
    private String contenido;
    private boolean esCorrecta;
    private int idPregunta;

    public Respuesta() {}

    public Respuesta(int idRespuesta, String contenido, boolean esCorrecta, int idPregunta) {
        this.idRespuesta = idRespuesta;
        this.contenido = contenido;
        this.esCorrecta = esCorrecta;
        this.idPregunta = idPregunta;
    }

    public int getIdRespuesta() { return idRespuesta; }
    public void setIdRespuesta(int idRespuesta) { this.idRespuesta = idRespuesta; }
    public String getContenido() { return contenido; }
    public void setContenido(String contenido) { this.contenido = contenido; }
    public boolean isEsCorrecta() { return esCorrecta; }
    public void setEsCorrecta(boolean esCorrecta) { this.esCorrecta = esCorrecta; }
    public int getIdPregunta() { return idPregunta; }
    public void setIdPregunta(int idPregunta) { this.idPregunta = idPregunta; }
}