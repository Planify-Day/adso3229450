package com.example.planify_day.model;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import androidx.annotation.Nullable;

public class Conexion extends SQLiteOpenHelper {

    public Conexion(@Nullable Context context) {
        super(context, Constantes.DB_NAME, null, Constantes.DB_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {

        // CREAR TABLA ACTIVIDAD
        db.execSQL(Constantes.TABLA_ACTIVIDAD);

        // CREAR TABLA USUARIO
        db.execSQL(Constantes.TABLA_USUARIO);

        // CREAR TABLA TAREA
        db.execSQL(Constantes.TABLA_TAREA);

        // CREAR TABLA PERFIL
        db.execSQL(Constantes.TABLA_PERFIL);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {

        // ACTUALIZAR DE VERSION 1 A VERSION 2
        if (oldVersion < 2) {
            db.execSQL(Constantes.TABLA_USUARIO);
        }

        // ACTUALIZAR A VERSION 3
        if (oldVersion < 3) {
            db.execSQL(Constantes.TABLA_TAREA);
            db.execSQL(Constantes.TABLA_PERFIL);
        }
    }
}
