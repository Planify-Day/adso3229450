package com.example.planify_day;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.planify_day.databinding.ActivityRegistrarseBinding;
import com.example.planify_day.model.Manager;

public class Registrarse extends AppCompatActivity {

    private ActivityRegistrarseBinding binding;
    private Manager manager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        binding = ActivityRegistrarseBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        manager = new Manager(this);

        // BOTON REGISTRAR
        binding.btnRegistrar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String nombre = binding.edtNombre.getText().toString().trim();
                String correo = binding.edtCorreo.getText().toString().trim();
                String usuario = binding.edtUsuario.getText().toString().trim();
                String contrasena = binding.edtContrasena.getText().toString().trim();
                String confirmarContrasena = binding.edtConfirmarContrasena
                        .getText().toString().trim();

                // VALIDAR CAMPOS VACIOS
                if (nombre.isEmpty() || correo.isEmpty() || usuario.isEmpty()
                        || contrasena.isEmpty() || confirmarContrasena.isEmpty()) {

                    Toast.makeText(Registrarse.this,
                            "Complete todos los campos",
                            Toast.LENGTH_SHORT).show();

                    // VALIDAR CONTRASEÑAS
                } else if (!contrasena.equals(confirmarContrasena)) {

                    Toast.makeText(Registrarse.this,
                            "Las contraseñas no coinciden",
                            Toast.LENGTH_SHORT).show();

                } else {

                    // GUARDAR USUARIO EN LA BASE DE DATOS
                    long resultado = manager.insertarUsuario(
                            nombre,
                            correo,
                            usuario,
                            contrasena
                    );

                    if (resultado != -1) {

                        Toast.makeText(Registrarse.this,
                                "Registro exitoso",
                                Toast.LENGTH_SHORT).show();

                        // IR AL INICIO DE SESION
                        Intent irSiguiente = new Intent(
                                Registrarse.this,
                                Inicio_sesion.class
                        );

                        startActivity(irSiguiente);
                        finish();

                    } else {

                        Toast.makeText(Registrarse.this,
                                "No se pudo registrar el usuario",
                                Toast.LENGTH_SHORT).show();
                    }
                }
            }
        });

        // IR A INICIAR SESION
        binding.txtIniciarSesion.setOnClickListener(v -> {

            Intent irSiguiente = new Intent(
                    Registrarse.this,
                    Inicio_sesion.class
            );

            startActivity(irSiguiente);
        });
    }
}
