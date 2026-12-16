package com.example.hotelsolydescanso.gestor;

import android.content.Context;

import com.example.hotelsolydescanso.modelo.EstadoHabitacion;
import com.example.hotelsolydescanso.modelo.Habitacion;
import com.example.hotelsolydescanso.persistencia.PersistenciaUtil;

import java.util.ArrayList;

public class GestorHabitaciones {

    private static final String ARCHIVO = "habitaciones.dat";

    private final Context context;
    private ArrayList<Habitacion> habitaciones;

    public GestorHabitaciones(Context context) {
        this.context = context;
        this.habitaciones = PersistenciaUtil.cargar(context, ARCHIVO);
    }

    public void registrar(Habitacion habitacion) {
        habitaciones.add(habitacion);
        PersistenciaUtil.guardar(context, habitaciones, ARCHIVO);
    }

    public Habitacion buscarPorNumero(int numero) {
        for (Habitacion h : habitaciones) {
            if (h.getNumero() == numero) {
                return h;
            }
        }
        return null;
    }

    public Habitacion buscarPorCodigo(String codigo) {
        try {
            int numero = Integer.parseInt(codigo.replaceAll("[^0-9]", ""));
            return buscarPorNumero(numero);
        } catch (NumberFormatException e) {
            return null;
        }
    }

    public void cambiarEstado(int numero, EstadoHabitacion nuevoEstado) {
        Habitacion h = buscarPorNumero(numero);
        if (h != null) {
            h.cambiarEstado(nuevoEstado);
            PersistenciaUtil.guardar(context, habitaciones, ARCHIVO);
        }
    }

    public ArrayList<Habitacion> listarTodas() {
        return habitaciones;
    }

    public ArrayList<Habitacion> listarDisponibles() {
        ArrayList<Habitacion> disponibles = new ArrayList<>();
        for (Habitacion h : habitaciones) {
            if (h.getEstado() == EstadoHabitacion.DISPONIBLE) {
                disponibles.add(h);
            }
        }
        return disponibles;
    }
}
