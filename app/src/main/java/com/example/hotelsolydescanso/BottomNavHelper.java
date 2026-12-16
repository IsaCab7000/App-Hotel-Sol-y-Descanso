package com.example.hotelsolydescanso;

import android.app.Activity;
import android.content.Intent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;

public class BottomNavHelper {

    public static void setup(Activity activity, int itemSeleccionado) {
        configurarFechaHora(activity);
        DrawerLayout drawerLayout = activity.findViewById(R.id.drawerLayout);
        View btnMenuHamburguesa = activity.findViewById(R.id.imgMenuHamburguesa);
        View btnCerrarMenu = activity.findViewById(R.id.btnCerrarMenu);

        if (btnMenuHamburguesa != null && drawerLayout != null) {
            btnMenuHamburguesa.setOnClickListener(v -> {
                ocultarPopup(activity.findViewById(R.id.popupMenuAvatar));
                drawerLayout.openDrawer(GravityCompat.START);
            });
        }

        if (btnCerrarMenu != null && drawerLayout != null) {
            btnCerrarMenu.setOnClickListener(v -> cerrarDrawer(drawerLayout));
        }

        View imgAvatarToolbar = activity.findViewById(R.id.imgAvatarToolbar);
        View popupMenuAvatar = activity.findViewById(R.id.popupMenuAvatar);

        if (imgAvatarToolbar != null && popupMenuAvatar != null) {
            cargarDatosUsuarioEnPopup(activity);

            imgAvatarToolbar.setOnClickListener(v -> {
                cerrarDrawer(drawerLayout);

                if (popupMenuAvatar.getVisibility() == View.VISIBLE) {
                    popupMenuAvatar.setVisibility(View.GONE);
                } else {
                    popupMenuAvatar.setVisibility(View.VISIBLE);
                    popupMenuAvatar.bringToFront();
                    popupMenuAvatar.setElevation(24f);
                }
            });
        }

        configurarOpcionesPopup(activity, drawerLayout, popupMenuAvatar, itemSeleccionado);
        configurarOpcionesDrawer(activity, drawerLayout);
        configurarBarraInferior(activity, itemSeleccionado);
    }

    private static void cargarDatosUsuarioEnPopup(Activity activity) {
        Usuario usuario = obtenerUsuario(activity);
        if (usuario == null) {
            return;
        }

        TextView tvNombreUsuario = activity.findViewById(R.id.tvNombreUsuario);
        TextView tvCargo = activity.findViewById(R.id.tvCargo);

        if (tvNombreUsuario != null) {
            tvNombreUsuario.setText(usuario.getNombres() + " " + usuario.getApellidos());
        }

        if (tvCargo != null) {
            tvCargo.setText(usuario.getCargo());
        }
    }

    private static Usuario obtenerUsuario(Activity activity) {
        if (activity.getIntent() == null) {
            return null;
        }

        Object extra = activity.getIntent().getSerializableExtra("usuario");
        if (extra instanceof Usuario) {
            return (Usuario) extra;
        }

        return null;
    }

    private static void configurarOpcionesPopup(
            Activity activity,
            DrawerLayout drawerLayout,
            View popupMenuAvatar,
            int itemSeleccionado
    ) {

        View btnEditarPerfil = activity.findViewById(R.id.btnEditarPerfil);
        View btnRevisarReservas = activity.findViewById(R.id.btnRevisarReservas);
        View btnRevisarHabitaciones = activity.findViewById(R.id.btnRevisarHabitaciones);
        View btnRevisarFacturas = activity.findViewById(R.id.btnRevisarFacturas);
        View btnCerrarSesion = activity.findViewById(R.id.btnCerrarSesion);

        if (btnEditarPerfil != null) {
            btnEditarPerfil.setOnClickListener(v -> {
                ocultarPopup(popupMenuAvatar);
                cerrarDrawer(drawerLayout);

                Intent intent = new Intent(activity, EditarPerfilActivity.class);
                copiarExtras(activity, intent);

                Usuario usuario = obtenerUsuario(activity);
                if (usuario != null) {
                    intent.putExtra("IDENTIFICACION", usuario.getIdentificacion());
                }

                activity.startActivity(intent);
                sinAnimacion(activity);
            });
        }

        if (btnRevisarReservas != null) {
            btnRevisarReservas.setOnClickListener(v -> {
                ocultarPopup(popupMenuAvatar);
                cerrarDrawer(drawerLayout);
                navegar(activity, ReservasActivity.class, itemSeleccionado == 2);
            });
        }

        if (btnRevisarHabitaciones != null) {
            btnRevisarHabitaciones.setOnClickListener(v -> {
                ocultarPopup(popupMenuAvatar);
                cerrarDrawer(drawerLayout);
                navegar(activity, HabitacionesActivity.class, itemSeleccionado == 3);
            });
        }

        if (btnRevisarFacturas != null) {
            btnRevisarFacturas.setOnClickListener(v -> {
                ocultarPopup(popupMenuAvatar);
                cerrarDrawer(drawerLayout);
                navegar(activity, FacturasActivity.class, itemSeleccionado == 4);
            });
        }

        if (btnCerrarSesion != null) {
            btnCerrarSesion.setOnClickListener(v -> {
                ocultarPopup(popupMenuAvatar);
                cerrarDrawer(drawerLayout);

                Intent intent = new Intent(activity, MainActivity.class);
                intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                activity.startActivity(intent);
                activity.finish();
            });
        }
    }

