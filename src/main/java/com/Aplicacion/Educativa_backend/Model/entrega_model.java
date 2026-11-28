package com.Aplicacion.Educativa_backend.Model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "entrega")
public class entrega_model {

    public enum EstadoEntrega {
        Enviado,
        Calificado,
        Atrasado
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_entrega")
    private Integer idEntrega;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "id_actividad", nullable = false)
    private actividad_model actividad;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "id_alumno", nullable = false)
    private alumno_model alumno;

    @Column(name = "numero_intento", nullable = false)
    private Integer numeroIntento = 1;

    @Column(name = "contenido_respuesta", columnDefinition = "TEXT")
    private String contenidoRespuesta;

    @Column(name = "url_archivo_entrega", length = 500)
    private String urlArchivoEntrega;

    @Column(name = "puntaje_obtenido", precision = 5, scale = 2)
    private BigDecimal puntajeObtenido;

    @Column(name = "retroalimentacion", columnDefinition = "TEXT")
    private String retroalimentacion;

    @Enumerated(EnumType.STRING)
    @Column(name = "estado", nullable = false)
    private EstadoEntrega estado = EstadoEntrega.Enviado;

    @Column(name = "fecha_entrega")
    private LocalDateTime fechaEntrega = LocalDateTime.now();

    public entrega_model() {}

    public Integer getIdEntrega() { return idEntrega; }
    public void setIdEntrega(Integer idEntrega) { this.idEntrega = idEntrega; }

    public actividad_model getActividad() { return actividad; }
    public void setActividad(actividad_model actividad) { this.actividad = actividad; }

    public alumno_model getAlumno() { return alumno; }
    public void setAlumno(alumno_model alumno) { this.alumno = alumno; }

    public Integer getNumeroIntento() { return numeroIntento; }
    public void setNumeroIntento(Integer numeroIntento) { this.numeroIntento = numeroIntento; }

    public String getContenidoRespuesta() { return contenidoRespuesta; }
    public void setContenidoRespuesta(String contenidoRespuesta) { this.contenidoRespuesta = contenidoRespuesta; }

    public String getUrlArchivoEntrega() { return urlArchivoEntrega; }
    public void setUrlArchivoEntrega(String urlArchivoEntrega) { this.urlArchivoEntrega = urlArchivoEntrega; }

    public BigDecimal getPuntajeObtenido() { return puntajeObtenido; }
    public void setPuntajeObtenido(BigDecimal puntajeObtenido) { this.puntajeObtenido = puntajeObtenido; }

    public String getRetroalimentacion() { return retroalimentacion; }
    public void setRetroalimentacion(String retroalimentacion) { this.retroalimentacion = retroalimentacion; }

    public EstadoEntrega getEstado() { return estado; }
    public void setEstado(EstadoEntrega estado) { this.estado = estado; }

    public LocalDateTime getFechaEntrega() { return fechaEntrega; }
    public void setFechaEntrega(LocalDateTime fechaEntrega) { this.fechaEntrega = fechaEntrega; }
}