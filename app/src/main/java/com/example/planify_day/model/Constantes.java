package com.example.planify_day.model;

public class Constantes {

    public static String DB_NAME = "PlanifyDay";
    public static int DB_VERSION = 3;

    // TABLA ACTIVIDAD
    public static String TABLA_ACTIVIDAD =
            "CREATE TABLE IF NOT EXISTS ACTIVIDAD (" +
                    "CODIGO INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    "NOMBRE TEXT, " +
                    "DESCRIPCION TEXT, " +
                    "FECHA TEXT, " +
                    "HORA TEXT, " +
                    "MOMENTO TEXT, " +
                    "ESTADO TEXT)";

    // TABLA USUARIO
    public static String TABLA_USUARIO =
            "CREATE TABLE IF NOT EXISTS USUARIO (" +
                    "CODIGO INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    "NOMBRE TEXT, " +
                    "CORREO TEXT, " +
                    "USUARIO TEXT, " +
                    "CONTRASENA TEXT)";

    // TABLA TAREA
    public static String TABLA_TAREA =
            "CREATE TABLE IF NOT EXISTS TAREA (" +
                    "ID INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    "NOMBRE TEXT, " +
                    "PRIORIDAD TEXT, " +
                    "COMPLETADA INT)";

    // TABLA PERFIL
    public static String TABLA_PERFIL =
            "CREATE TABLE IF NOT EXISTS PERFIL (" +
                    "ID INTEGER PRIMARY KEY, " +
                    "NOMBRE TEXT, " +
                    "CORREO TEXT, " +
                    "NOTIFICACIONES INT, " +
                    "TEMA_OSCURO INT)";
}
