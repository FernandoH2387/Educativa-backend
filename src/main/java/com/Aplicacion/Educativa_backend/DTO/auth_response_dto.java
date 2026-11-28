package com.Aplicacion.Educativa_backend.DTO;

public class auth_response_dto {
    private String token;
    private Integer idUsuario;
    private String correo;
    private String rol;

    public auth_response_dto(String token, Integer idUsuario, String correo, String rol) {
        this.token = token;
        this.idUsuario = idUsuario;
        this.correo = correo;
        this.rol = rol;
    }

    public String getToken() { return token; }
    public void setToken(String token) { this.token = token; }
    public Integer getIdUsuario() { return idUsuario; }
    public void setIdUsuario(Integer idUsuario) { this.idUsuario = idUsuario; }
    public String getCorreo() { return correo; }
    public void setCorreo(String correo) { this.correo = correo; }
    public String getRol() { return rol; }
    public void setRol(String rol) { this.rol = rol; }
}