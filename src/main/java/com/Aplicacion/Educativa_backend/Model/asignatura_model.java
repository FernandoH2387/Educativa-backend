package com.Aplicacion.Educativa_backend.Model;

import jakarta.persistence.*;

@Entity
@Table(name = "Asignatura")
public class asignatura_model {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_asignatura")
    private Integer idAsignatura;

    @ManyToOne
    @JoinColumn(name = "id_utp", nullable = false)
    private UTP_model utp;

    @ManyToOne
    @JoinColumn(name = "id_profesor", nullable = false)
    private profesor_model profesor;

    @Column(nullable = false, length = 100)
    private String nombre;

    @Column(nullable = false, unique = true, length = 20)
    private String codigo;

    @Column(columnDefinition = "TEXT")
    private String descripcion;

    public asignatura_model() {}

    public Integer getIdAsignatura() { return idAsignatura; }
    public void setIdAsignatura(Integer idAsignatura) { this.idAsignatura = idAsignatura; }
    public UTP_model getUtp() { return utp; }
    public void setUtp(UTP_model utp) { this.utp = utp; }
    public profesor_model getProfesor() { return profesor; }
    public void setProfesor(profesor_model profesor) { this.profesor = profesor; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getCodigo() { return codigo; }
    public void setCodigo(String codigo) { this.codigo = codigo; }
    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
}