package com.example.barbershop.dto;

import lombok.Data;

@Data
public class authResponse {

    private String token;
    private String type = "Bearer";
    private String correo;
    private String nombre;
    private String tipoUsuario;
    private Integer usuarioId;
    
    public authResponse(String token, String correo, String nombre, String tipoUsuario, Integer usuarioId) {
        this.token = token;
        this.correo = correo;
        this.nombre = nombre;
        this.tipoUsuario = tipoUsuario;
        this.usuarioId = usuarioId;
    }
}
