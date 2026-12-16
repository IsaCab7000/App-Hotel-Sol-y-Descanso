package com.example.hotelsolydescanso;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;

import android.view.WindowManager;
import android.app.AlertDialog;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.view.LayoutInflater;
import android.view.Window;
import androidx.appcompat.app.AppCompatActivity;
import java.math.RoundingMode;

import com.example.hotelsolydescanso.gestor.GestorClientes;
import com.example.hotelsolydescanso.gestor.GestorFacturas;
import com.example.hotelsolydescanso.gestor.GestorReservas;
import com.example.hotelsolydescanso.modelo.Cliente;
import com.example.hotelsolydescanso.modelo.EstadoReserva;
import com.example.hotelsolydescanso.modelo.Factura;
import com.example.hotelsolydescanso.modelo.Reserva;

import java.math.BigDecimal;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class GenerarFacturaActivity extends AppCompatActivity {

    private EditText etIdReservaFactura;
    private TextView btnBuscarReservaFactura, btnPagarFactura;
    private ImageView btnRegreso;

    private View clDatosReservaFactura, clDatosClienteFactura, clValoresFactura;
    private TextView tvIdReservaFactura, tvHabitacionFactura, tvFechaEntradaFactura, tvFechaSalidaFactura;
    private TextView tvClienteFactura, tvIdentificacionClienteFactura, tvCorreoClienteFactura;
    private TextView tvSubtotalFactura, tvImpuestosFactura, tvTotalFactura;

    private GestorReservas gestorReservas;
    private GestorClientes gestorClientes;
    private GestorFacturas gestorFacturas;

    private Reserva reservaSeleccionada;
    private Cliente clienteSeleccionado;

    private static final DateTimeFormatter FORMATO_FECHA = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getWindow().setSoftInputMode(WindowManager.LayoutParams.SOFT_INPUT_ADJUST_RESIZE);
        setContentView(R.layout.activity_generar_factura);
        BottomNavHelper.setup(this, 4);
        gestorReservas = new GestorReservas(this);
        gestorClientes = new GestorClientes(this);
        gestorFacturas = new GestorFacturas(this);

        etIdReservaFactura = findViewById(R.id.etIdReservaFactura);
        btnBuscarReservaFactura = findViewById(R.id.btnBuscarReservaFactura);
        btnPagarFactura = findViewById(R.id.btnPagarFactura);
        btnRegreso = findViewById(R.id.btnRegreso);

        clDatosReservaFactura = findViewById(R.id.clDatosReservaFactura);
        tvIdReservaFactura = findViewById(R.id.tvIdReservaFactura);
        tvHabitacionFactura = findViewById(R.id.tvHabitacionFactura);
        tvFechaEntradaFactura = findViewById(R.id.tvFechaEntradaFactura);
        tvFechaSalidaFactura = findViewById(R.id.tvFechaSalidaFactura);

        clDatosClienteFactura = findViewById(R.id.clDatosClienteFactura);
        tvClienteFactura = findViewById(R.id.tvClienteFactura);
        tvIdentificacionClienteFactura = findViewById(R.id.tvIdentificacionClienteFactura);
        tvCorreoClienteFactura = findViewById(R.id.tvCorreoClienteFactura);

        clValoresFactura = findViewById(R.id.clValoresFactura);
        tvSubtotalFactura = findViewById(R.id.tvSubtotalFactura);
        tvImpuestosFactura = findViewById(R.id.tvImpuestosFactura);
        tvTotalFactura = findViewById(R.id.tvTotalFactura);

        ocultarDatos();

        btnRegreso.setOnClickListener(v -> finish());
        btnBuscarReservaFactura.setOnClickListener(v -> buscarReserva());
        btnPagarFactura.setOnClickListener(v -> generarFactura());
    }

    private void ocultarDatos() {
        clDatosReservaFactura.setVisibility(View.GONE);
        clDatosClienteFactura.setVisibility(View.GONE);
        clValoresFactura.setVisibility(View.GONE);
    }

    private void buscarReserva() {
        String idReserva = etIdReservaFactura.getText().toString().trim();

        if (idReserva.isEmpty()) {
            mostrarError("Ingrese un ID de reserva");
            return;
        }

        reservaSeleccionada = gestorReservas.buscarPorId(idReserva);

        if (reservaSeleccionada == null) {
            mostrarError("Reserva no encontrada");
            ocultarDatos();
            return;
        }

        if (reservaSeleccionada.getEstado() == EstadoReserva.CANCELADA) {
            mostrarError("Esta reserva fue cancelada, no se puede facturar");
            ocultarDatos();
            reservaSeleccionada = null;
            return;
        }

        clienteSeleccionado = gestorClientes.buscarPorNombreCompleto(reservaSeleccionada.getCliente());

        clDatosReservaFactura.setVisibility(View.VISIBLE);
        tvIdReservaFactura.setText(reservaSeleccionada.getIdReserva());
        tvHabitacionFactura.setText(String.valueOf(reservaSeleccionada.getNumeroHabitacion()));
        tvFechaEntradaFactura.setText(reservaSeleccionada.getFechaEntrada().format(FORMATO_FECHA));
        tvFechaSalidaFactura.setText(reservaSeleccionada.getFechaSalida().format(FORMATO_FECHA));

        clDatosClienteFactura.setVisibility(View.VISIBLE);
        tvClienteFactura.setText(reservaSeleccionada.getCliente());
        tvIdentificacionClienteFactura.setText(clienteSeleccionado != null ? clienteSeleccionado.getCedula() : "-");
        tvCorreoClienteFactura.setText(clienteSeleccionado != null ? clienteSeleccionado.getCorreo() : "-");

        BigDecimal subtotal = reservaSeleccionada.getTotal();
        BigDecimal iva = subtotal.multiply(new BigDecimal("0.15"));
        BigDecimal total = subtotal.add(iva);

        clValoresFactura.setVisibility(View.VISIBLE);
        tvSubtotalFactura.setText(
                "$" + subtotal.setScale(2, RoundingMode.HALF_UP)
        );

        tvImpuestosFactura.setText(
                "$" + iva.setScale(2, RoundingMode.HALF_UP)
        );

        tvTotalFactura.setText(
                "$" + total.setScale(2, RoundingMode.HALF_UP)
        );
    }

    private void generarFactura() {
        if (reservaSeleccionada == null || clienteSeleccionado == null) {
            mostrarError("Busque una reserva válida primero");
            return;
        }

        List<Reserva> reservas = List.of(reservaSeleccionada);
        Factura factura = gestorFacturas.generar(clienteSeleccionado, reservas, BigDecimal.ZERO);

        mostrarPagoExitoso(factura);
    }

    private void mostrarPagoExitoso(Factura factura) {

        View vista = LayoutInflater.from(this).inflate(R.layout.dialog_pago_exitoso, null);

        TextView tvTotalPagado = vista.findViewById(R.id.tvTotalPagado);
        TextView tvIdFacturaPago = vista.findViewById(R.id.tvIdFacturaPago);
        TextView tvReservaIdPago = vista.findViewById(R.id.tvReservaIdPago);
        TextView tvHabitacionPago = vista.findViewById(R.id.tvHabitacionPago);
        TextView tvFechaPago = vista.findViewById(R.id.tvFechaPago);
        TextView tvFacturaEnviadaCorreo = vista.findViewById(R.id.tvFacturaEnviadaCorreo);
        TextView btnCerrarPago = vista.findViewById(R.id.btnCerrarPago);

        tvTotalPagado.setText("$" + factura.getTotal());
        tvIdFacturaPago.setText(factura.getIdFactura());
        tvReservaIdPago.setText(reservaSeleccionada.getIdReserva());
        tvHabitacionPago.setText(String.valueOf(reservaSeleccionada.getNumeroHabitacion()));
        tvFechaPago.setText(factura.getFecha().format(FORMATO_FECHA));

        String correo = clienteSeleccionado.getCorreo();
        if (correo != null && !correo.trim().isEmpty()) {
            tvFacturaEnviadaCorreo.setText("Factura registrada para " + correo);
        } else {
            tvFacturaEnviadaCorreo.setText("Factura registrada correctamente");
        }

        AlertDialog dialogo = new AlertDialog.Builder(this)
                .setView(vista)
                .setCancelable(false)
                .create();

        btnCerrarPago.setOnClickListener(v -> {
            dialogo.dismiss();
            finish();
        });

        dialogo.setOnShowListener(d -> {
            Window ventana = dialogo.getWindow();
            if (ventana != null) {
                ventana.setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
            }
        });

        dialogo.show();
    }

    private void mostrarError(String mensaje) {
        DialogoUtil.mostrarError(this, mensaje);
    }
}
