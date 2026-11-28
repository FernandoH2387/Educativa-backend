package com.Aplicacion.Educativa_backend.DTO;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.time.LocalDateTime;

public class actividad_request_dto {
    @NotNull
    private Integer idContenido;

    @NotNull
    private Integer idProfesor;

    @NotBlank
    private String titulo;

    @NotBlank
    private String instrucciones;

    @NotBlank
    private String tipoActividad; // Cuestionario, Guia_Practica, Tarea, Quiz

    @NotNull @Min(1)
    private Integer intentosMaximos;

    private BigDecimal puntajeMaximo;
    private LocalDateTime fechaLimite;

    public Integer getIdContenido() { return idContenido; }
    public void setIdContenido(Integer idContenido) { this.idContenido = idContenido; }
    public Integer getIdProfesor() { return idProfesor; }
    public void setIdProfesor(Integer idProfesor) { this.idProfesor = idProfesor; }
    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }
    public String getInstrucciones() { return instrucciones; }
    public void setInstrucciones(String instrucciones) { this.instrucciones = instrucciones; }
    public String getTipoActividad() { return tipoActividad; }
    public void setTipoActividad(String tipoActividad) { this.tipoActividad = tipoActividad; }
    public Integer getIntentosMaximos() { return intentosMaximos; }
    public void setIntentosMaximos(Integer intentosMaximos) { this.intentosMaximos = intentosMaximos; }
    public BigDecimal getPuntajeMaximo() { return puntajeMaximo; }
    public void setPuntajeMaximo(BigDecimal puntajeMaximo) { this.puntajeMaximo = puntajeMaximo; }
    public LocalDateTime getFechaLimite() { return fechaLimite; }
    public void setFechaLimite(LocalDateTime fechaLimite) { this.fechaLimite = fechaLimite; }
}