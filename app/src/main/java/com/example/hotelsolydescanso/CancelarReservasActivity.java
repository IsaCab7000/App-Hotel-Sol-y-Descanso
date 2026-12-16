package com.example.hotelsolydescanso;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import android.view.WindowManager;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.hotelsolydescanso.adapter.ReservaCancelableAdapter;
import com.example.hotelsolydescanso.gestor.GestorClientes;
import com.example.hotelsolydescanso.gestor.GestorReservas;
import com.example.hotelsolydescanso.modelo.Cliente;
import com.example.hotelsolydescanso.modelo.Reserva;

import java.util.ArrayList;

public class CancelarReservasActivity extends AppCompatActivity {

    private EditText etIdentificacion;
    private TextView btnBuscarReservasActivas;
    private ImageView btnRegreso;
    private TextView tvReservasActuales, tvSinReservasActivas;
    private RecyclerView rvReservasActivas;

    private GestorClientes gestorClientes;
    private GestorReservas gestorReservas;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getWindow().setSoftInputMode(WindowManager.LayoutParams.SOFT_INPUT_ADJUST_PAN);
        setContentView(R.layout.activity_cancelar_reservas);
        BottomNavHelper.setup(this, 2);

        gestorClientes = new GestorClientes(this);
        gestorReservas = new GestorReservas(this);

        etIdentificacion = findViewById(R.id.etIdentificacion);
        btnBuscarReservasActivas = findViewById(R.id.btnBuscarReservasActivas);
        btnRegreso = findViewById(R.id.btnRegreso);
        tvReservasActuales = findViewById(R.id.tvReservasActuales);
        tvSinReservasActivas = findViewById(R.id.tvSinReservasActivas);
        rvReservasActivas = findViewById(R.id.rvReservasActivas);

        rvReservasActivas.setLayoutManager(new LinearLayoutManager(this));

        tvReservasActuales.setVisibility(View.GONE);
        tvSinReservasActivas.setVisibility(View.GONE);

        btnRegreso.setOnClickListener(v -> finish());
        btnBuscarReservasActivas.setOnClickListener(v -> buscarReservasActivas());
    }

    private void buscarReservasActivas() {
        String cedula = etIdentificacion.getText().toString().trim();

        if (cedula.isEmpty()) {
            mostrarError("Ingrese una identificación");
            return;
        }

        if (!cedula.matches("\\d{10}")) {
            mostrarError("La identificación debe tener 10 dígitos numéricos");
            return;
        }

        Cliente cliente = gestorClientes.buscarPorCedula(cedula);

        if (cliente == null) {
            mostrarError("Cliente no encontrado");
            return;
        }

        ArrayList<Reserva> activas = gestorReservas.listarActivasPorCliente(cliente.getNombreCompleto());

        if (activas.isEmpty()) {
            tvReservasActuales.setVisibility(View.GONE);
            tvSinReservasActivas.setVisibility(View.VISIBLE);
            rvReservasActivas.setAdapter(null);
            return;
        }

        tvReservasActuales.setVisibility(View.VISIBLE);
        tvSinReservasActivas.setVisibility(View.GONE);

        rvReservasActivas.setAdapter(new ReservaCancelableAdapter(activas, reserva -> {
            gestorReservas.cancelar(reserva.getIdReserva());
            Toast.makeText(this, "Reserva " + reserva.getIdReserva() + " cancelada", Toast.LENGTH_SHORT).show();
            buscarReservasActivas();
        }));
    }

    private void mostrarError(String mensaje) {
        DialogoUtil.mostrarError(this, mensaje);
    }
}