    private static void configurarOpcionesDrawer(Activity activity, DrawerLayout drawerLayout) {

        //View btnReservasActivas = activity.findViewById(R.id.btnReservasActivas);
        //View btnHabitacionesDisponibles = activity.findViewById(R.id.btnHabitacionesReservadas);
        View btnHabitacionesReservadas = activity.findViewById(R.id.btnHabitacionesReservadas);
        View btnFacturacionReciente = activity.findViewById(R.id.btnFacturacionReciente);

        /*if (btnReservasActivas != null) {
            btnReservasActivas.setOnClickListener(v -> {
                cerrarDrawer(drawerLayout);
                abrirSubpantalla(activity, ReservasActivity.class);
            });
        }

        if (btnHabitacionesDisponibles != null) {
            btnHabitacionesDisponibles.setOnClickListener(v -> {
                cerrarDrawer(drawerLayout);
                abrirSubpantalla(activity, VerHabitacionesActivity.class);
            });
        }*/

        if (btnHabitacionesReservadas != null) {
            btnHabitacionesReservadas.setOnClickListener(v -> {
                cerrarDrawer(drawerLayout);
                abrirSubpantalla(activity, VerHabitacionesActivity.class);
            });
        }

        if (btnFacturacionReciente != null) {
            btnFacturacionReciente.setOnClickListener(v -> {
                cerrarDrawer(drawerLayout);
                abrirSubpantalla(activity, VerFacturasActivity.class);
            });
        }
    }

    private static void configurarBarraInferior(Activity activity, int itemSeleccionado) {

        FrameLayout btnHome = activity.findViewById(R.id.btnNavHome);
        FrameLayout btnReservas = activity.findViewById(R.id.btnNavReservas);
        FrameLayout btnHabitaciones = activity.findViewById(R.id.btnNavHabitaciones);
        FrameLayout btnPagos = activity.findViewById(R.id.btnNavPagos);

        FrameLayout[] botones = {btnHome, btnReservas, btnHabitaciones, btnPagos};

        for (int i = 0; i < botones.length; i++) {
            if (botones[i] == null) {
                continue;
            }

            boolean estaSeleccionado = (i + 1) == itemSeleccionado;
            botones[i].setBackgroundResource(R.drawable.nav_item_background_selector);
            botones[i].setSelected(estaSeleccionado);
            botones[i].refreshDrawableState();
        }

        if (btnHome != null) {
            btnHome.setOnClickListener(v ->
                    navegar(activity, HomeActivity.class, itemSeleccionado == 1));
        }

        if (btnReservas != null) {
            btnReservas.setOnClickListener(v ->
                    navegar(activity, ReservasActivity.class, itemSeleccionado == 2));
        }

        if (btnHabitaciones != null) {
            btnHabitaciones.setOnClickListener(v ->
                    navegar(activity, HabitacionesActivity.class, itemSeleccionado == 3));
        }

        if (btnPagos != null) {
            btnPagos.setOnClickListener(v ->
                    navegar(activity, FacturasActivity.class, itemSeleccionado == 4));
        }
    }

    public static void abrirSubpantalla(Activity activity, Class<?> destino) {
        Intent intent = new Intent(activity, destino);
        copiarExtras(activity, intent);
        activity.startActivity(intent);
    }

    private static void navegar(Activity actual, Class<?> destino, boolean esMismaPantalla) {
        if (esMismaPantalla) {
            return;
        }

        Intent intent = new Intent(actual, destino);

        copiarExtras(actual, intent);

        // Quita la animación al cambiar de pantalla
        intent.addFlags(Intent.FLAG_ACTIVITY_NO_ANIMATION);


        actual.startActivity(intent);

        sinAnimacion(actual);

        actual.finish();
    }

    private static void copiarExtras(Activity actual, Intent intent) {
        if (actual.getIntent() != null && actual.getIntent().getExtras() != null) {
            intent.putExtras(actual.getIntent().getExtras());
        }
    }

    private static void cerrarDrawer(DrawerLayout drawerLayout) {
        if (drawerLayout != null && drawerLayout.isDrawerOpen(GravityCompat.START)) {
            drawerLayout.closeDrawer(GravityCompat.START);
        }
    }

    private static void ocultarPopup(View popupMenuAvatar) {
        if (popupMenuAvatar != null) {
            popupMenuAvatar.setVisibility(View.GONE);
        }
    }

    private static void sinAnimacion(Activity activity) {
        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.UPSIDE_DOWN_CAKE) {
            activity.overrideActivityTransition(Activity.OVERRIDE_TRANSITION_OPEN, 0, 0);
        } else {
            activity.overridePendingTransition(0, 0);
        }
    }

    private static void configurarFechaHora(Activity activity) {

        TextView tvHoraActual =
                activity.findViewById(R.id.tvHoraActual);

        TextView tvFechaActual =
                activity.findViewById(R.id.tvFechaActual);


        if (tvHoraActual == null || tvFechaActual == null) {
            return;
        }


        Runnable reloj = new Runnable() {

            @Override
            public void run() {

                Date ahora = new Date();

                // HORA
                SimpleDateFormat formatoHora =
                        new SimpleDateFormat(
                                "HH:mm",
                                Locale.getDefault()
                        );

                tvHoraActual.setText(
                        formatoHora.format(ahora)
                );


                // FECHA EN ESPAÑOL
                SimpleDateFormat formatoFecha =
                        new SimpleDateFormat(
                                "EEEE, d 'de' MMMM 'del' yyyy",
                                new Locale("es", "ES")
                        );

                String fecha =
                        formatoFecha.format(ahora);

                // Primera letra en mayúscula
                if (!fecha.isEmpty()) {

                    fecha =
                            fecha.substring(0, 1)
                                    .toUpperCase(
                                            new Locale("es", "ES")
                                    )
                                    + fecha.substring(1);
                }

                tvFechaActual.setText(fecha);


                // Actualizar nuevamente
                tvHoraActual.postDelayed(
                        this,
                        1000
                );
            }
        };


        tvHoraActual.post(reloj);
    }
}
