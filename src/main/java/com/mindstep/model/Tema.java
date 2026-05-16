package com.mindstep.model;

public class Tema {
    private int idTema;
    private String nombre;
    private String descripcion;
    private int idUsuario;

    public Tema() {}

    public Tema(int idTema, String nombre, String descripcion, int idUsuario) {
        this.idTema = idTema;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.idUsuario = idUsuario;
    }

    public int getIdTema() { return idTema; }
    public void setIdTema(int idTema) { this.idTema = idTema; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
    public int getIdUsuario() { return idUsuario; }
    public void setIdUsuario(int idUsuario) { this.idUsuario = idUsuario; }

    @Override
    public String toString() {
        return  idTema + ", " + nombre ;
    }
}