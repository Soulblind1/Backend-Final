package com.example.barbershop.dto;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class comentarioDto {

    private Integer id;
    private String comentario;
    private BigDecimal calificacion;
    private LocalDateTime fechaAlta;
    private LocalDateTime fechaActualiza;
    private String activo;
    
    private Integer usuarioAltaId;
    private String usuarioAltaNombre;
    
    private Integer usuarioActualizaId;
    private String usuarioActualizaNombre;
    
    private Integer tipoComentarioId;
    private String tipoComentario;
}
