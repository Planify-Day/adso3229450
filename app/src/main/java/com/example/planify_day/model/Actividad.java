package com.example.planify_day.model;

public class Actividad {

    private int codigo;
    private String nombre;
    private String descripcion;
    private String fecha;
    private String hora;
    private String momento;
    private String estado;

    // CONSTRUCTOR CON PARAMETROS
    public Actividad(int codigo, String nombre, String descripcion,
                     String fecha, String hora, String momento, String estado) {

        this.codigo = codigo;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.fecha = fecha;
        this.hora = hora;
        this.momento = momento;
        this.estado = estado;
    }

    // SETTERS
    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public void setHora(String hora) {
        this.hora = hora;
    }

    public void setMomento(String momento) {
        this.momento = momento;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    // GETTERS
    public int getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public String getFecha() {
        return fecha;
    }

    public String getHora() {
        return hora;
    }

    public String getMomento() {
        return momento;
    }

    public String getEstado() {
        return estado;
    }
}
