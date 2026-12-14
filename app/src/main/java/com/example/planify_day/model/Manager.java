package com.example.planify_day.model;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

public class Manager {

    Conexion conexionDb;
    SQLiteDatabase db;

    public Manager(Context context) {
        conexionDb = new Conexion(context);
    }

    // ABRIR BASE DE DATOS EN MODO ESCRITURA
    public void openBdWrite() {
        db = conexionDb.getWritableDatabase();
    }

    // ABRIR BASE DE DATOS EN MODO LECTURA
    public void openBdRead() {
        db = conexionDb.getReadableDatabase();
    }

    // INSERTAR UNA ACTIVIDAD
    public long insertActividad(Actividad actividad) {

        openBdWrite();

        ContentValues values = new ContentValues();

        values.put("NOMBRE", actividad.getNombre());
        values.put("DESCRIPCION", actividad.getDescripcion());
        values.put("FECHA", actividad.getFecha());
        values.put("HORA", actividad.getHora());
        values.put("MOMENTO", actividad.getMomento());
        values.put("ESTADO", actividad.getEstado());

        long resultado = db.insert("ACTIVIDAD", null, values);

        return resultado;
    }

    // CONSULTAR ACTIVIDADES POR FECHA
    public Cursor consultarActividades(String fecha) {

        openBdRead();

        Cursor resultado = db.rawQuery(
                "SELECT * FROM ACTIVIDAD WHERE FECHA = ? ORDER BY HORA ASC",
                new String[]{fecha}
        );

        return resultado;
    }

    // CONSULTAR TODAS LAS ACTIVIDADES
    public Cursor consultarTodasActividades() {

        openBdRead();

        Cursor resultado = db.rawQuery(
                "SELECT * FROM ACTIVIDAD",
                null
        );

        return resultado;
    }

    // ACTUALIZAR ESTADO DE UNA ACTIVIDAD
    public int actualizarEstado(int codigo, String estado) {

        openBdWrite();

        ContentValues values = new ContentValues();

        values.put("ESTADO", estado);

        int resultado = db.update(
                "ACTIVIDAD",
                values,
                "CODIGO = ?",
                new String[]{String.valueOf(codigo)}
        );

        return resultado;
    }

    // CONTAR ACTIVIDADES POR ESTADO
    public int contarActividades(String estado) {

        openBdRead();

        Cursor resultado = db.rawQuery(
                "SELECT COUNT(*) FROM ACTIVIDAD WHERE ESTADO = ?",
                new String[]{estado}
        );

        int cantidad = 0;

        if (resultado.moveToFirst()) {
            cantidad = resultado.getInt(0);
        }

        resultado.close();

        return cantidad;
    }

    // CONTAR ACTIVIDADES PENDIENTES DE HOY
    public int contarPendientesHoy(String fecha) {

        openBdRead();

        Cursor resultado = db.rawQuery(
                "SELECT COUNT(*) FROM ACTIVIDAD " +
                        "WHERE FECHA = ? AND ESTADO = 'Pendiente'",
                new String[]{fecha}
        );

        int cantidad = 0;

        if (resultado.moveToFirst()) {
            cantidad = resultado.getInt(0);
        }

        resultado.close();

        return cantidad;
    }

    // CONTAR DIAS PLANIFICADOS
    public int contarDiasPlanificados() {

        openBdRead();

        Cursor resultado = db.rawQuery(
                "SELECT COUNT(DISTINCT FECHA) FROM ACTIVIDAD",
                null
        );

        int cantidad = 0;

        if (resultado.moveToFirst()) {
            cantidad = resultado.getInt(0);
        }

        resultado.close();

        return cantidad;
    }

    // ELIMINAR UNA ACTIVIDAD
    public int eliminarActividad(int codigo) {

        openBdWrite();

        int resultado = db.delete(
                "ACTIVIDAD",
                "CODIGO = ?",
                new String[]{String.valueOf(codigo)}
        );

        return resultado;
    }

    // INSERTAR UN USUARIO
    public long insertarUsuario(String nombre, String correo,
                                String usuario, String contrasena) {

        openBdWrite();

        ContentValues values = new ContentValues();

        values.put("NOMBRE", nombre);
        values.put("CORREO", correo);
        values.put("USUARIO", usuario);
        values.put("CONTRASENA", contrasena);

        return db.insert("USUARIO", null, values);
    }

    // VALIDAR USUARIO E INICIO DE SESION
    public Cursor validarUsuario(String usuario, String contrasena) {

        openBdRead();

        Cursor resultado = db.rawQuery(
                "SELECT NOMBRE FROM USUARIO " +
                        "WHERE (CORREO = ? OR USUARIO = ?) " +
                        "AND CONTRASENA = ?",
                new String[]{usuario, usuario, contrasena}
        );

        return resultado;
    }

}
