package com.example.barbershop.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class usuarioDto {

    private Integer id;
    private String nombre;
    private String apellido;
    private String numero;
    private String correo;
    private LocalDateTime fechaAlta;
    private LocalDateTime fechaActualiza;
    private String activo;
    private Integer tipoUsuarioId;
    private String tipoUsuario;

    public usuarioDto(Integer id, String nombre, String apellido, String numero, String correo, 
                     LocalDateTime fechaAlta, LocalDateTime fechaActualiza, String activo, 
                     Integer tipoUsuarioId, String tipoUsuario) {
        this.id = id;
        this.nombre = nombre;
        this.apellido = apellido;
        this.numero = numero;
        this.correo = correo;
        this.fechaAlta = fechaAlta;
        this.fechaActualiza = fechaActualiza;
        this.activo = activo;
        this.tipoUsuarioId = tipoUsuarioId;
        this.tipoUsuario = tipoUsuario;
    }
}
