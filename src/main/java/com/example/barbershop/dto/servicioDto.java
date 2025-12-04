package com.example.barbershop.dto;


import java.time.LocalDateTime;

import lombok.Data;

@Data
public class servicioDto {

    private Integer id;
    private LocalDateTime fechaServicio;
    private String direccion;
    private String lobgeo;
    private String observaciones;
    private LocalDateTime fechaAlta;
    
    private Integer tipoServicioId;
    private String tipoServicio;
    
    private Integer medioPagoId;
    private String medioPago;
    
    private Integer estadoServicioId;
    private String estadoServicio;
    
    private Integer clienteId;
    private String clienteNombre;
    private String telefono;
    private Integer barberoId;
    private String barberoNombre;
    
    private Integer comentarioId;
    private Integer historicoServicioId;        
}
