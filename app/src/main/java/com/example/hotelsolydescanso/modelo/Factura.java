package com.example.hotelsolydescanso.modelo;

import java.io.Serializable;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.util.List;

public class Factura implements Serializable {

    private static final long serialVersionUID = 1L;

    private String idFactura;
    private Cliente cliente;
    private List<Reserva> reservas;

    private BigDecimal subtotal;
    private BigDecimal iva;
    private BigDecimal descuento;
    private BigDecimal total;

    private LocalDate fecha;

    public Factura(String idFactura, Cliente cliente, List<Reserva> reservas,
                    BigDecimal subtotal, BigDecimal iva, BigDecimal descuento, BigDecimal total) {

        this.idFactura = idFactura;
        this.cliente = cliente;
        this.reservas = reservas;
        this.subtotal = subtotal;
        this.iva = iva;
        this.descuento = descuento;
        this.total = total.setScale(2, RoundingMode.HALF_UP);
        this.fecha = LocalDate.now();
    }

    public String getIdFactura() { return idFactura; }
    public Cliente getCliente() { return cliente; }
    public List<Reserva> getReservas() { return reservas; }
    public BigDecimal getSubtotal() { return subtotal; }
    public BigDecimal getIva() { return iva; }
    public BigDecimal getDescuento() { return descuento; }
    public BigDecimal getTotal() { return total; }
    public LocalDate getFecha() { return fecha; }
}
