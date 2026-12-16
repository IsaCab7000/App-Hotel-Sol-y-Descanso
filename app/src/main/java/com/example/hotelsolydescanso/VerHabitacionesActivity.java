package com.example.hotelsolydescanso;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.hotelsolydescanso.adapter.Habitacionadapter;
import com.example.hotelsolydescanso.gestor.GestorHabitaciones;
import com.example.hotelsolydescanso.modelo.Habitacion;

import java.util.ArrayList;

public class VerHabitacionesActivity extends AppCompatActivity {

    private RecyclerView rvHabitaciones;
    private TextView tvSinHabitaciones;
    private ImageView btnRegreso;

    private GestorHabitaciones gestorHabitaciones;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ver_habitaciones);
        BottomNavHelper.setup(this, 3);
        gestorHabitaciones = new GestorHabitaciones(this);

        rvHabitaciones = findViewById(R.id.rvHabitacionesReservadas);
        tvSinHabitaciones = findViewById(R.id.tvSinHabitacionesReservadas);
        btnRegreso = findViewById(R.id.btnRegreso);

        btnRegreso.setOnClickListener(v -> finish());

        ArrayList<Habitacion> habitaciones = gestorHabitaciones.listarTodas();

        if (habitaciones.isEmpty()) {
            rvHabitaciones.setVisibility(View.GONE);
            tvSinHabitaciones.setVisibility(View.VISIBLE);
        } else {
            rvHabitaciones.setVisibility(View.VISIBLE);
            tvSinHabitaciones.setVisibility(View.GONE);

            rvHabitaciones.setLayoutManager(new LinearLayoutManager(this));
            rvHabitaciones.setAdapter(new Habitacionadapter(habitaciones));
        }
    }
}