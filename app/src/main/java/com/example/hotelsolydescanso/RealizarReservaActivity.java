package com.example.hotelsolydescanso;

import android.app.DatePickerDialog;
import android.os.Bundle;
import android.util.Patterns;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import android.view.WindowManager;
import androidx.appcompat.app.AppCompatActivity;

import com.example.hotelsolydescanso.gestor.GestorClientes;
import com.example.hotelsolydescanso.gestor.GestorHabitaciones;
import com.example.hotelsolydescanso.gestor.GestorReservas;
import com.example.hotelsolydescanso.modelo.Cliente;
import com.example.hotelsolydescanso.modelo.Habitacion;
import com.example.hotelsolydescanso.modelo.Reserva;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Calendar;

public class RealizarReservaActivity extends AppCompatActivity {

    private EditText etNumeroHabitacion, etCantidadPersonas, etFechaEntrada, etFechaSalida, etCorreoReserva;
    private EditText etIdentificacionCliente, etNombresCliente, etApellidosCliente, etCorreoCliente;
    private TextView tvTipoHabitacion, btnBuscarHabitacion, btnBuscarCliente, btnReservar, btnCancelar;

    private GestorHabitaciones gestorHabitaciones;
    private GestorClientes gestorClientes;
    private GestorReservas gestorReservas;

    private Habitacion habitacionSeleccionada;
    private LocalDate fechaEntradaSeleccionada;
    private LocalDate fechaSalidaSeleccionada;

    private static final DateTimeFormatter FORMATO_FECHA = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getWindow().setSoftInputMode(WindowManager.LayoutParams.SOFT_INPUT_ADJUST_RESIZE);
        setContentView(R.layout.activity_realizar_reserva);
        BottomNavHelper.setup(this, 2);
        gestorHabitaciones = new GestorHabitaciones(this);
        gestorClientes = new GestorClientes(this);
        gestorReservas = new GestorReservas(this);

        etNumeroHabitacion = findViewById(R.id.etNumeroHabitacion);
        etCantidadPersonas = findViewById(R.id.etCantidadPersonas);
        etFechaEntrada = findViewById(R.id.etFechaEntrada);
        etFechaSalida = findViewById(R.id.etFechaSalida);
        etCorreoReserva = findViewById(R.id.etCorreoReserva);
        etIdentificacionCliente = findViewById(R.id.etIdentificacionCliente);
        etNombresCliente = findViewById(R.id.etNombresCliente);
        etApellidosCliente = findViewById(R.id.etApellidosCliente);
        etCorreoCliente = findViewById(R.id.etCorreoCliente);

        tvTipoHabitacion = findViewById(R.id.tvTipoHabitacion);
        btnBuscarHabitacion = findViewById(R.id.btnBuscarHabitacion);
        btnBuscarCliente = findViewById(R.id.btnBuscarCliente);
        btnReservar = findViewById(R.id.btnReservar);
        btnCancelar = findViewById(R.id.btnCancelar);

