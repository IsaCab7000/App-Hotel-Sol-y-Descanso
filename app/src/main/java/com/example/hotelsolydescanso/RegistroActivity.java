package com.example.hotelsolydescanso;

import android.text.Editable;
import android.text.TextWatcher;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.TextView;
import android.os.Bundle;

import android.view.WindowManager;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.textfield.TextInputEditText;

public class RegistroActivity extends AppCompatActivity {

    private EditText etIdentificacion, etNombres, etApellidos;
    private TextInputEditText etContrasenaRegistro;
    private Spinner spCargo;
    private LinearLayout btnRegistrarse;

    private DBHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getWindow().setSoftInputMode(WindowManager.LayoutParams.SOFT_INPUT_ADJUST_RESIZE);
        setContentView(R.layout.activity_inicio_registro);

        dbHelper = new DBHelper(this);

        etIdentificacion = findViewById(R.id.etIdentificacion);
        etNombres = findViewById(R.id.etNombres);
        etApellidos = findViewById(R.id.etApellidos);
        etContrasenaRegistro = findViewById(R.id.etContrasenaRegistro);
        spCargo = findViewById(R.id.spCargo);
        btnRegistrarse = findViewById(R.id.btnRegistrarse);

        ArrayAdapter<String> adaptadorCargo = new ArrayAdapter<>(
                this, android.R.layout.simple_spinner_dropdown_item,
                new String[]{"Recepción", "Administrador"});
        spCargo.setAdapter(adaptadorCargo);

        TextWatcher watcher = new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                validarFormulario();
            }

            @Override
            public void afterTextChanged(Editable s) {}
        };

        etIdentificacion.addTextChangedListener(watcher);
        etNombres.addTextChangedListener(watcher);
        etApellidos.addTextChangedListener(watcher);
        etContrasenaRegistro.addTextChangedListener(watcher);

        btnRegistrarse.setOnClickListener(v -> registrarUsuario());
    }

    private void validarFormulario() {
        boolean valido = !etIdentificacion.getText().toString().trim().isEmpty()
                && !etNombres.getText().toString().trim().isEmpty()
                && !etApellidos.getText().toString().trim().isEmpty()
                && !etContrasenaRegistro.getText().toString().trim().isEmpty();

        btnRegistrarse.setEnabled(valido);
        btnRegistrarse.setAlpha(valido ? 1f : 0.45f);
    }

    private void registrarUsuario() {
        String identificacion = etIdentificacion.getText().toString().trim();
        String nombres = etNombres.getText().toString().trim();
        String apellidos = etApellidos.getText().toString().trim();
        String contrasena = etContrasenaRegistro.getText().toString().trim();
        String cargo = (String) spCargo.getSelectedItem();

        if (!identificacion.matches("\\d{10}")) {
            mostrarAviso("La identificación debe tener 10 dígitos numéricos");
            return;
        }

        if (contrasena.length() < 6) {
            mostrarAviso("La contraseña debe tener al menos 6 caracteres");
            return;
        }

        if (dbHelper.existeUsuario(identificacion)) {
            mostrarAviso("Ya existe un usuario registrado con esa identificación");
            return;
        }

        Usuario nuevoUsuario = new Usuario(identificacion, nombres, apellidos, cargo, contrasena);
        boolean resultado = dbHelper.registrarUsuario(nuevoUsuario);

        if (resultado) {
            mostrarAvisoYFinalizar("Usuario registrado correctamente");
        } else {
            mostrarAviso("Ocurrió un error al registrar el usuario");
        }
    }

    private void mostrarAviso(String mensaje) {
        DialogoUtil.mostrarAviso(this, mensaje);
    }

    private void mostrarAvisoYFinalizar(String mensaje) {
        DialogoUtil.mostrarAvisoYFinalizar(this, mensaje);
    }
}
