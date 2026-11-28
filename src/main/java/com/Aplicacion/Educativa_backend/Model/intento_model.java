package com.Aplicacion.Educativa_backend.Model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "Intento_Actividad")
public class intento_model {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_intento")
    private Integer idIntento;

    @ManyToOne
    @JoinColumn(name = "id_actividad", nullable = false)
    private actividad_model actividad;

    @ManyToOne
    @JoinColumn(name = "id_alumno", nullable = false)
    private alumno_model alumno;

    @Column(name = "numero_intento", nullable = false)
    private Integer numeroIntento;

    @Column(name = "respuesta_estudiante", columnDefinition = "TEXT")
    private String respuestaEstudiante;

    @Column(name = "archivo_entrega_url", length = 255)
    private String archivoEntregaUrl;

    @Column(name = "puntaje_obtenido", precision = 5, scale = 2)
    private BigDecimal puntajeObtenido;

    @Column(name = "fecha_realizacion", nullable = false)
    private LocalDateTime fechaRealizacion = LocalDateTime.now();

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private EstadoIntento estado = EstadoIntento.Completado;

    public enum EstadoIntento { En_Progreso, Completado, Calificado }

    public intento_model() {}

    public Integer getIdIntento() { return idIntento; }
    public void setIdIntento(Integer idIntento) { this.idIntento = idIntento; }
    public actividad_model getActividad() { return actividad; }
    public void setActividad(actividad_model actividad) { this.actividad = actividad; }
    public alumno_model getAlumno() { return alumno; }
    public void setAlumno(alumno_model alumno) { this.alumno = alumno; }
    public Integer getNumeroIntento() { return numeroIntento; }
    public void setNumeroIntento(Integer numeroIntento) { this.numeroIntento = numeroIntento; }
    public String getRespuestaEstudiante() { return respuestaEstudiante; }
    public void setRespuestaEstudiante(String respuestaEstudiante) { this.respuestaEstudiante = respuestaEstudiante; }
    public String getArchivoEntregaUrl() { return archivoEntregaUrl; }
    public void setArchivoEntregaUrl(String archivoEntregaUrl) { this.archivoEntregaUrl = archivoEntregaUrl; }
    public BigDecimal getPuntajeObtenido() { return puntajeObtenido; }
    public void setPuntajeObtenido(BigDecimal puntajeObtenido) { this.puntajeObtenido = puntajeObtenido; }
    public LocalDateTime getFechaRealizacion() { return fechaRealizacion; }
    public void setFechaRealizacion(LocalDateTime fechaRealizacion) { this.fechaRealizacion = fechaRealizacion; }
    public EstadoIntento getEstado() { return estado; }
    public void setEstado(EstadoIntento estado) { this.estado = estado; }
}