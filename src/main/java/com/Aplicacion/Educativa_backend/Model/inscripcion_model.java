package com.Aplicacion.Educativa_backend.Model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "Inscripcion", uniqueConstraints = {
        @UniqueConstraint(name = "uq_alumno_asignatura", columnNames = {"id_alumno", "id_asignatura"})
})
public class inscripcion_model {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_inscripcion")
    private Integer idInscripcion;

    @ManyToOne
    @JoinColumn(name = "id_alumno", nullable = false)
    private alumno_model alumno;

    @ManyToOne
    @JoinColumn(name = "id_asignatura", nullable = false)
    private asignatura_model asignatura;

    @Column(name = "fecha_inscripcion", nullable = false)
    private LocalDate fechaInscripcion = LocalDate.now();

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private EstadoInscripcion estado = EstadoInscripcion.Cursando;

    public enum EstadoInscripcion { Cursando, Aprobado, Reprobado }

    public inscripcion_model() {}

    public Integer getIdInscripcion() { return idInscripcion; }
    public void setIdInscripcion(Integer idInscripcion) { this.idInscripcion = idInscripcion; }
    public alumno_model getAlumno() { return alumno; }
    public void setAlumno(alumno_model alumno) { this.alumno = alumno; }
    public asignatura_model getAsignatura() { return asignatura; }
    public void setAsignatura(asignatura_model asignatura) { this.asignatura = asignatura; }
    public LocalDate getFechaInscripcion() { return fechaInscripcion; }
    public void setFechaInscripcion(LocalDate fechaInscripcion) { this.fechaInscripcion = fechaInscripcion; }
    public EstadoInscripcion getEstado() { return estado; }
    public void setEstado(EstadoInscripcion estado) { this.estado = estado; }
}