package com.example.hotelsolydescanso;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;


public class ReservasActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_reservas);

        BottomNavHelper.setup(this, 2);

        TextView btnCrearReserva = findViewById(R.id.btnCrearReserva);
        TextView btnBuscarReserva = findViewById(R.id.btnBuscarReserva);
        TextView btnCancelarReserva = findViewById(R.id.btnCancelarReserva);

        btnCrearReserva.setOnClickListener(v ->
                BottomNavHelper.abrirSubpantalla(this, RealizarReservaActivity.class));

        btnBuscarReserva.setOnClickListener(v ->
                BottomNavHelper.abrirSubpantalla(this, BuscarReservaActivity.class));

        btnCancelarReserva.setOnClickListener(v ->
                BottomNavHelper.abrirSubpantalla(this, CancelarReservasActivity.class));
    }
}