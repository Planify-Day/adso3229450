package com.example.planify_day.model;

public class Constantes {
    public static String DB_NAME = "bd_planifyday";
    public static int DB_VERSION = 1;

    public static String TABLA_TAREA = "CREATE TABLE TAREA (ID INTEGER PRIMARY KEY AUTOINCREMENT, NOMBRE TEXT, PRIORIDAD TEXT, COMPLETADA INT)";
    public static String TABLA_PERFIL = "CREATE TABLE PERFIL (ID INTEGER PRIMARY KEY, NOMBRE TEXT, CORREO TEXT, NOTIFICACIONES INT, TEMA_OSCURO INT)";
}