package com.example.planify_day.model;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import androidx.annotation.Nullable;
public class ConexionDb extends SQLiteOpenHelper {

    public ConexionDb(@Nullable Context context) {
        super(context, Constantes.DB_NAME, null, Constantes.DB_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL(Constantes.TABLA_TAREA);
        db.execSQL(Constantes.TABLA_PERFIL);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS TAREA");
        db.execSQL("DROP TABLE IF EXISTS PERFIL");
        onCreate(db);
    }
}