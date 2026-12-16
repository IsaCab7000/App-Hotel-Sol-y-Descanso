package com.example.hotelsolydescanso.gestor;

import android.content.Context;

import com.example.hotelsolydescanso.modelo.EstadoReserva;
import com.example.hotelsolydescanso.modelo.Reserva;
import com.example.hotelsolydescanso.persistencia.PersistenciaUtil;

import java.time.LocalDate;
import java.util.ArrayList;

public class GestorReservas {

    private static final String ARCHIVO = "reservas.dat";

    private final Context context;
    private ArrayList<Reserva> reservas;

    public GestorReservas(Context context) {
        this.context = context;
        this.reservas = PersistenciaUtil.cargar(context, ARCHIVO);
    }

    public String generarSiguienteId() {
        int siguiente = reservas.size() + 1;
        return String.format("R%03d", siguiente);
    }

    public boolean existeSolapamiento(int numeroHabitacion, LocalDate entrada, LocalDate salida) {
        for (Reserva r : reservas) {
            if (r.getNumeroHabitacion() == numeroHabitacion
                    && r.getEstado() == EstadoReserva.ACTIVA
                    && r.seSolapa(entrada, salida)) {
                return true;
            }
        }
        return false;
    }

    public void registrar(Reserva reserva) {
        reservas.add(reserva);
        PersistenciaUtil.guardar(context, reservas, ARCHIVO);
    }

    public Reserva buscarPorId(String idReserva) {
        for (Reserva r : reservas) {
            if (r.getIdReserva().equals(idReserva)) {
                return r;
            }
        }
        return null;
    }

    public void cancelar(String idReserva) {
        Reserva r = buscarPorId(idReserva);
        if (r != null) {
            r.cancelar();
            PersistenciaUtil.guardar(context, reservas, ARCHIVO);
        }
    }

    public ArrayList<Reserva> listarTodas() {
        return reservas;
    }

    public ArrayList<Reserva> listarPorCliente(String nombreCompleto) {
        ArrayList<Reserva> resultado = new ArrayList<>();
        for (Reserva r : reservas) {
            if (r.getCliente().equalsIgnoreCase(nombreCompleto)) {
                resultado.add(r);
            }
        }
        return resultado;
    }

    public ArrayList<Reserva> listarActivasPorCliente(String nombreCompleto) {
        ArrayList<Reserva> resultado = new ArrayList<>();
        for (Reserva r : reservas) {
            if (r.getCliente().equalsIgnoreCase(nombreCompleto) && r.getEstado() == EstadoReserva.ACTIVA) {
                resultado.add(r);
            }
        }
        return resultado;
    }
}
