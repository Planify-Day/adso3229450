
package com.example.planify_day;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

import com.example.planify_day.databinding.ActivityInicioMiDiaBinding;

public class Inicio_mi_dia extends AppCompatActivity {

    // paso 1 declaro la variable binding
    private ActivityInicioMiDiaBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // paso 2 asigno
        binding = ActivityInicioMiDiaBinding.inflate(getLayoutInflater());

        setContentView(binding.getRoot());

    }
}