        btnBuscarHabitacion.setOnClickListener(v -> buscarHabitacion());
        btnBuscarCliente.setOnClickListener(v -> buscarCliente());
        etFechaEntrada.setOnClickListener(v -> mostrarSelectorFecha(true));
        etFechaSalida.setOnClickListener(v -> mostrarSelectorFecha(false));
        btnReservar.setOnClickListener(v -> confirmarReserva());
        btnCancelar.setOnClickListener(v -> finish());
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
            tvTipoHabitacion.setText("");
            return;
        }

        tvTipoHabitacion.setText(habitacionSeleccionada.getTipo().name());
    }

    private void buscarCliente() {
        String cedula = etIdentificacionCliente.getText().toString().trim();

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
            Toast.makeText(this, "Cliente no encontrado, complete sus datos", Toast.LENGTH_SHORT).show();
            return;
        }

        etNombresCliente.setText(cliente.getNombres());
        etApellidosCliente.setText(cliente.getApellidos());
        etCorreoCliente.setText(cliente.getCorreo());
    }

    private void mostrarSelectorFecha(boolean esEntrada) {
        Calendar calendario = Calendar.getInstance();

        DatePickerDialog dialogo = new DatePickerDialog(
                this,
                android.R.style.Theme_Material_Light_Dialog_Alert,
                (view, anio, mes, dia) -> {
            LocalDate fechaSeleccionada = LocalDate.of(anio, mes + 1, dia);

            if (fechaSeleccionada.isBefore(LocalDate.now())) {
                mostrarError("No puede seleccionar una fecha anterior a hoy");
                return;
            }

            String textoFormateado = fechaSeleccionada.format(FORMATO_FECHA);

            if (esEntrada) {
                fechaEntradaSeleccionada = fechaSeleccionada;
                etFechaEntrada.setText(textoFormateado);
            } else {
                fechaSalidaSeleccionada = fechaSeleccionada;
                etFechaSalida.setText(textoFormateado);
            }
        },
                calendario.get(Calendar.YEAR),
                calendario.get(Calendar.MONTH),
                calendario.get(Calendar.DAY_OF_MONTH)
        );

        dialogo.getDatePicker().setMinDate(System.currentTimeMillis() - 1000);
        dialogo.show();
    }

    private void confirmarReserva() {

        if (habitacionSeleccionada == null) {
            mostrarError("Busque y seleccione una habitación válida");
            return;
        }

        if (fechaEntradaSeleccionada == null || fechaSalidaSeleccionada == null) {
            mostrarError("Seleccione ambas fechas");
            return;
        }

        if (!fechaSalidaSeleccionada.isAfter(fechaEntradaSeleccionada)) {
            mostrarError("La fecha de salida debe ser posterior a la de entrada");
            return;
        }

        String cedula = etIdentificacionCliente.getText().toString().trim();
        String nombres = etNombresCliente.getText().toString().trim();
        String apellidos = etApellidosCliente.getText().toString().trim();
        String correoCliente = etCorreoCliente.getText().toString().trim();

        if (cedula.isEmpty() || !cedula.matches("\\d{10}")) {
            mostrarError("Ingrese una identificación válida (10 dígitos)");
            return;
        }

        if (nombres.isEmpty() || apellidos.isEmpty()) {
            mostrarError("Complete los datos del cliente");
            return;
        }

        if (!correoCliente.isEmpty() && !Patterns.EMAIL_ADDRESS.matcher(correoCliente).matches()) {
            mostrarError("Ingrese un correo válido para el cliente");
            return;
        }

        if (gestorReservas.existeSolapamiento(habitacionSeleccionada.getNumero(), fechaEntradaSeleccionada, fechaSalidaSeleccionada)) {
            mostrarError("Esa habitación ya está reservada en esas fechas");
            return;
        }

        Cliente cliente = gestorClientes.buscarPorCedula(cedula);
        if (cliente == null) {
            String telefonoVacio = "";
            cliente = new Cliente(cedula, nombres, apellidos, telefonoVacio, correoCliente);
            gestorClientes.registrar(cliente);
        }

        long noches = java.time.temporal.ChronoUnit.DAYS.between(fechaEntradaSeleccionada, fechaSalidaSeleccionada);
        BigDecimal total = habitacionSeleccionada.getTarifaBase().multiply(BigDecimal.valueOf(noches));

        try {
            Reserva nuevaReserva = new Reserva(
                    gestorReservas.generarSiguienteId(),
                    cliente.getNombreCompleto(),
                    habitacionSeleccionada.getNumero(),
                    fechaEntradaSeleccionada,
                    fechaSalidaSeleccionada,
                    total
            );

            gestorReservas.registrar(nuevaReserva);

            Toast.makeText(this, "Reserva creada: " + nuevaReserva.getIdReserva(), Toast.LENGTH_LONG).show();
            finish();

        } catch (IllegalArgumentException e) {
            mostrarError(e.getMessage());
        }
    }

    private void mostrarError(String mensaje) {
        DialogoUtil.mostrarError(this, mensaje);
    }
}
