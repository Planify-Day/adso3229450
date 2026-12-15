package com.example.planify_day.model;


public class Tarea {
    private int id;
    private String nombre;
    private String prioridad;
    private int completada; // 0 = pendiente, 1 = completada

    public Tarea() {
    }

    public Tarea(String nombre, String prioridad, int completada) {
        this.nombre = nombre;
        this.prioridad = prioridad;
        this.completada = completada;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getPrioridad() {
        return prioridad;
    }

    public void setPrioridad(String prioridad) {
        this.prioridad = prioridad;
    }

    public int getCompletada() {
        return completada;
    }

    public void setCompletada(int completada) {
        this.completada = completada;
    }
}