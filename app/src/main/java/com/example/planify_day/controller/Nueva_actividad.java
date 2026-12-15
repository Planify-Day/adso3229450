package com.example.planify_day.controller;
import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.planify_day.databinding.ActivityNuevaActividadBinding;
import com.example.planify_day.model.Actividad;
import com.example.planify_day.model.Manager;

public class Nueva_actividad extends AppCompatActivity {

    ActivityNuevaActividadBinding binding;
    Manager manager;
    String fechaSeleccionada;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        binding = ActivityNuevaActividadBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        manager = new Manager(this);

        fechaSeleccionada = getIntent().getStringExtra("fechaSeleccionada");

        if (fechaSeleccionada != null) {
            binding.txtFechaActividad.setText(fechaSeleccionada);
        }

        binding.btnGuardarActividad.setOnClickListener(v -> guardarActividad());

        binding.btnCancelarActividad.setOnClickListener(v -> finish());
    }

    private void guardarActividad() {

        String nombre = binding.edtNombreActividad.getText().toString().trim();
        String descripcion = binding.edtDescripcionActividad.getText().toString().trim();
        String hora = binding.edtHoraActividad.getText().toString().trim();
        String momento = binding.spMomentoActividad.getSelectedItem().toString();

        if (nombre.isEmpty() || fechaSeleccionada == null ||
                hora.isEmpty() || binding.spMomentoActividad.getSelectedItemPosition() == 0) {

            Toast.makeText(this, "Completa los campos obligatorios", Toast.LENGTH_SHORT).show();
            return;
        }

        Actividad actividad = new Actividad(
                0,
                nombre,
                descripcion,
                fechaSeleccionada,
                hora,
                momento,
                "Pendiente"
        );

        long resultado = manager.insertActividad(actividad);

        if (resultado != -1) {
            Toast.makeText(this, "Actividad guardada correctamente", Toast.LENGTH_SHORT).show();
            finish();
        } else {
            Toast.makeText(this, "No se pudo guardar la actividad", Toast.LENGTH_SHORT).show();
        }
    }
}
