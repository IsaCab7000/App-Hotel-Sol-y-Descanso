package com.example.hotelsolydescanso;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import android.view.WindowManager;
import androidx.appcompat.app.AppCompatActivity;

import com.example.hotelsolydescanso.gestor.GestorHabitaciones;
import com.example.hotelsolydescanso.modelo.EstadoHabitacion;
import com.example.hotelsolydescanso.modelo.Habitacion;
import com.example.hotelsolydescanso.modelo.TipoHabitacion;

public class RegistrarHabitacionActivity extends AppCompatActivity {

    private EditText etNumeroHabitacion, etCapacidadHabitacion;
    private Spinner spTipoHabitacion, spEstadoHabitacion;
    private TextView btnRegistrarHabitacion;

    private GestorHabitaciones gestorHabitaciones;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getWindow().setSoftInputMode(WindowManager.LayoutParams.SOFT_INPUT_ADJUST_PAN);
        setContentView(R.layout.activity_registrar_habitacion);
        BottomNavHelper.setup(this, 3);
        gestorHabitaciones = new GestorHabitaciones(this);

        etNumeroHabitacion = findViewById(R.id.etNumeroHabitacion);
        etCapacidadHabitacion = findViewById(R.id.etCapacidadHabitacion);
        spTipoHabitacion = findViewById(R.id.spTipoHabitacion);
        spEstadoHabitacion = findViewById(R.id.spEstadoHabitacion);
        btnRegistrarHabitacion = findViewById(R.id.btnRegistrarHabitacion);

        ArrayAdapter<TipoHabitacion> adaptadorTipo = new ArrayAdapter<>(
                this, android.R.layout.simple_spinner_dropdown_item, TipoHabitacion.values());
        spTipoHabitacion.setAdapter(adaptadorTipo);

        ArrayAdapter<EstadoHabitacion> adaptadorEstado = new ArrayAdapter<>(
                this, android.R.layout.simple_spinner_dropdown_item, EstadoHabitacion.values());
        spEstadoHabitacion.setAdapter(adaptadorEstado);

        btnRegistrarHabitacion.setOnClickListener(v -> registrarHabitacion());
    }

    private void registrarHabitacion() {
        String codigoTexto = etNumeroHabitacion.getText().toString().trim();
        String capacidadTexto = etCapacidadHabitacion.getText().toString().trim();

        if (codigoTexto.isEmpty()) {
            mostrarError("Ingrese el número de habitación");
            return;
        }

        if (!codigoTexto.matches("\\d+")) {
            mostrarError("El número de habitación debe contener solo dígitos");
            return;
        }

        if (capacidadTexto.isEmpty()) {
            mostrarError("Ingrese la capacidad de la habitación");
            return;
        }

        if (!capacidadTexto.matches("\\d+")) {
            mostrarError("La capacidad debe ser un número entero válido");
            return;
        }

        int capacidad = Integer.parseInt(capacidadTexto);
        if (capacidad <= 0) {
            mostrarError("La capacidad debe ser mayor a cero");
            return;
        }

        int numero = Integer.parseInt(codigoTexto);

        if (gestorHabitaciones.buscarPorNumero(numero) != null) {
            mostrarError("Ya existe una habitación con ese número");
            return;
        }

        TipoHabitacion tipo = (TipoHabitacion) spTipoHabitacion.getSelectedItem();
        EstadoHabitacion estado = (EstadoHabitacion) spEstadoHabitacion.getSelectedItem();

        Habitacion nuevaHabitacion = new Habitacion(numero, tipo, estado);
        gestorHabitaciones.registrar(nuevaHabitacion);

        Toast.makeText(this, "Habitación " + nuevaHabitacion.getCodigo() + " registrada", Toast.LENGTH_LONG).show();
        finish();
    }

    private void mostrarError(String mensaje) {
        DialogoUtil.mostrarError(this, mensaje);
    }
}
