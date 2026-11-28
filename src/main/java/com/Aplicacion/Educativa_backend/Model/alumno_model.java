package com.Aplicacion.Educativa_backend.Model;

import jakarta.persistence.*;

@Entity
@Table(name = "Alumno")
public class alumno_model {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_alumno")
    private Integer idAlumno;

    @OneToOne
    @JoinColumn(name = "id_usuario", nullable = false, unique = true)
    private usuario_model usuario;

    @Column(nullable = false, unique = true, length = 12)
    private String rut;

    @Column(nullable = false, length = 100)
    private String nombre;

    @Column(nullable = false, length = 100)
    private String apellido;

    @Column(nullable = false, length = 50)
    private String curso;

    public alumno_model() {}

    public Integer getIdAlumno() { return idAlumno; }
    public void setIdAlumno(Integer idAlumno) { this.idAlumno = idAlumno; }
    public usuario_model getUsuario() { return usuario; }
    public void setUsuario(usuario_model usuario) { this.usuario = usuario; }
    public String getRut() { return rut; }
    public void setRut(String rut) { this.rut = rut; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getApellido() { return apellido; }
    public void setApellido(String apellido) { this.apellido = apellido; }
    public String getCurso() { return curso; }
    public void setCurso(String curso) { this.curso = curso; }
}