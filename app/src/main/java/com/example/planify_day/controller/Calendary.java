package com.example.planify_day.controller;

import android.content.Intent;
import android.os.Bundle;
import android.graphics.Color;
import android.view.View;
import android.widget.GridLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.planify_day.databinding.ActivityCalendaryBinding;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;

public class Calendary extends AppCompatActivity {

    private ActivityCalendaryBinding binding;

    private Calendar calendario;
    private int diaSeleccionado = 0;

    private TextView[] dias = new TextView[31];

    private Locale idioma = new Locale("es", "CO");

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        WindowCompat.enableEdgeToEdge(getWindow());

        binding = ActivityCalendaryBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        ViewCompat.setOnApplyWindowInsetsListener(binding.mainCalendario, (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());

            v.setPadding(
                    v.getPaddingLeft(),
                    systemBars.top,
                    v.getPaddingRight(),
                    systemBars.bottom
            );

            return insets;
        });

        calendario = Calendar.getInstance();
        calendario.set(2026, Calendar.DECEMBER, 1);

        // GUARDAR LOS TEXTVIEW DE LOS DIAS
        dias[0] = binding.dia01;
        dias[1] = binding.dia02;
        dias[2] = binding.dia03;
        dias[3] = binding.dia04;
        dias[4] = binding.dia05;
        dias[5] = binding.dia06;
        dias[6] = binding.dia07;
        dias[7] = binding.dia08;
        dias[8] = binding.dia09;
        dias[9] = binding.dia10;
        dias[10] = binding.dia11;
        dias[11] = binding.dia12;
        dias[12] = binding.dia13;
        dias[13] = binding.dia14;
        dias[14] = binding.dia15;
        dias[15] = binding.dia16;
        dias[16] = binding.dia17;
        dias[17] = binding.dia18;
        dias[18] = binding.dia19;
        dias[19] = binding.dia20;
        dias[20] = binding.dia21;
        dias[21] = binding.dia22;
        dias[22] = binding.dia23;
        dias[23] = binding.dia24;
        dias[24] = binding.dia25;
        dias[25] = binding.dia26;
        dias[26] = binding.dia27;
        dias[27] = binding.dia28;
        dias[28] = binding.dia29;
        dias[29] = binding.dia30;
        dias[30] = binding.dia31;

        actualizarCalendario();

        // MES ANTERIOR
        binding.btnMesAnterior.setOnClickListener(v -> {
            calendario.add(Calendar.MONTH, -1);
            diaSeleccionado = 0;
            actualizarCalendario();
        });

        // MES SIGUIENTE
        binding.btnMesSiguiente.setOnClickListener(v -> {
            calendario.add(Calendar.MONTH, 1);
            diaSeleccionado = 0;
            actualizarCalendario();
        });

        // VER ACTIVIDADES DEL DIA
        binding.btnVerActividades.setOnClickListener(v -> {

            if (diaSeleccionado == 0) {
                Toast.makeText(this,
                        "Primero selecciona un día",
                        Toast.LENGTH_SHORT).show();
            } else {

                String fecha = obtenerFecha(diaSeleccionado);

                Intent intent = new Intent(
                        Calendary.this, Actividades_dia.class);

                intent.putExtra("fechaSeleccionada", fecha);
                startActivity(intent);
            }
        });

        // VOLVER AL INICIO
        binding.btnVolverInicio.setOnClickListener(v -> {
            Intent intent = new Intent(
                    Calendary.this, Controller_calendario.class);

            startActivity(intent);
            finish();
        });
    }

    // ACTUALIZAR EL CALENDARIO
    private void actualizarCalendario() {

        String nombreMes = calendario.getDisplayName(
                Calendar.MONTH, Calendar.LONG, idioma);

        binding.txtMes.setText(
                nombreMes.toUpperCase(idioma) + " " +
                        calendario.get(Calendar.YEAR));

        Calendar primerDia = (Calendar) calendario.clone();
        primerDia.set(Calendar.DAY_OF_MONTH, 1);

        int posicionInicial = primerDia.get(Calendar.DAY_OF_WEEK)
                - Calendar.MONDAY;

        if (posicionInicial < 0) {
            posicionInicial = 6;
        }

        int cantidadDias = calendario.getActualMaximum(
                Calendar.DAY_OF_MONTH);

        GridLayout grid = binding.gridCalendario;

        // OCULTAR LOS DIAS QUE NO CORRESPONDEN AL MES
        for (int i = 0; i < 31; i++) {

            dias[i].setVisibility(View.GONE);
            dias[i].setOnClickListener(null);
            dias[i].setBackgroundColor(Color.TRANSPARENT);
        }

        // MOSTRAR LOS ESPACIOS INICIALES
        TextView espacio = binding.espacioInicial;

        GridLayout.LayoutParams parametrosEspacio =
                new GridLayout.LayoutParams();

        parametrosEspacio.width = 0;
        parametrosEspacio.height = 48;
        parametrosEspacio.columnSpec =
                GridLayout.spec(GridLayout.UNDEFINED, 1f);

        espacio.setLayoutParams(parametrosEspacio);
        espacio.setVisibility(View.VISIBLE);

        // POSICIONAR LOS DIAS DEL MES
        for (int i = 0; i < cantidadDias; i++) {

            final int numeroDia = i + 1;

            TextView dia = dias[i];

            dia.setText(String.valueOf(numeroDia));

            GridLayout.LayoutParams parametros =
                    new GridLayout.LayoutParams();

            parametros.width = 0;
            parametros.height = 48;
            parametros.columnSpec =
                    GridLayout.spec(GridLayout.UNDEFINED, 1f);

            dia.setLayoutParams(parametros);

            dia.setVisibility(View.VISIBLE);

            dia.setOnClickListener(v -> {

                diaSeleccionado = numeroDia;

                String fecha = obtenerFecha(numeroDia);

                binding.txtDiaSeleccionado.setText(fecha);

                for (int j = 0; j < cantidadDias; j++) {
                    dias[j].setBackgroundColor(Color.TRANSPARENT);
                }

                dia.setBackgroundColor(
                        Color.parseColor("#F8DCE8"));

                Toast.makeText(Calendary.this,
                        "Día seleccionado: " + numeroDia,
                        Toast.LENGTH_SHORT).show();

                binding.txtActividadesDia.setText(
                        "Pulsa Ver actividades del día para consultar tu agenda."
                );
            });
        }

        // LIMPIAR FECHA ANTERIOR
        binding.txtDiaSeleccionado.setText(
                "Selecciona un día del calendario");

        binding.txtActividadesDia.setText(
                "Aquí aparecerán las actividades del día seleccionado.");
    }


    public String obtenerFecha(int dia) {

        Calendar fecha = (Calendar) calendario.clone();

        fecha.set(Calendar.DAY_OF_MONTH, dia);

        SimpleDateFormat formato = new SimpleDateFormat(
                "EEEE, d 'de' MMMM 'de' yyyy", idioma);

        String resultado = formato.format(fecha.getTime());

        return resultado.substring(0, 1).toUpperCase(idioma)
                + resultado.substring(1);
    }

}
