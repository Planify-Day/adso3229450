package com.example.planify_day.controller;

import android.content.Intent;
import android.database.Cursor;
import android.graphics.Color;
import android.os.Bundle;
import android.widget.CheckBox;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.planify_day.Perfil;
import com.example.planify_day.Tareas;
import com.example.planify_day.databinding.ActivityControllerCalendarioBinding;
import com.example.planify_day.model.Manager;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;

public class Controller_calendario extends AppCompatActivity {

    private ActivityControllerCalendarioBinding binding;
    private Manager manager;

    private String fechaHoy;
    private int codigoProximaActividad = -1;

    private Locale idioma = new Locale("es", "CO");

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        WindowCompat.enableEdgeToEdge(getWindow());

        binding = ActivityControllerCalendarioBinding.inflate(
                getLayoutInflater()
        );

        setContentView(binding.getRoot());

        // CONFIGURAR ESPACIOS DE LA PANTALLA
        ViewCompat.setOnApplyWindowInsetsListener(binding.main, (v, insets) -> {

            Insets systemBars = insets.getInsets(
                    WindowInsetsCompat.Type.systemBars()
            );

            v.setPadding(
                    systemBars.left,
                    systemBars.top,
                    systemBars.right,
                    systemBars.bottom
            );

            return insets;
        });

        // CONECTAR CON LA BASE DE DATOS
        manager = new Manager(this);

        // OBTENER FECHA ACTUAL
        obtenerFechaHoy();

        // MOSTRAR NOMBRE DEL USUARIO
        String nombreUsuario = getIntent().getStringExtra("nombreUsuario");

        if (nombreUsuario != null) {
            nombreUsuario = nombreUsuario.trim();
        }

        if (nombreUsuario == null || nombreUsuario.isEmpty()) {
            binding.txtSaludo.setText("¡Hola!");
        } else {
            binding.txtSaludo.setText("¡Hola, " + nombreUsuario + "!");
        }

        // ABRIR CALENDARIO
        binding.btnAbrirCalendario.setOnClickListener(v -> {

            Intent intent = new Intent(
                    Controller_calendario.this,
                    Calendary.class
            );

            startActivity(intent);
        });

        // ABRIR TAREAS
        binding.btnAbrirTareas.setOnClickListener(v -> {

            Intent intent = new Intent(
                    Controller_calendario.this,
                    Tareas.class
            );

            startActivity(intent);
        });

        // ABRIR PERFIL
        binding.btnAbrirPerfil.setOnClickListener(v -> {

            Intent intent = new Intent(
                    Controller_calendario.this,
                    Perfil.class
            );

            startActivity(intent);
        });

        // COMPLETAR PROXIMA ACTIVIDAD
        binding.btnMarcarProxima.setOnClickListener(v -> {

            if (codigoProximaActividad != -1) {

                manager.actualizarEstado(
                        codigoProximaActividad,
                        "Completada"
                );

                cargarInformacion();
            }
        });

        cargarInformacion();
    }

    @Override
    protected void onResume() {
        super.onResume();

        if (manager != null) {
            obtenerFechaHoy();
            cargarInformacion();
        }
    }

    // OBTENER FECHA ACTUAL
    private void obtenerFechaHoy() {

        Calendar calendario = Calendar.getInstance();

        SimpleDateFormat formato = new SimpleDateFormat(
                "EEEE, d 'de' MMMM 'de' yyyy",
                idioma
        );

        fechaHoy = formato.format(calendario.getTime());

        fechaHoy = fechaHoy.substring(0, 1).toUpperCase(idioma)
                + fechaHoy.substring(1);
    }

    // CARGAR INFORMACION DEL PANEL
    private void cargarInformacion() {

        // CONTAR ACTIVIDADES COMPLETADAS
        int completadas = manager.contarActividades("Completada");

        // CONTAR ACTIVIDADES PENDIENTES DE HOY
        int pendientes = manager.contarPendientesHoy(fechaHoy);

        binding.txtCompletadas.setText(
                String.valueOf(completadas)
        );

        binding.txtPendientes.setText(
                String.valueOf(pendientes)
        );

        binding.txtSubtituloResumen.setText(
                "Tienes " + pendientes
                        + " tareas pendientes hoy. ¡Vamos a organizar tu día!"
        );

        // CARGAR AGENDA
        cargarAgenda();
    }

    // MOSTRAR ACTIVIDADES DE HOY
    private void cargarAgenda() {

        binding.contenedorAgenda.removeAllViews();

        codigoProximaActividad = -1;

        Cursor resultado = manager.consultarActividades(fechaHoy);

        if (resultado.moveToFirst()) {

            do {

                int codigo = resultado.getInt(0);
                String nombre = resultado.getString(1);
                String hora = resultado.getString(4);
                String estado = resultado.getString(6);

                // CREAR CHECKBOX PARA CADA ACTIVIDAD
                CheckBox checkBox = new CheckBox(this);

                checkBox.setText(hora + " - " + nombre);
                checkBox.setTextColor(Color.parseColor("#183B4E"));
                checkBox.setTextSize(15);
                checkBox.setPadding(8, 8, 8, 8);

                // MOSTRAR ESTADO ACTUAL
                checkBox.setChecked(estado.equals("Completada"));

                // BUSCAR LA PRIMERA ACTIVIDAD PENDIENTE
                if (estado.equals("Pendiente")
                        && codigoProximaActividad == -1) {

                    codigoProximaActividad = codigo;

                    binding.txtHorarioProxima.setText(
                            "Próxima actividad · " + hora
                    );

                    binding.txtProximaActividad.setText(nombre);
                }

                // ACTUALIZAR ESTADO EN SQLITE
                checkBox.setOnCheckedChangeListener(
                        (buttonView, isChecked) -> {

                            String nuevoEstado;

                            if (isChecked) {
                                nuevoEstado = "Completada";
                            } else {
                                nuevoEstado = "Pendiente";
                            }

                            manager.actualizarEstado(codigo, nuevoEstado);

                            cargarInformacion();
                        }
                );

                // AGREGAR CHECKBOX A LA AGENDA
                LinearLayout.LayoutParams parametros =
                        new LinearLayout.LayoutParams(
                                LinearLayout.LayoutParams.MATCH_PARENT,
                                LinearLayout.LayoutParams.WRAP_CONTENT
                        );

                parametros.bottomMargin = 8;

                binding.contenedorAgenda.addView(
                        checkBox,
                        parametros
                );

            } while (resultado.moveToNext());

        } else {

            // MENSAJE CUANDO NO HAY ACTIVIDADES
            TextView mensaje = new TextView(this);

            mensaje.setText(
                    "No tienes actividades programadas para hoy."
            );

            mensaje.setTextColor(Color.parseColor("#607D83"));
            mensaje.setTextSize(15);
            mensaje.setPadding(8, 12, 8, 12);

            binding.contenedorAgenda.addView(mensaje);
        }

        resultado.close();

        // ACTUALIZAR TARJETA DE PROXIMA ACTIVIDAD
        if (codigoProximaActividad == -1) {

            binding.txtHorarioProxima.setText("Próxima actividad");

            binding.txtProximaActividad.setText(
                    "No tienes actividades pendientes"
            );

            binding.btnMarcarProxima.setEnabled(false);

        } else {

            binding.btnMarcarProxima.setEnabled(true);
        }
    }
}
