package com.example.hotelsolydescanso;

import android.app.Activity;
import android.app.AlertDialog;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.Window;
import android.widget.TextView;

public final class DialogoUtil {

    private DialogoUtil() {
    }

    public static AlertDialog mostrarError(Activity activity, String mensaje) {
        return mostrar(activity, "Error", mensaje, null);
    }

    public static AlertDialog mostrarAviso(Activity activity, String mensaje) {
        return mostrar(activity, "Aviso", mensaje, null);
    }

    public static AlertDialog mostrarAvisoYFinalizar(Activity activity, String mensaje) {
        return mostrar(activity, "Aviso", mensaje, activity::finish);
    }

    public static AlertDialog mostrar(Activity activity, String titulo, String mensaje, Runnable alAceptar) {

        View vista = LayoutInflater.from(activity).inflate(R.layout.dialog_aviso, null);

        TextView tvTitulo = vista.findViewById(R.id.tvTituloDialog);
        TextView tvMensaje = vista.findViewById(R.id.tvMensajeDialog);
        TextView btnPrincipal = vista.findViewById(R.id.btnDialogPrincipal);
        TextView btnSecundario = vista.findViewById(R.id.btnDialogSecundario);

        tvTitulo.setText(titulo);
        tvMensaje.setText(mensaje);
        btnSecundario.setVisibility(View.GONE);

        AlertDialog dialogo = new AlertDialog.Builder(activity)
                .setView(vista)
                .create();

        btnPrincipal.setOnClickListener(v -> {
            dialogo.dismiss();
            if (alAceptar != null) {
                alAceptar.run();
            }
        });

        dialogo.setOnShowListener(d -> {
            Window ventana = dialogo.getWindow();
            if (ventana != null) {
                ventana.setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
            }
        });

        dialogo.show();
        return dialogo;
    }
}
