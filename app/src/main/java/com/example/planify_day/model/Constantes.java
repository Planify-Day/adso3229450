package com.example.planify_day.model;

public class Constantes {

    public static String DB_NAME = "PlanifyDay";
    public static int DB_VERSION = 2;

    public static String TABLA_ACTIVIDAD =
            "CREATE TABLE ACTIVIDAD (" +
                    "CODIGO INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    "NOMBRE TEXT, " +
                    "DESCRIPCION TEXT, " +
                    "FECHA TEXT, " +
                    "HORA TEXT, " +
                    "MOMENTO TEXT, " +
                    "ESTADO TEXT)";

    public static String TABLA_USUARIO =
            "CREATE TABLE USUARIO (" +
                    "CODIGO INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    "NOMBRE TEXT, " +
                    "CORREO TEXT, " +
                    "USUARIO TEXT, " +
                    "CONTRASENA TEXT)";
}