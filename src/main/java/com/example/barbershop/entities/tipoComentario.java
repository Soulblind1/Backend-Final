package com.example.barbershop.entities;

import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "tipo_comentario")
public class tipoComentario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    
    @Column(name = "s_tipo_comentario", nullable = false, length = 100)
    private String tipoComentario;
    
    @CreationTimestamp
    @Column(name = "f_alta", updatable = false)
    private LocalDateTime fechaAlta;
    
    @Column(name = "c_activo", length = 1)
    private String activo = "S";
}
