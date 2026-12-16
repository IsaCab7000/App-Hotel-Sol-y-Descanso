package com.example.hotelsolydescanso.persistencia;

import android.content.Context;

import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.ArrayList;

public class PersistenciaUtil {

    private PersistenciaUtil() {
        // Clase utilitaria: no se instancia.
    }

    public static <T extends Serializable> void guardar(Context context, ArrayList<T> lista, String nombreArchivo) {
        try (ObjectOutputStream salida = new ObjectOutputStream(
                context.openFileOutput(nombreArchivo, Context.MODE_PRIVATE))) {
            salida.writeObject(lista);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @SuppressWarnings("unchecked")
    public static <T extends Serializable> ArrayList<T> cargar(Context context, String nombreArchivo) {
        File archivo = new File(context.getFilesDir(), nombreArchivo);

        if (!archivo.exists()) {
            return new ArrayList<>();
        }

        try (ObjectInputStream entrada = new ObjectInputStream(new FileInputStream(archivo))) {
            Object objeto = entrada.readObject();
            if (objeto instanceof ArrayList<?>) {
                return (ArrayList<T>) objeto;
            }
            return new ArrayList<>();
        } catch (FileNotFoundException | EOFException e) {
            return new ArrayList<>();
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }
}
