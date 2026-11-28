package com.Aplicacion.Educativa_backend.Model;

import jakarta.persistence.*;

@Entity
@Table(name = "UTP")
public class UTP_model {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_utp")
    private Integer idUtp;

    @OneToOne
    @JoinColumn(name = "id_usuario", nullable = false, unique = true)
    private usuario_model usuario;

    @Column(nullable = false, unique = true, length = 12)
    private String rut;

    @Column(nullable = false, length = 100)
    private String nombre;

    @Column(nullable = false, length = 100)
    private String apellido;

    @Column(length = 100)
    private String cargo = "Jefe UTP";

    public UTP_model() {}

    public Integer getIdUtp() { return idUtp; }
    public void setIdUtp(Integer idUtp) { this.idUtp = idUtp; }
    public usuario_model getUsuario() { return usuario; }
    public void setUsuario(usuario_model usuario) { this.usuario = usuario; }
    public String getRut() { return rut; }
    public void setRut(String rut) { this.rut = rut; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getApellido() { return apellido; }
    public void setApellido(String apellido) { this.apellido = apellido; }
    public String getCargo() { return cargo; }
    public void setCargo(String cargo) { this.cargo = cargo; }
}