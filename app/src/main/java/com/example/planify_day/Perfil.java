package com.example.planify_day;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;
import android.graphics.Color;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;

import com.example.planify_day.databinding.ActivityPerfilBinding;
import com.example.planify_day.model.Manager;
import com.example.planify_day.model.PerfilModel;

public class Perfil extends AppCompatActivity {

    private ActivityPerfilBinding binding;
    private Manager manager;
    private int notificacionesActivas = 0;
    private int temaOscuroActivo = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityPerfilBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        manager = new Manager(this);
        cargarPerfilGuardado();
        actualizarTextosEstado();
        aplicarTemaVisual();

        binding.btnNotificaciones.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                notificacionesActivas = (notificacionesActivas == 1) ? 0 : 1;
                actualizarTextosEstado();
                guardarEstadoActual(false);
                String msg = (notificacionesActivas == 1)
                        ? "Notificaciones: ON (guardado en BD)"
                        : "Notificaciones: OFF (guardado en BD)";
                Toast.makeText(Perfil.this, msg, Toast.LENGTH_SHORT).show();
            }
        });

        binding.btnTemaOscuro.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                temaOscuroActivo = (temaOscuroActivo == 1) ? 0 : 1;
                actualizarTextosEstado();
                guardarEstadoActual(false);
                aplicarTemaVisual();
            }
        });

        binding.btnGuardarPerfil.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String nombre = binding.txtNombreUsuario.getText().toString().trim();
                String correo = binding.txtCorreoUsuario.getText().toString().trim();

                if (nombre.isEmpty() && correo.isEmpty()) {
                    Toast.makeText(Perfil.this, "Ingresa al menos nombre o correo", Toast.LENGTH_SHORT).show();
                    return;
                }

                long resul = guardarEstadoActual(true);
                if (resul != -1) {
                    Toast.makeText(Perfil.this, "Perfil guardado en base de datos", Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(Perfil.this, "Error al guardar el perfil", Toast.LENGTH_SHORT).show();
                }
            }
        });

        binding.btnIrTareas.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(Perfil.this, Tareas.class);
                startActivity(intent);
            }
        });
    }

    private long guardarEstadoActual(boolean usarTrim) {
        String nombre = usarTrim
                ? binding.txtNombreUsuario.getText().toString().trim()
                : binding.txtNombreUsuario.getText().toString();
        String correo = usarTrim
                ? binding.txtCorreoUsuario.getText().toString().trim()
                : binding.txtCorreoUsuario.getText().toString();

        PerfilModel perfil = new PerfilModel(nombre, correo, notificacionesActivas, temaOscuroActivo);
        return manager.guardarPerfil(perfil);
    }

    private void cargarPerfilGuardado() {
        PerfilModel perfil = manager.obtenerPerfil();
        if (perfil != null) {
            binding.txtNombreUsuario.setText(perfil.getNombre());
            binding.txtCorreoUsuario.setText(perfil.getCorreo());
            notificacionesActivas = perfil.getNotificaciones();
            temaOscuroActivo = perfil.getTemaOscuro();
        }
    }

    private void actualizarTextosEstado() {
        binding.btnNotificaciones.setText(
                (notificacionesActivas == 1) ? "Notificaciones: Activadas" : "Notificaciones: Desactivadas"
        );
        binding.btnTemaOscuro.setText(
                (temaOscuroActivo == 1) ? "Tema: Oscuro" : "Tema: Claro"
        );
    }


    private void aplicarTemaVisual() {
        if (temaOscuroActivo == 1) {
            binding.main.setBackgroundColor(Color.parseColor("#0F172A"));
            binding.txtTituloPerfil.setTextColor(Color.parseColor("#F4F7F6"));
        } else {
            binding.main.setBackgroundColor(Color.parseColor("#F4F7F6"));
            binding.txtTituloPerfil.setTextColor(Color.parseColor("#183B4E"));
        }
    }
}