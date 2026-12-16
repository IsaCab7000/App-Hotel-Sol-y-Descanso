package com.example.hotelsolydescanso;

import java.io.Serializable;

public class Usuario implements Serializable {

    private String identificacion;
    private String nombres;
    private String apellidos;
    private String cargo;
    private String contrasena;

    public Usuario() {
    }

    public Usuario(
            String identificacion,
            String nombres,
            String apellidos,
            String cargo,
            String contrasena
    ) {
        this.identificacion = identificacion;
        this.nombres = nombres;
        this.apellidos = apellidos;
        this.cargo = cargo;
        this.contrasena = contrasena;
    }

    public String getIdentificacion() {
        return identificacion;
    }

    public void setIdentificacion(String identificacion) {
        this.identificacion = identificacion;
    }

    public String getNombres() {
        return nombres;
    }

    public void setNombres(String nombres) {
        this.nombres = nombres;
    }

    public String getApellidos() {
        return apellidos;
    }

    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    public String getCargo() {
        return cargo;
    }

    public void setCargo(String cargo) {
        this.cargo = cargo;
    }

    public String getContrasena() {
        return contrasena;
    }

    public void setContrasena(String contrasena) {
        this.contrasena = contrasena;
    }
}