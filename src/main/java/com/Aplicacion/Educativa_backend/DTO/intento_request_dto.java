package com.Aplicacion.Educativa_backend.DTO;

import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;

public class intento_request_dto {
    @NotNull
    private Integer idAlumno;

    private String respuesta;
    private String archivoUrl;
    private BigDecimal puntajeObtenido;

    public Integer getIdAlumno() { return idAlumno; }
    public void setIdAlumno(Integer idAlumno) { this.idAlumno = idAlumno; }
    public String getRespuesta() { return respuesta; }
    public void setRespuesta(String respuesta) { this.respuesta = respuesta; }
    public String getArchivoUrl() { return archivoUrl; }
    public void setArchivoUrl(String archivoUrl) { this.archivoUrl = archivoUrl; }
    public BigDecimal getPuntajeObtenido() { return puntajeObtenido; }
    public void setPuntajeObtenido(BigDecimal puntajeObtenido) { this.puntajeObtenido = puntajeObtenido; }
}