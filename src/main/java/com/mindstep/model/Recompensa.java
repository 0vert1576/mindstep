package com.mindstep.model;

public class Recompensa {
    private int idRecompensa;
    private String nombre;
    private String descripcion;
    private int xpRequerido;

    public Recompensa() {}

    public Recompensa(int idRecompensa, String nombre, String descripcion, int xpRequerido) {
        this.idRecompensa = idRecompensa;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.xpRequerido = xpRequerido;
    }

    public int getIdRecompensa() { return idRecompensa; }
    public void setIdRecompensa(int idRecompensa) { this.idRecompensa = idRecompensa; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
    public int getXpRequerido() { return xpRequerido; }
    public void setXpRequerido(int xpRequerido) { this.xpRequerido = xpRequerido; }
}