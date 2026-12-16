package com.example.hotelsolydescanso;

import android.os.Bundle;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.view.WindowManager;
import androidx.appcompat.app.AppCompatActivity;

public class EditarPerfilActivity extends AppCompatActivity {

    private EditText etNombrePerfil, etCorreoPerfil, etUsuarioPerfil, etNuevaContrasena;
    private TextView btnGuardarPerfil;
    private ImageView btnRegreso;
    private DBHelper dbHelper;
    private String identificacionUsuario = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getWindow().setSoftInputMode(WindowManager.LayoutParams.SOFT_INPUT_ADJUST_PAN);
        setContentView(R.layout.activity_editar_perfil);

        dbHelper = new DBHelper(this);

        // Obtener la identificación transferida desde el Intent
        if (getIntent() != null && getIntent().hasExtra("IDENTIFICACION")) {
            identificacionUsuario = getIntent().getStringExtra("IDENTIFICACION");
        }

        // Vincular componentes del XML
        etNombrePerfil = findViewById(R.id.etNombrePerfil);
        etCorreoPerfil = findViewById(R.id.etCorreoPerfil);
        etUsuarioPerfil = findViewById(R.id.etUsuarioPerfil);
        etNuevaContrasena = findViewById(R.id.etNuevaContrasena);
        btnGuardarPerfil = findViewById(R.id.btnGuardarPerfil);
        btnRegreso = findViewById(R.id.btnRegreso);

        // Cargar datos del usuario en los campos
        cargarDatosActuales();

        // Acción del botón guardar
        if (btnGuardarPerfil != null) {
            btnGuardarPerfil.setOnClickListener(v -> guardarCambios());
        }

        // Acción de la flecha de regreso
        if (btnRegreso != null) {
            btnRegreso.setOnClickListener(v -> finish());
        }

        // Configuración general del Drawer y BottomBar
        BottomNavHelper.setup(this, 0);
    }

    private void cargarDatosActuales() {
        if (identificacionUsuario == null || identificacionUsuario.isEmpty()) return;

        Usuario usuario = dbHelper.obtenerUsuarioPorId(identificacionUsuario);
        if (usuario != null) {
            if (etNombrePerfil != null) etNombrePerfil.setText(usuario.getNombres());
            if (etUsuarioPerfil != null) etUsuarioPerfil.setText(usuario.getIdentificacion());
            // Si tienes el correo almacenado puedes setearlo aquí
        }
    }

    private void guardarCambios() {
        String nuevoNombre = etNombrePerfil.getText().toString().trim();
        String nuevaContrasena = etNuevaContrasena.getText().toString().trim();

        if (nuevoNombre.isEmpty()) {
            DialogoUtil.mostrarError(this, "El nombre no puede estar vacío");
            return;
        }

        boolean actualizado = dbHelper.actualizarPerfil(identificacionUsuario, nuevoNombre, nuevaContrasena);

        if (actualizado) {
            DialogoUtil.mostrarAvisoYFinalizar(this, "Perfil actualizado con éxito");
        } else {
            DialogoUtil.mostrarError(this, "Error al actualizar en la base de datos");
        }
    }
}
