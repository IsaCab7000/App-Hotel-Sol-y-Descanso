package com.example.hotelsolydescanso;

import android.os.Bundle;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import android.view.WindowManager;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.hotelsolydescanso.adapter.ReservaAdapter;
import com.example.hotelsolydescanso.gestor.GestorClientes;
import com.example.hotelsolydescanso.gestor.GestorReservas;
import com.example.hotelsolydescanso.modelo.Cliente;
import com.example.hotelsolydescanso.modelo.Reserva;

import java.util.ArrayList;

public class BuscarReservaActivity extends AppCompatActivity {

    private EditText etIdentificacion;
    private TextView btnBuscarReserva;
    private ImageView btnRegreso;
    private RecyclerView rvReservasCliente;

    private GestorClientes gestorClientes;
    private GestorReservas gestorReservas;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getWindow().setSoftInputMode(WindowManager.LayoutParams.SOFT_INPUT_ADJUST_PAN);
        setContentView(R.layout.activity_buscar_reserva);
        BottomNavHelper.setup(this, 2);

        gestorClientes = new GestorClientes(this);
        gestorReservas = new GestorReservas(this);

        etIdentificacion = findViewById(R.id.etIdentificacion);
        btnBuscarReserva = findViewById(R.id.btnBuscarReserva);
        btnRegreso = findViewById(R.id.btnRegreso);
        rvReservasCliente = findViewById(R.id.rvReservasCliente);

        rvReservasCliente.setLayoutManager(new LinearLayoutManager(this));

        btnRegreso.setOnClickListener(v -> finish());
        btnBuscarReserva.setOnClickListener(v -> buscarReservas());
    }

    private void buscarReservas() {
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
            rvReservasCliente.setAdapter(null);
            return;
        }

        ArrayList<Reserva> reservas = gestorReservas.listarPorCliente(cliente.getNombreCompleto());

        if (reservas.isEmpty()) {
            Toast.makeText(this, "Ese cliente no tiene reservas", Toast.LENGTH_SHORT).show();
        }

        rvReservasCliente.setAdapter(new ReservaAdapter(reservas));
    }

    private void mostrarError(String mensaje) {
        DialogoUtil.mostrarError(this, mensaje);
    }
}
