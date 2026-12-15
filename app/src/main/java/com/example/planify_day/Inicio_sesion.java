package com.example.planify_day;

import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.planify_day.controller.Controller_calendario;
import com.example.planify_day.databinding.ActivityInicioSesionBinding;
import com.example.planify_day.model.Manager;

public class Inicio_sesion extends AppCompatActivity {

    private ActivityInicioSesionBinding binding;
    private Manager manager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        binding = ActivityInicioSesionBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        manager = new Manager(this);

        binding.btnIniciarSesion.setOnClickListener(v -> {

            String usuario = binding.edtCorreoUsuario.getText().toString().trim();
            String contrasena = binding.edtContrasena.getText().toString().trim();

            if (usuario.isEmpty() || contrasena.isEmpty()) {

                Toast.makeText(Inicio_sesion.this,
                        "Complete todos los campos",
                        Toast.LENGTH_SHORT).show();

            } else {

                Cursor resultado = manager.validarUsuario(usuario, contrasena);

                if (resultado.moveToFirst()) {

                    String nombre = resultado.getString(0);

                    resultado.close();

                    Toast.makeText(Inicio_sesion.this,
                            "Bienvenido",
                            Toast.LENGTH_SHORT).show();

                    Intent irSiguiente = new Intent(
                            Inicio_sesion.this,
                            Controller_calendario.class
                    );

                    irSiguiente.putExtra("nombreUsuario", nombre);

                    startActivity(irSiguiente);
                    finish();

                } else {

                    resultado.close();

                    Toast.makeText(Inicio_sesion.this,
                            "Usuario o contraseña incorrectos",
                            Toast.LENGTH_SHORT).show();
                }
            }
        });

        binding.txtRegistrarse.setOnClickListener(v -> {

            Intent irSiguiente = new Intent(
                    Inicio_sesion.this,
                    Registrarse.class
            );

            startActivity(irSiguiente);
        });
    }
}