package com.Aplicacion.Educativa_backend.DTO;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public class registro_request_dto {
    @NotBlank @Email
    private String correo;

    @NotBlank
    private String password;

    @NotBlank
    private String rol; // UTP, Profesor o Alumno

    @NotBlank
    private String rut;

    @NotBlank
    private String nombre;

    @NotBlank
    private String apellido;

    private String extra; // cargo, especialidad o curso

    public String getCorreo() { return correo; }
    public void setCorreo(String correo) { this.correo = correo; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    public String getRol() { return rol; }
    public void setRol(String rol) { this.rol = rol; }
    public String getRut() { return rut; }
    public void setRut(String rut) { this.rut = rut; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getApellido() { return apellido; }
    public void setApellido(String apellido) { this.apellido = apellido; }
    public String getExtra() { return extra; }
    public void setExtra(String extra) { this.extra = extra; }
}