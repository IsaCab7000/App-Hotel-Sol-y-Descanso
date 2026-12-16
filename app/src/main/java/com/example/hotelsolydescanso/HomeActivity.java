package com.example.hotelsolydescanso;

import android.content.Intent;
import android.os.Bundle;
import android.widget.LinearLayout;
import android.view.View;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.appcompat.app.AppCompatActivity;
import android.widget.TextView;
import com.example.hotelsolydescanso.gestor.GestorHabitaciones;
import com.example.hotelsolydescanso.gestor.GestorClientes;
import com.example.hotelsolydescanso.modelo.Habitacion;
import com.example.hotelsolydescanso.modelo.EstadoHabitacion;
import java.util.ArrayList;

public class HomeActivity extends AppCompatActivity {
    private Usuario usuarioActual;

    private LinearLayout btnCrearReserva;
    private LinearLayout cardHabitaciones, cardClientes,cardHabitacionesOcupadas ;
    private TextView tvNumHabitaciones, tvNumClientes, tvNumHabitacionesOcupadas;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_home);

        BottomNavHelper.setup(this, 1);

        // 2. Conectar el Menú Lateral (Drawer)

        // ==========================================
        // RECIBIR USUARIO DEL LOGIN
        // ==========================================

        usuarioActual = (Usuario) getIntent().getSerializableExtra("usuario");


        if (usuarioActual == null) {

            DialogoUtil.mostrar(
                    this,
                    "Error",
                    "No se pudo obtener el usuario",
                    this::finish
            );
            return;
        }


        // ==========================================
        // CONECTAR XML
        // ==========================================

        btnCrearReserva = findViewById(R.id.btnCrearReserva);

        cardHabitaciones = findViewById(R.id.cardHabitaciones);
        tvNumHabitaciones = findViewById(R.id.tvNumHabitaciones);
        cardClientes = findViewById(R.id.cardClientes);
        tvNumClientes = findViewById(R.id.tvNumClientes);
        cardHabitacionesOcupadas = findViewById(R.id.cardHabitacionesOcupadas);
        tvNumHabitacionesOcupadas = findViewById(R.id.tvNumHabitacionesOcupadas);

        actualizarContadores();

        // ==========================================
        // CREAR RESERVA
        // ==========================================

        btnCrearReserva.setOnClickListener(v -> {

            Intent intent = new Intent(
                    HomeActivity.this,
                    RealizarReservaActivity.class
            );

            intent.putExtra(
                    "usuario",
                    usuarioActual
            );

            startActivity(intent);
        });


        // ==========================================
        // HABITACIONES
        // ==========================================

        cardHabitaciones.setOnClickListener(v -> {

            Intent intent = new Intent(
                    HomeActivity.this,
                    HabitacionesActivity.class
            );

            intent.putExtra(
                    "usuario",
                    usuarioActual
            );

            startActivity(intent);
        });

    }
    private void actualizarContadores() {
        GestorHabitaciones gestorHabitaciones = new GestorHabitaciones(this);
        GestorClientes gestorClientes = new GestorClientes(this);

        ArrayList<Habitacion> todasHabitaciones = gestorHabitaciones.listarTodas();
        int totalDisponibles = gestorHabitaciones.listarDisponibles().size();

        int totalOcupadas = 0;
        for (Habitacion h : todasHabitaciones) {
            if (h.getEstado() == EstadoHabitacion.OCUPADA) {
                totalOcupadas++;
            }
        }

        int totalClientes = gestorClientes.listarTodos().size();

        tvNumHabitaciones.setText(String.valueOf(totalDisponibles));
        tvNumClientes.setText(String.valueOf(totalClientes));
        tvNumHabitacionesOcupadas.setText(String.valueOf(totalOcupadas));
    }
}