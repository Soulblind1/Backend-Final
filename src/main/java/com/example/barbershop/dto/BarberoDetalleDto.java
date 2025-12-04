package com.example.barbershop.dto;

import lombok.Data;
import java.math.BigDecimal;

@Data
public class BarberoDetalleDto {
    private Integer id;
    private String nombreCompleto;
    private BigDecimal precio;
    private String fotoUrl;
    private String descripcion;
}