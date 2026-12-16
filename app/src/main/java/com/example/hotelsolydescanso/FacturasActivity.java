package com.example.hotelsolydescanso;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class FacturasActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_facturas);
        BottomNavHelper.setup(this, 4);

        TextView btnGenerarFactura = findViewById(R.id.btnGenerarFactura);
        TextView btnVerFacturas = findViewById(R.id.btnVerFacturas);
        // btnBuscarFactura: si quieres una pantalla dedicada de "buscar factura por id",
        // avísame y la agregamos; por ahora VerFacturasActivity permite verlas todas.

        btnGenerarFactura.setOnClickListener(v ->
                BottomNavHelper.abrirSubpantalla(this, GenerarFacturaActivity.class));

        btnVerFacturas.setOnClickListener(v ->
                BottomNavHelper.abrirSubpantalla(this, VerFacturasActivity.class));
    }
}
