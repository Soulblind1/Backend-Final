package com.example.barbershop.entities;

import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "servicio")
public class servicio {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    
    @Column(name = "f_servicio", nullable = false)
    private LocalDateTime fechaServicio;
    
    @Column(name = "s_direccion")
    private String direccion;
    
    @Column(name = "s_lobgeo")
    private String lobgeo;
    
    @Column(name = "s_observaciones", columnDefinition = "TEXT")
    private String observaciones;
    
    @CreationTimestamp
    @Column(name = "f_alta", updatable = false)
    private LocalDateTime fechaAlta;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "c_tipo_servicio")
    private tipoServicio tipoServicio;
        
    @ManyToOne
    @JoinColumn(name = "id_medio_pago")
    private medioPago medioPago;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "c_estado_servicio")
    private estadoServicio estadoServicio;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "c_usu_cliente")
    private usuario cliente;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "c_usu_barbero")
    private usuario barbero;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "c_comentario")
    private comentario comentario;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "c_historico_servicio")
    private historicoServicio historicoServicio;

}
