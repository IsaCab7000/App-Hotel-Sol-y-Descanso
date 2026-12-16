package com.example.hotelsolydescanso;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;

import android.view.WindowManager;
import androidx.appcompat.app.AppCompatActivity;

import com.example.hotelsolydescanso.gestor.GestorHabitaciones;
import com.example.hotelsolydescanso.modelo.Habitacion;

public class BuscarHabitacionActivity extends AppCompatActivity {

    private EditText etNumeroHabitacion;
    private TextView btnBuscarHabitacion;
    private ImageView btnRegreso;

    private View clDatosHabitacion;
    private TextView tvNumeroHabitacion, tvTipoHabitacion, tvCapacidadHabitacion, tvEstadoHabitacion;
    private TextView tvHabitacionNoEncontrada;

    private GestorHabitaciones gestorHabitaciones;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getWindow().setSoftInputMode(WindowManager.LayoutParams.SOFT_INPUT_ADJUST_PAN);
        setContentView(R.layout.activity_buscar_habitacion);
        BottomNavHelper.setup(this, 3);
        gestorHabitaciones = new GestorHabitaciones(this);

        etNumeroHabitacion = findViewById(R.id.etNumeroHabitacion);
        btnBuscarHabitacion = findViewById(R.id.btnBuscarHabitacion);
        btnRegreso = findViewById(R.id.btnRegreso);

        clDatosHabitacion = findViewById(R.id.clDatosHabitacion);
        tvNumeroHabitacion = findViewById(R.id.tvNumeroHabitacion);
        tvTipoHabitacion = findViewById(R.id.tvTipoHabitacion);
        tvCapacidadHabitacion = findViewById(R.id.tvCapacidadHabitacion);
        tvEstadoHabitacion = findViewById(R.id.tvEstadoHabitacion);
        tvHabitacionNoEncontrada = findViewById(R.id.tvHabitacionNoEncontrada);

        clDatosHabitacion.setVisibility(View.GONE);
        tvHabitacionNoEncontrada.setVisibility(View.GONE);

        btnRegreso.setOnClickListener(v -> finish());
        btnBuscarHabitacion.setOnClickListener(v -> buscarHabitacion());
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

        Habitacion habitacion = gestorHabitaciones.buscarPorCodigo(codigo);

        if (habitacion == null) {
            clDatosHabitacion.setVisibility(View.GONE);
            tvHabitacionNoEncontrada.setVisibility(View.VISIBLE);
            return;
        }

        tvHabitacionNoEncontrada.setVisibility(View.GONE);
        clDatosHabitacion.setVisibility(View.VISIBLE);

        tvNumeroHabitacion.setText(habitacion.getCodigo());
        tvTipoHabitacion.setText(habitacion.getTipo().name());
        tvCapacidadHabitacion.setText("$" + habitacion.getTarifaBase());
        tvEstadoHabitacion.setText(habitacion.getEstado().name());
    }

    private void mostrarError(String mensaje) {
        DialogoUtil.mostrarError(this, mensaje);
    }
}
