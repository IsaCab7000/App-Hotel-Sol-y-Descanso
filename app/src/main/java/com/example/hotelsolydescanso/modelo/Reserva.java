package com.example.hotelsolydescanso.modelo;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Objects;

public class Reserva implements Serializable {

    private static final long serialVersionUID = 1L;

    private final String idReserva;
    private final String cliente;
    private final int numeroHabitacion;
    private final LocalDate fechaEntrada;
    private final LocalDate fechaSalida;
    private EstadoReserva estado;
    private final BigDecimal total;

    public Reserva(String idReserva, String cliente, int numeroHabitacion,
                    LocalDate fechaEntrada, LocalDate fechaSalida, BigDecimal total) {

        if (idReserva == null || idReserva.isBlank())
            throw new IllegalArgumentException("ID inválido");
        if (cliente == null || cliente.isBlank())
            throw new IllegalArgumentException("Cliente inválido");
        if (fechaEntrada == null || fechaSalida == null)
            throw new IllegalArgumentException("Fechas inválidas");
        if (!fechaSalida.isAfter(fechaEntrada))
            throw new IllegalArgumentException("La fecha de salida debe ser posterior");
        if (total == null || total.compareTo(BigDecimal.ZERO) <= 0)
            throw new IllegalArgumentException("Total inválido");

        this.idReserva = idReserva;
        this.cliente = cliente;
        this.numeroHabitacion = numeroHabitacion;
        this.fechaEntrada = fechaEntrada;
        this.fechaSalida = fechaSalida;
        this.estado = EstadoReserva.ACTIVA;
        this.total = total;
    }

    public String getIdReserva() { return idReserva; }
    public String getCliente() { return cliente; }
    public int getNumeroHabitacion() { return numeroHabitacion; }
    public LocalDate getFechaEntrada() { return fechaEntrada; }
    public LocalDate getFechaSalida() { return fechaSalida; }
    public EstadoReserva getEstado() { return estado; }
    public BigDecimal getTotal() { return total; }

    public void cancelar() {
        if (estado != EstadoReserva.ACTIVA)
            throw new IllegalStateException("Solo reservas activas pueden cancelarse");
        estado = EstadoReserva.CANCELADA;
    }

    public void finalizar() {
        if (estado != EstadoReserva.ACTIVA)
            throw new IllegalStateException("Solo reservas activas pueden finalizarse");
        estado = EstadoReserva.FINALIZADA;
    }

    public boolean seSolapa(LocalDate entrada, LocalDate salida) {
        return !(salida.isBefore(fechaEntrada) || entrada.isAfter(fechaSalida));
    }

    @Override
    public boolean equals(Object o) {
        return (o instanceof Reserva) && idReserva.equals(((Reserva) o).idReserva);
    }

    @Override
    public int hashCode() {
        return Objects.hash(idReserva);
    }
}
