package com.example.barbershop.dto;

import lombok.Data;
import java.math.BigDecimal;

@Data
public class BarberoResumenDto {
    private Integer id;
    private String nombreCompleto;
    private BigDecimal precio;  
    private String fotoUrl;
}
