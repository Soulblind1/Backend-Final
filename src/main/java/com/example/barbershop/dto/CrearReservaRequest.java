package com.example.barbershop.dto;

import lombok.Data;

@Data
public class CrearReservaRequest {
    private Integer barberoId;
    private Integer clienteId;
    private String fechaServicio; 
    private String direccion;
    private String nombreCliente;
    private String telefono;
    private String metodoPago; 
}