package com.example.planify_day;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

import com.example.planify_day.databinding.ActivityCalendarioBinding;

public class Activity_calendario extends AppCompatActivity {

    // paso 1 declaro la variable binding
    private ActivityCalendarioBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // paso 2 asigno
        binding = ActivityCalendarioBinding.inflate(getLayoutInflater());

        setContentView(binding.getRoot());

    }
}
