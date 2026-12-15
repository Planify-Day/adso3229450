package com.example.planify_day.model;



public class PerfilModel {
    private String nombre;
    private String correo;
    private int notificaciones; // 0 o 1
    private int temaOscuro; // 0 o 1

    public PerfilModel() {
    }

    public PerfilModel(String nombre, String correo, int notificaciones, int temaOscuro) {
        this.nombre = nombre;
        this.correo = correo;
        this.notificaciones = notificaciones;
        this.temaOscuro = temaOscuro;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public int getNotificaciones() {
        return notificaciones;
    }

    public void setNotificaciones(int notificaciones) {
        this.notificaciones = notificaciones;
    }

    public int getTemaOscuro() {
        return temaOscuro;
    }

    public void setTemaOscuro(int temaOscuro) {
        this.temaOscuro = temaOscuro;
    }
}
