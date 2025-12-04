package com.example.barbershop.entities;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalTime;

@Data
@Entity
@Table(name = "barbero_disponibilidad")
public class barberoDisponibilidad {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "c_barbero", nullable = false)
    private usuario barbero;

    @Column(name = "f_fecha", nullable = false)
    private LocalDate fecha;

    @Column(name = "h_inicio", nullable = false)
    private LocalTime horaInicio;

    @Column(name = "h_fin", nullable = false)
    private LocalTime horaFin;

    @Column(name = "n_duracion_bloque", nullable = false)
    private Integer duracionBloque = 60; 
}