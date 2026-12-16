package com.example.hotelsolydescanso;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.hotelsolydescanso.adapter.FacturaAdapter;
import com.example.hotelsolydescanso.gestor.GestorFacturas;
import com.example.hotelsolydescanso.modelo.Factura;

import java.util.ArrayList;

public class VerFacturasActivity extends AppCompatActivity {

    private RecyclerView rvFacturas;
    private TextView tvSinFacturas;
    private ImageView btnRegreso;

    private GestorFacturas gestorFacturas;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ver_facturas);
        BottomNavHelper.setup(this, 4);
        gestorFacturas = new GestorFacturas(this);

        rvFacturas = findViewById(R.id.rvFacturas);
        tvSinFacturas = findViewById(R.id.tvSinFacturas);
        btnRegreso = findViewById(R.id.btnRegreso);

        btnRegreso.setOnClickListener(v -> finish());

        ArrayList<Factura> facturas = gestorFacturas.listarTodas();

        if (facturas.isEmpty()) {
            rvFacturas.setVisibility(View.GONE);
            tvSinFacturas.setVisibility(View.VISIBLE);
        } else {
            rvFacturas.setVisibility(View.VISIBLE);
            tvSinFacturas.setVisibility(View.GONE);

            rvFacturas.setLayoutManager(new LinearLayoutManager(this));
            rvFacturas.setAdapter(new FacturaAdapter(facturas, factura ->
                    Toast.makeText(this, "Factura " + factura.getIdFactura() + " - Total: $" + factura.getTotal(), Toast.LENGTH_LONG).show()
            ));
        }
    }
}
