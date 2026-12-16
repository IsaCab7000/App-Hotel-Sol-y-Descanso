package com.example.hotelsolydescanso;

import android.content.Intent;
import android.os.Bundle;
import android.widget.EditText;
import android.widget.LinearLayout;

import android.view.WindowManager;
import androidx.appcompat.app.AppCompatActivity;

public class LoginActivity extends AppCompatActivity {

    private EditText etIdentificacion;
    private EditText etContrasena;
    private LinearLayout btnIniciarSesion;

    private DBHelper dbHelper;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getWindow().setSoftInputMode(WindowManager.LayoutParams.SOFT_INPUT_ADJUST_PAN);

        setContentView(R.layout.activity_login);


        // ==============================
        // CONECTAR XML CON JAVA
        // ==============================

        etIdentificacion = findViewById(R.id.etIdentificacion);
        etContrasena = findViewById(R.id.etContrasena);
        btnIniciarSesion = findViewById(R.id.btnIniciarSesion);


        // ==============================
        // BASE DE DATOS
        // ==============================

        dbHelper = new DBHelper(this);


        // ==============================
        // BOTÓN INICIAR SESIÓN
        // ==============================

        btnIniciarSesion.setOnClickListener(v -> iniciarSesion());
    }


    // ==============================
    // INICIAR SESIÓN
    // ==============================

    private void iniciarSesion() {

        try {

            String identificacion =
                    etIdentificacion.getText().toString().trim();

            String contrasena =
                    etContrasena.getText().toString().trim();


            // ==========================
            // VALIDAR CAMPOS
            // ==========================

            if (identificacion.isEmpty()) {

                DialogoUtil.mostrarError(
                        this,
                        "Ingrese un número de identificación"
                );
                etIdentificacion.requestFocus();
                return;
            }


            if (contrasena.isEmpty()) {

                DialogoUtil.mostrarError(
                        this,
                        "Ingrese la contraseña"
                );
                etContrasena.requestFocus();
                return;
            }


            // ==========================
            // VALIDAR EN SQLITE
            // ==========================

            Usuario usuario = dbHelper.validarLogin(
                    identificacion,
                    contrasena
            );


            if (usuario != null) {


                // POR AHORA SOLO PROBAMOS QUE EL LOGIN FUNCIONE

                Intent intent = new Intent(
                        LoginActivity.this,
                        HomeActivity.class
                );

                // Mandamos el usuario completo
                intent.putExtra("usuario", usuario);

                startActivity(intent);

                finish();

            } else {

                DialogoUtil.mostrarError(
                        this,
                        "Identificación o contraseña incorrecta"
                );
            }


        } catch (Exception e) {

            e.printStackTrace();

            DialogoUtil.mostrarError(
                    this,
                    "No se pudo iniciar sesión: " + e.getMessage()
            );
        }
    }
}