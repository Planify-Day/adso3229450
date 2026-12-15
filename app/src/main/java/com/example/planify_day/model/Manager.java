package com.example.planify_day.model;



import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import java.util.ArrayList;
import java.util.List;

public class Manager {
    ConexionDb conexionDb;
    SQLiteDatabase db;

    public Manager(Context context) {
        conexionDb = new ConexionDb(context);
    }

    public void openBWrite() {
        db = conexionDb.getWritableDatabase();
    }

    public void openBdRead() {
        db = conexionDb.getReadableDatabase();
    }

    public long insertarTarea(Tarea tarea) {
        openBWrite();
        ContentValues values = new ContentValues();
        values.put("NOMBRE", tarea.getNombre());
        values.put("PRIORIDAD", tarea.getPrioridad());
        values.put("COMPLETADA", tarea.getCompletada());
        long resul = db.insert("TAREA", null, values);
        db.close();
        return resul;
    }

    public List<Tarea> obtenerTareas() {
        List<Tarea> lista = new ArrayList<>();
        openBdRead();
        Cursor cursor = db.rawQuery("SELECT * FROM TAREA ORDER BY ID DESC", null);
        if (cursor.moveToFirst()) {
            do {
                Tarea t = new Tarea();
                t.setId(cursor.getInt(0));
                t.setNombre(cursor.getString(1));
                t.setPrioridad(cursor.getString(2));
                t.setCompletada(cursor.getInt(3));
                lista.add(t);
            } while (cursor.moveToNext());
        }
        cursor.close();
        db.close();
        return lista;
    }

    public List<Tarea> obtenerTareasPorEstado(int completada) {
        List<Tarea> lista = new ArrayList<>();
        openBdRead();
        Cursor cursor = db.rawQuery(
                "SELECT * FROM TAREA WHERE COMPLETADA = ? ORDER BY ID DESC",
                new String[]{String.valueOf(completada)}
        );
        if (cursor.moveToFirst()) {
            do {
                Tarea t = new Tarea();
                t.setId(cursor.getInt(0));
                t.setNombre(cursor.getString(1));
                t.setPrioridad(cursor.getString(2));
                t.setCompletada(cursor.getInt(3));
                lista.add(t);
            } while (cursor.moveToNext());
        }
        cursor.close();
        db.close();
        return lista;
    }


    public int actualizarEstadoTarea(int id, int completada) {
        openBWrite();
        ContentValues values = new ContentValues();
        values.put("COMPLETADA", completada);
        int filas = db.update("TAREA", values, "ID = ?", new String[]{String.valueOf(id)});
        db.close();
        return filas;
    }

    public long guardarPerfil(PerfilModel perfil) {
        openBWrite();
        ContentValues values = new ContentValues();
        values.put("ID", 1);
        values.put("NOMBRE", perfil.getNombre());
        values.put("CORREO", perfil.getCorreo());
        values.put("NOTIFICACIONES", perfil.getNotificaciones());
        values.put("TEMA_OSCURO", perfil.getTemaOscuro());

        Cursor cursor = db.rawQuery("SELECT ID FROM PERFIL WHERE ID = 1", null);
        long resul;
        if (cursor.moveToFirst()) {
            resul = db.update("PERFIL", values, "ID = ?", new String[]{"1"});
        } else {
            resul = db.insert("PERFIL", null, values);
        }
        cursor.close();
        db.close();
        return resul;
    }

    public PerfilModel obtenerPerfil() {
        openBdRead();
        Cursor cursor = db.rawQuery("SELECT NOMBRE, CORREO, NOTIFICACIONES, TEMA_OSCURO FROM PERFIL WHERE ID = 1", null);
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
        db.close();
        return perfil;
    }
}
