package com.example.planify_day.model;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import java.util.ArrayList;
import java.util.List;

public class Manager {

    private Conexion conexionDb;
    private SQLiteDatabase db;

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

    // METODO COMPATIBLE CON EL CODIGO DE JUANMA
    public void openBWrite() {
        openBdWrite();
    }

    // ==========================================
    // FUNCIONES DE ACTIVIDADES - VERONICA
    // ==========================================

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

        return db.insert("ACTIVIDAD", null, values);
    }

    // CONSULTAR ACTIVIDADES POR FECHA
    public Cursor consultarActividades(String fecha) {

        openBdRead();

        return db.rawQuery(
                "SELECT * FROM ACTIVIDAD WHERE FECHA = ? ORDER BY HORA ASC",
                new String[]{fecha}
        );
    }

    // CONSULTAR TODAS LAS ACTIVIDADES
    public Cursor consultarTodasActividades() {

        openBdRead();

        return db.rawQuery(
                "SELECT * FROM ACTIVIDAD",
                null
        );
    }

    // ACTUALIZAR ESTADO DE UNA ACTIVIDAD
    public int actualizarEstado(int codigo, String estado) {

        openBdWrite();

        ContentValues values = new ContentValues();
        values.put("ESTADO", estado);

        return db.update(
                "ACTIVIDAD",
                values,
                "CODIGO = ?",
                new String[]{String.valueOf(codigo)}
        );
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

        return db.delete(
                "ACTIVIDAD",
                "CODIGO = ?",
                new String[]{String.valueOf(codigo)}
        );
    }

    // ==========================================
    // FUNCIONES DE USUARIOS - VERONICA
    // ==========================================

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

        return db.rawQuery(
                "SELECT NOMBRE FROM USUARIO " +
                        "WHERE (LOWER(TRIM(CORREO)) = LOWER(TRIM(?)) " +
                        "OR LOWER(TRIM(USUARIO)) = LOWER(TRIM(?))) " +
                        "AND CONTRASENA = ?",
                new String[]{usuario, usuario, contrasena}
        );
    }

    // ==========================================
    // FUNCIONES DE TAREAS - JUANMA
    // ==========================================

    // INSERTAR UNA TAREA
    public long insertarTarea(Tarea tarea) {

        openBdWrite();

        ContentValues values = new ContentValues();

        values.put("NOMBRE", tarea.getNombre());
        values.put("PRIORIDAD", tarea.getPrioridad());
        values.put("COMPLETADA", tarea.getCompletada());

        return db.insert("TAREA", null, values);
    }

    // OBTENER TODAS LAS TAREAS
    public List<Tarea> obtenerTareas() {

        List<Tarea> lista = new ArrayList<>();

        openBdRead();

        Cursor cursor = db.rawQuery(
                "SELECT * FROM TAREA ORDER BY ID DESC",
                null
        );

        if (cursor.moveToFirst()) {

            do {

                Tarea tarea = new Tarea();

                tarea.setId(cursor.getInt(0));
                tarea.setNombre(cursor.getString(1));
                tarea.setPrioridad(cursor.getString(2));
                tarea.setCompletada(cursor.getInt(3));

                lista.add(tarea);

            } while (cursor.moveToNext());
        }

        cursor.close();

        return lista;
    }

    // OBTENER TAREAS POR ESTADO
    public List<Tarea> obtenerTareasPorEstado(int completada) {

        List<Tarea> lista = new ArrayList<>();

        openBdRead();

        Cursor cursor = db.rawQuery(
                "SELECT * FROM TAREA WHERE COMPLETADA = ? ORDER BY ID DESC",
                new String[]{String.valueOf(completada)}
        );

        if (cursor.moveToFirst()) {

            do {

                Tarea tarea = new Tarea();

                tarea.setId(cursor.getInt(0));
                tarea.setNombre(cursor.getString(1));
                tarea.setPrioridad(cursor.getString(2));
                tarea.setCompletada(cursor.getInt(3));

                lista.add(tarea);

            } while (cursor.moveToNext());
        }

        cursor.close();

        return lista;
    }

    // ACTUALIZAR ESTADO DE UNA TAREA
    public int actualizarEstadoTarea(int id, int completada) {

        openBdWrite();

        ContentValues values = new ContentValues();
        values.put("COMPLETADA", completada);

        return db.update(
                "TAREA",
                values,
                "ID = ?",
                new String[]{String.valueOf(id)}
        );
    }

    // ==========================================
    // FUNCIONES DE PERFIL - JUANMA
    // ==========================================

    // GUARDAR O ACTUALIZAR PERFIL
    public long guardarPerfil(PerfilModel perfil) {

        openBdWrite();

        ContentValues values = new ContentValues();

        values.put("ID", 1);
        values.put("NOMBRE", perfil.getNombre());
        values.put("CORREO", perfil.getCorreo());
        values.put("NOTIFICACIONES", perfil.getNotificaciones());
        values.put("TEMA_OSCURO", perfil.getTemaOscuro());

        Cursor cursor = db.rawQuery(
                "SELECT ID FROM PERFIL WHERE ID = 1",
                null
        );

        long resultado;

        if (cursor.moveToFirst()) {

            resultado = db.update(
                    "PERFIL",
                    values,
                    "ID = ?",
                    new String[]{"1"}
            );

        } else {

            resultado = db.insert(
                    "PERFIL",
                    null,
                    values
            );
        }

        cursor.close();

        return resultado;
    }

    // OBTENER PERFIL
    public PerfilModel obtenerPerfil() {

        openBdRead();

        Cursor cursor = db.rawQuery(
                "SELECT NOMBRE, CORREO, NOTIFICACIONES, TEMA_OSCURO " +
                        "FROM PERFIL WHERE ID = 1",
                null
        );

        PerfilModel perfil = null;

        if (cursor.moveToFirst()) {

            perfil = new PerfilModel(
                    cursor.getString(0),
                    cursor.getString(1),
                    cursor.getInt(2),
                    cursor.getInt(3)
            );
        }

        cursor.close();

        return perfil;
    }
}
