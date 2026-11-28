package com.Aplicacion.Educativa_backend.DTO;

import jakarta.validation.constraints.NotNull;

public class autorizar_contenido_dto {
    @NotNull
    private Integer idUtp;

    @NotNull
    private Boolean aprobado;

    private String observacion;

    public Integer getIdUtp() { return idUtp; }
    public void setIdUtp(Integer idUtp) { this.idUtp = idUtp; }
    public Boolean getAprobado() { return aprobado; }
    public void setAprobado(Boolean aprobado) { this.aprobado = aprobado; }
    public String getObservacion() { return observacion; }
    public void setObservacion(String observacion) { this.observacion = observacion; }
}