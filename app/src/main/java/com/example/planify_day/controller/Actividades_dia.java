package com.example.planify_day.controller;

import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import android.widget.CheckBox;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.planify_day.databinding.ActivityActividadesDiaBinding;
import com.example.planify_day.model.Manager;

public class Actividades_dia extends AppCompatActivity {

    private ActivityActividadesDiaBinding binding;
    private Manager manager;
    private String fecha;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        binding = ActivityActividadesDiaBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        manager = new Manager(this);

        fecha = getIntent().getStringExtra("fechaSeleccionada");

        if (fecha != null) {
            binding.txtFechaSeleccionada.setText(fecha);
        }

        // AGREGAR ACTIVIDAD
        binding.btnAgregarActividad.setOnClickListener(v -> {
            Intent intent = new Intent(Actividades_dia.this, Nueva_actividad.class);
            intent.putExtra("fechaSeleccionada", fecha);
            startActivity(intent);
        });

        // VOLVER AL CALENDARIO
        binding.btnVolverCalendario.setOnClickListener(v -> finish());

        cargarActividades();
    }

    @Override
    protected void onResume() {
        super.onResume();

        if (manager != null && fecha != null) {
            cargarActividades();
        }
    }

    // CONSULTAR ACTIVIDADES
    private void cargarActividades() {

        binding.contenedorActividades.removeAllViews();

        int completadas = 0;
        int pendientes = 0;

        Cursor resultado = manager.consultarActividades(fecha);

        if (resultado.moveToFirst()) {

            do {
                int codigo = resultado.getInt(0);
                String nombre = resultado.getString(1);
                String descripcion = resultado.getString(2);
                String hora = resultado.getString(4);
                String estado = resultado.getString(6);

                // CREAR TARJETA
                LinearLayout tarjeta = new LinearLayout(this);
                tarjeta.setOrientation(LinearLayout.VERTICAL);
                tarjeta.setPadding(15, 12, 15, 12);
                tarjeta.setBackgroundColor(android.graphics.Color.WHITE);

                LinearLayout.LayoutParams parametros = new LinearLayout.LayoutParams(
                        LinearLayout.LayoutParams.MATCH_PARENT,
                        LinearLayout.LayoutParams.WRAP_CONTENT
                );

                parametros.setMargins(0, 0, 0, 12);
                tarjeta.setLayoutParams(parametros);

                // MOSTRAR HORA
                TextView textoHora = new TextView(this);
                textoHora.setText(hora);
                textoHora.setTextColor(android.graphics.Color.parseColor("#EFA6C4"));
                tarjeta.addView(textoHora);

                // MOSTRAR NOMBRE
                CheckBox checkBox = new CheckBox(this);
                checkBox.setText(nombre);
                checkBox.setTextColor(android.graphics.Color.parseColor("#713B58"));

                if (estado.equals("Completada")) {
                    checkBox.setChecked(true);
                    completadas++;
                } else {
                    checkBox.setChecked(false);
                    pendientes++;
                }

                tarjeta.addView(checkBox);

                // MOSTRAR DESCRIPCION
                TextView textoDescripcion = new TextView(this);
                textoDescripcion.setText(descripcion);
                textoDescripcion.setTextColor(android.graphics.Color.parseColor("#8B7180"));
                tarjeta.addView(textoDescripcion);

                // ACTUALIZAR ESTADO
                checkBox.setOnCheckedChangeListener((buttonView, isChecked) -> {

                    String nuevoEstado = "Pendiente";

                    if (isChecked) {
                        nuevoEstado = "Completada";
                    }

                    manager.actualizarEstado(codigo, nuevoEstado);
                    cargarActividades();
                });

                binding.contenedorActividades.addView(tarjeta);

            } while (resultado.moveToNext());

        } else {

            TextView mensaje = new TextView(this);
            mensaje.setText("No hay actividades programadas para este día.");
            mensaje.setTextColor(android.graphics.Color.parseColor("#8B7180"));
            binding.contenedorActividades.addView(mensaje);
        }

        resultado.close();

        binding.txtResumenActividades.setText(
                "Completadas: " + completadas + ". Pendientes: " + pendientes
        );
    }
}
