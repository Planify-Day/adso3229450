package com.example.planify_day;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.CheckBox;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatDelegate;
import com.example.planify_day.model.PerfilModel;
import androidx.appcompat.app.AppCompatActivity;

import com.example.planify_day.databinding.ActivityTareasBinding;
import com.example.planify_day.model.Manager;
import com.example.planify_day.model.Tarea;

import java.util.ArrayList;
import java.util.List;

public class Tareas extends AppCompatActivity {

    private ActivityTareasBinding binding;
    private Manager manager;
    private List<Tarea> listaMostrada = new ArrayList<>();
    private String filtroActual = "TODAS"; // TODAS, PENDIENTES, COMPLETADAS

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityTareasBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        manager = new Manager(this);
        aplicarTemaGuardado();
        configurarSpinnerPrioridad();
        cargarTareas();

        binding.btnFiltroPendientes.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                filtroActual = "PENDIENTES";
                cargarTareas();
                Toast.makeText(Tareas.this, "Filtro: Pendientes", Toast.LENGTH_SHORT).show();
            }
        });

        binding.btnFiltroCompletadas.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                filtroActual = "COMPLETADAS";
                cargarTareas();
                Toast.makeText(Tareas.this, "Filtro: Completadas", Toast.LENGTH_SHORT).show();
            }
        });



        binding.btnAgregarTarea.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String nombreTarea = binding.edtNuevaTarea.getText().toString().trim();
                String prioridadSeleccionada = binding.spnPrioridad.getSelectedItem().toString();

                if (nombreTarea.isEmpty()) {
                    Toast.makeText(Tareas.this, "Escribe una tarea primero", Toast.LENGTH_SHORT).show();
                } else {
                    Tarea nueva = new Tarea(nombreTarea, prioridadSeleccionada, 0);
                    long resul = manager.insertarTarea(nueva);

                    if (resul != -1) {
                        binding.edtNuevaTarea.setText("");
                        filtroActual = "TODAS";
                        cargarTareas();
                        Toast.makeText(Tareas.this, "Tarea guardada en BD", Toast.LENGTH_SHORT).show();
                    } else {
                        Toast.makeText(Tareas.this, "Error al guardar tarea", Toast.LENGTH_SHORT).show();
                    }
                }
            }
        });

        binding.btnIrPerfil.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(Tareas.this, Perfil.class);
                startActivity(intent);
            }
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (manager != null) {
            cargarTareas();
        }
    }

    private void configurarSpinnerPrioridad() {
        String[] prioridades = {"Alta", "Media", "Baja"};
        ArrayAdapter<String> adaptador = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                prioridades
        );
        adaptador.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        binding.spnPrioridad.setAdapter(adaptador);
    }

    private void cargarTareas() {
        binding.contenedorTareas.removeAllViews();

        if ("PENDIENTES".equals(filtroActual)) {
            listaMostrada = manager.obtenerTareasPorEstado(0);
        } else if ("COMPLETADAS".equals(filtroActual)) {
            listaMostrada = manager.obtenerTareasPorEstado(1);
        } else {
            listaMostrada = manager.obtenerTareas();
        }

        if (listaMostrada.isEmpty()) {
            return;
        }

        LayoutInflater inflater = LayoutInflater.from(this);

        for (int i = 0; i < listaMostrada.size(); i++) {
            final Tarea tareaActual = listaMostrada.get(i);
            View tarjeta = inflater.inflate(R.layout.item_tarea, binding.contenedorTareas, false);

            CheckBox chkTarea = tarjeta.findViewById(R.id.chkTarea);
            TextView txtNombreTarea = tarjeta.findViewById(R.id.txtNombreTarea);
            TextView txtPrioridadTarea = tarjeta.findViewById(R.id.txtPrioridadTarea);

            txtNombreTarea.setText(tareaActual.getNombre());

            boolean estaCompletada = (tareaActual.getCompletada() == 1);
            chkTarea.setChecked(estaCompletada);

            String textoPrioridad = "Prioridad: " + tareaActual.getPrioridad()
                    + (estaCompletada ? " (Completada)" : "");
            txtPrioridadTarea.setText(textoPrioridad);

            if ("Alta".equalsIgnoreCase(tareaActual.getPrioridad())) {
                txtPrioridadTarea.setTextColor(Color.parseColor("#EF4444"));
            } else if ("Media".equalsIgnoreCase(tareaActual.getPrioridad())) {
                txtPrioridadTarea.setTextColor(Color.parseColor("#10B981"));
            } else {
                txtPrioridadTarea.setTextColor(Color.parseColor("#F59E0B"));
            }

            chkTarea.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    int nuevoEstado = chkTarea.isChecked() ? 1 : 0;
                    int filas = manager.actualizarEstadoTarea(tareaActual.getId(), nuevoEstado);
                    if (filas > 0) {
                        cargarTareas();
                    }
                }
            });

            binding.contenedorTareas.addView(tarjeta);
        }
    }
    private void aplicarTemaGuardado() {
        PerfilModel perfil = manager.obtenerPerfil();
        if (perfil != null && perfil.getTemaOscuro() == 1) {
            AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES);
            binding.main.setBackgroundColor(Color.parseColor("#0F172A"));
            binding.txtTituloTareas.setTextColor(Color.parseColor("#F4F7F6"));
        } else {
            AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO);
            binding.main.setBackgroundColor(Color.parseColor("#F4F7F6"));
            binding.txtTituloTareas.setTextColor(Color.parseColor("#183B4E"));
        }
    }
}