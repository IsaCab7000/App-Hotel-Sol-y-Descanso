package com.example.hotelsolydescanso.gestor;

import android.content.Context;

import com.example.hotelsolydescanso.modelo.Cliente;
import com.example.hotelsolydescanso.persistencia.PersistenciaUtil;

import java.util.ArrayList;

public class GestorClientes {

    private static final String ARCHIVO = "clientes.dat";

    private final Context context;
    private ArrayList<Cliente> clientes;

    public GestorClientes(Context context) {
        this.context = context;
        this.clientes = PersistenciaUtil.cargar(context, ARCHIVO);
    }

    public void registrar(Cliente cliente) {
        clientes.add(cliente);
        PersistenciaUtil.guardar(context, clientes, ARCHIVO);
    }

    public Cliente buscarPorCedula(String cedula) {
        for (Cliente c : clientes) {
            if (c.getCedula().equals(cedula)) {
                return c;
            }
        }
        return null;
    }

    public Cliente buscarPorNombreCompleto(String nombreCompleto) {
        for (Cliente c : clientes) {
            if (c.getNombreCompleto().equalsIgnoreCase(nombreCompleto)) {
                return c;
            }
        }
        return null;
    }

    public ArrayList<Cliente> listarTodos() {
        return clientes;
    }
}