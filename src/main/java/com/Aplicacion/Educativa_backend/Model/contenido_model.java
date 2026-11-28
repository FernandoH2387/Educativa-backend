package com.Aplicacion.Educativa_backend.Model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "Contenido")
public class contenido_model {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_contenido")
    private Integer idContenido;

    @ManyToOne
    @JoinColumn(name = "id_profesor", nullable = false)
    private profesor_model profesor;

    @ManyToOne
    @JoinColumn(name = "id_asignatura", nullable = false)
    private asignatura_model asignatura;

    @ManyToOne
    @JoinColumn(name = "id_utp")
    private UTP_model utp;

    @Column(nullable = false, length = 200)
    private String titulo;

    @Column(columnDefinition = "TEXT")
    private String descripcion;

    @Column(name = "tipo_archivo", nullable = false, length = 50)
    private String tipoArchivo;

    @Column(name = "url_archivo", nullable = false, length = 255)
    private String urlArchivo;

    @Column(name = "fecha_creacion", nullable = false, updatable = false)
    private LocalDateTime fechaCreacion = LocalDateTime.now();

    @Enumerated(EnumType.STRING)
    @Column(name = "estado_autorizacion", nullable = false)
    private EstadoAutorizacion estadoAutorizacion = EstadoAutorizacion.Pendiente;

    @Column(name = "fecha_autorizacion")
    private LocalDateTime fechaAutorizacion;

    @Column(name = "observacion_utp", columnDefinition = "TEXT")
    private String observacionUtp;

    public enum EstadoAutorizacion { Pendiente, Autorizado, Rechazado }

    public contenido_model() {}

    public Integer getIdContenido() { return idContenido; }
    public void setIdContenido(Integer idContenido) { this.idContenido = idContenido; }
    public profesor_model getProfesor() { return profesor; }
    public void setProfesor(profesor_model profesor) { this.profesor = profesor; }
    public asignatura_model getAsignatura() { return asignatura; }
    public void setAsignatura(asignatura_model asignatura) { this.asignatura = asignatura; }
    public UTP_model getUtp() { return utp; }
    public void setUtp(UTP_model utp) { this.utp = utp; }
    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }
    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
    public String getTipoArchivo() { return tipoArchivo; }
    public void setTipoArchivo(String tipoArchivo) { this.tipoArchivo = tipoArchivo; }
    public String getUrlArchivo() { return urlArchivo; }
    public void setUrlArchivo(String urlArchivo) { this.urlArchivo = urlArchivo; }
    public LocalDateTime getFechaCreacion() { return fechaCreacion; }
    public void setFechaCreacion(LocalDateTime fechaCreacion) { this.fechaCreacion = fechaCreacion; }
    public EstadoAutorizacion getEstadoAutorizacion() { return estadoAutorizacion; }
    public void setEstadoAutorizacion(EstadoAutorizacion estadoAutorizacion) { this.estadoAutorizacion = estadoAutorizacion; }
    public LocalDateTime getFechaAutorizacion() { return fechaAutorizacion; }
    public void setFechaAutorizacion(LocalDateTime fechaAutorizacion) { this.fechaAutorizacion = fechaAutorizacion; }
    public String getObservacionUtp() { return observacionUtp; }
    public void setObservacionUtp(String observacionUtp) { this.observacionUtp = observacionUtp; }
}
