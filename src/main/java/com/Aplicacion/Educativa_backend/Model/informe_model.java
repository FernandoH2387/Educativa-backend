package com.Aplicacion.Educativa_backend.Model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "Informe_Pedagogico")
public class informe_model {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_informe")
    private Integer idInforme;

    @ManyToOne
    @JoinColumn(name = "id_profesor", nullable = false)
    private profesor_model profesor;

    @ManyToOne
    @JoinColumn(name = "id_asignatura", nullable = false)
    private asignatura_model asignatura;

    @Column(nullable = false, length = 200)
    private String titulo;

    @Column(nullable = false, length = 50)
    private String periodo;

    @Column(name = "resumen_desempeno", nullable = false, columnDefinition = "TEXT")
    private String resumenDesempeno;

    @Column(name = "promedio_general", precision = 5, scale = 2)
    private BigDecimal promedioGeneral;

    @Column(name = "porcentaje_aprobacion", precision = 5, scale = 2)
    private BigDecimal porcentajeAprobacion;

    @Column(nullable = false)
    private Boolean validado = false;

    @Column(name = "fecha_generacion", nullable = false, updatable = false)
    private LocalDateTime fechaGeneracion = LocalDateTime.now();

    @Column(name = "fecha_validacion")
    private LocalDateTime fechaValidacion;

    @Column(name = "url_documento_pdf", length = 255)
    private String urlDocumentoPdf;

    public informe_model() {}

    public Integer getIdInforme() { return idInforme; }
    public void setIdInforme(Integer idInforme) { this.idInforme = idInforme; }
    public profesor_model getProfesor() { return profesor; }
    public void setProfesor(profesor_model profesor) { this.profesor = profesor; }
    public asignatura_model getAsignatura() { return asignatura; }
    public void setAsignatura(asignatura_model asignatura) { this.asignatura = asignatura; }
    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }
    public String getPeriodo() { return periodo; }
    public void setPeriodo(String periodo) { this.periodo = periodo; }
    public String getResumenDesempeno() { return resumenDesempeno; }
    public void setResumenDesempeno(String resumenDesempeno) { this.resumenDesempeno = resumenDesempeno; }
    public BigDecimal getPromedioGeneral() { return promedioGeneral; }
    public void setPromedioGeneral(BigDecimal promedioGeneral) { this.promedioGeneral = promedioGeneral; }
    public BigDecimal getPorcentajeAprobacion() { return porcentajeAprobacion; }
    public void setPorcentajeAprobacion(BigDecimal porcentajeAprobacion) { this.porcentajeAprobacion = porcentajeAprobacion; }
    public Boolean getValidado() { return validado; }
    public void setValidado(Boolean validado) { this.validado = validado; }
    public LocalDateTime getFechaGeneracion() { return fechaGeneracion; }
    public void setFechaGeneracion(LocalDateTime fechaGeneracion) { this.fechaGeneracion = fechaGeneracion; }
    public LocalDateTime getFechaValidacion() { return fechaValidacion; }
    public void setFechaValidacion(LocalDateTime fechaValidacion) { this.fechaValidacion = fechaValidacion; }
    public String getUrlDocumentoPdf() { return urlDocumentoPdf; }
    public void setUrlDocumentoPdf(String urlDocumentoPdf) { this.urlDocumentoPdf = urlDocumentoPdf; }
}