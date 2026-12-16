package com.example.hotelsolydescanso.gestor;

import android.content.Context;

import com.example.hotelsolydescanso.modelo.Cliente;
import com.example.hotelsolydescanso.modelo.Factura;
import com.example.hotelsolydescanso.modelo.Reserva;
import com.example.hotelsolydescanso.persistencia.PersistenciaUtil;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;

public class GestorFacturas {

    private static final String ARCHIVO = "facturas.dat";
    private static final BigDecimal PORCENTAJE_IVA = new BigDecimal("0.15");

    private final Context context;
    private ArrayList<Factura> facturas;

    public GestorFacturas(Context context) {
        this.context = context;
        this.facturas = PersistenciaUtil.cargar(context, ARCHIVO);
    }

    public String generarSiguienteId() {
        int siguiente = facturas.size() + 1;
        return String.format("F%03d", siguiente);
    }

    public Factura generar(Cliente cliente, List<Reserva> reservas, BigDecimal descuento) {
        BigDecimal subtotal = BigDecimal.ZERO;
        for (Reserva r : reservas) {
            subtotal = subtotal.add(r.getTotal());
        }

        BigDecimal iva = subtotal.multiply(PORCENTAJE_IVA).setScale(2, RoundingMode.HALF_UP);
        BigDecimal total = subtotal.add(iva).subtract(descuento);

        Factura factura = new Factura(generarSiguienteId(), cliente, reservas, subtotal, iva, descuento, total);
        facturas.add(factura);
        PersistenciaUtil.guardar(context, facturas, ARCHIVO);

        return factura;
    }

    public Factura buscarPorId(String idFactura) {
        for (Factura f : facturas) {
            if (f.getIdFactura().equals(idFactura)) {
                return f;
            }
        }
        return null;
    }

    public ArrayList<Factura> listarTodas() {
        return facturas;
    }
}
