package com.example.hotelsolydescanso;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import android.view.WindowManager;
import androidx.appcompat.app.AppCompatActivity;

import com.example.hotelsolydescanso.gestor.GestorHabitaciones;
import com.example.hotelsolydescanso.modelo.EstadoHabitacion;
import com.example.hotelsolydescanso.modelo.Habitacion;

public class Estadohabitacionactivity extends AppCompatActivity {

    private EditText etNumeroHabitacion;
    private TextView btnBuscarHabitacion, btnGuardarEstado;
    private ImageView btnRegreso;

    private View clDatosEstadoHabitacion;
    private TextView tvNumeroHabitacion, tvTipoHabitacion, tvCapacidadHabitacion;
    private Spinner spEstadoHabitacion;

    private GestorHabitaciones gestorHabitaciones;
    private Habitacion habitacionSeleccionada;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getWindow().setSoftInputMode(WindowManager.LayoutParams.SOFT_INPUT_ADJUST_PAN);
        setContentView(R.layout.activity_estado_habitacion);
        BottomNavHelper.setup(this, 3);
        gestorHabitaciones = new GestorHabitaciones(this);

        etNumeroHabitacion = findViewById(R.id.etNumeroHabitacion);
        btnBuscarHabitacion = findViewById(R.id.btnBuscarHabitacion);
        btnGuardarEstado = findViewById(R.id.btnGuardarEstado);
        btnRegreso = findViewById(R.id.btnRegreso);

        clDatosEstadoHabitacion = findViewById(R.id.clDatosEstadoHabitacion);
        tvNumeroHabitacion = findViewById(R.id.tvNumeroHabitacion);
        tvTipoHabitacion = findViewById(R.id.tvTipoHabitacion);
        tvCapacidadHabitacion = findViewById(R.id.tvCapacidadHabitacion);
        spEstadoHabitacion = findViewById(R.id.spEstadoHabitacion);

        ArrayAdapter<EstadoHabitacion> adaptadorEstado = new ArrayAdapter<>(
                this, android.R.layout.simple_spinner_dropdown_item, EstadoHabitacion.values());
        spEstadoHabitacion.setAdapter(adaptadorEstado);

        clDatosEstadoHabitacion.setVisibility(View.GONE);

        btnRegreso.setOnClickListener(v -> finish());
        btnBuscarHabitacion.setOnClickListener(v -> buscarHabitacion());
        btnGuardarEstado.setOnClickListener(v -> guardarEstado());
    }

    private void buscarHabitacion() {
        String codigo = etNumeroHabitacion.getText().toString().trim();

        if (codigo.isEmpty()) {
            mostrarError("Ingrese un número de habitación");
            return;
        }

        if (!codigo.matches("\\d+")) {
            mostrarError("El número de habitación debe contener solo dígitos");
            return;
        }

        habitacionSeleccionada = gestorHabitaciones.buscarPorCodigo(codigo);

        if (habitacionSeleccionada == null) {
            mostrarError("Habitación no encontrada");
            clDatosEstadoHabitacion.setVisibility(View.GONE);
            return;
        }

        clDatosEstadoHabitacion.setVisibility(View.VISIBLE);
        tvNumeroHabitacion.setText(habitacionSeleccionada.getCodigo());
        tvTipoHabitacion.setText(habitacionSeleccionada.getTipo().name());
        tvCapacidadHabitacion.setText("$" + habitacionSeleccionada.getTarifaBase());

        ArrayAdapter<EstadoHabitacion> adaptador = (ArrayAdapter<EstadoHabitacion>) spEstadoHabitacion.getAdapter();
        int posicion = adaptador.getPosition(habitacionSeleccionada.getEstado());
        spEstadoHabitacion.setSelection(posicion);
    }

    private void guardarEstado() {
        if (habitacionSeleccionada == null) {
            mostrarError("Busque una habitación primero");
            return;
        }

        EstadoHabitacion nuevoEstado = (EstadoHabitacion) spEstadoHabitacion.getSelectedItem();
        gestorHabitaciones.cambiarEstado(habitacionSeleccionada.getNumero(), nuevoEstado);

        Toast.makeText(this, "Estado actualizado a " + nuevoEstado.name(), Toast.LENGTH_LONG).show();
        finish();
    }

    private void mostrarError(String mensaje) {
        DialogoUtil.mostrarError(this, mensaje);
    }
}
