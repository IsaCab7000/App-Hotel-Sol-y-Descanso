package com.example.hotelsolydescanso.modelo;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Objects;

public class Habitacion implements Serializable {

    private static final long serialVersionUID = 1L;

    private int numero;
    private TipoHabitacion tipo;
    private EstadoHabitacion estado;

    public Habitacion(int numero, TipoHabitacion tipo, EstadoHabitacion estado) {
        if (tipo == null) throw new IllegalArgumentException("El tipo de habitación no puede ser nulo");
        if (estado == null) throw new IllegalArgumentException("El estado no puede ser nulo");

        this.numero = numero;
        this.tipo = tipo;
        this.estado = estado;
    }

    public int getNumero() { return numero; }

    public String getCodigo() {
        return String.format("H%03d", numero);
    }

    public TipoHabitacion getTipo() { return tipo; }
    public EstadoHabitacion getEstado() { return estado; }

    public BigDecimal getTarifaBase() {
        return tipo.getTarifaBase();
    }

    public void cambiarEstado(EstadoHabitacion nuevoEstado) {
        if (nuevoEstado == null) throw new IllegalArgumentException("El estado no puede ser nulo");
        this.estado = nuevoEstado;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Habitacion)) return false;
        Habitacion that = (Habitacion) o;
        return numero == that.numero;
    }

    @Override
    public int hashCode() {
        return Objects.hash(numero);
    }
}
