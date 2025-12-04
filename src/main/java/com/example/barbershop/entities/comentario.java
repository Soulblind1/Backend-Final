package com.example.barbershop.entities;

import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "comentario")
public class comentario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    
    @Column(name = "s_comentario", columnDefinition = "TEXT")
    private String comentario;
    
    @Column(name = "n_calificacion", precision = 10, scale = 2)
    private BigDecimal calificacion;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "c_usu_alta")
    private usuario usuarioAlta;
    
    @CreationTimestamp
    @Column(name = "f_alta", updatable = false)
    private LocalDateTime fechaAlta;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "c_usu_actualiza")
    private usuario usuarioActualiza;
    
    @UpdateTimestamp
    @Column(name = "f_actualiza")
    private LocalDateTime fechaActualiza;
    
    @Column(name = "c_activo", length = 1)
    private String activo = "S";
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "c_tipo_comentario")
    private tipoComentario tipoComentario;

}
