package com.example.hotelsolydescanso;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class HabitacionesActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_habitaciones);
        BottomNavHelper.setup(this, 3);

        TextView btnVerHabitaciones = findViewById(R.id.btnVerHabitaciones);
        TextView btnBuscarHabitacion = findViewById(R.id.btnBuscarHabitacion);
        TextView btnRegistrarHabitacion = findViewById(R.id.btnRegistrarHabitacion);
        TextView btnEstadoHabitacion = findViewById(R.id.btnEstadoHabitacion);

        btnVerHabitaciones.setOnClickListener(v ->
                BottomNavHelper.abrirSubpantalla(this, VerHabitacionesActivity.class));

        btnBuscarHabitacion.setOnClickListener(v ->
                BottomNavHelper.abrirSubpantalla(this, BuscarHabitacionActivity.class));

        btnRegistrarHabitacion.setOnClickListener(v ->
                BottomNavHelper.abrirSubpantalla(this, RegistrarHabitacionActivity.class));

        btnEstadoHabitacion.setOnClickListener(v ->
                BottomNavHelper.abrirSubpantalla(this, Estadohabitacionactivity.class));
    }
}