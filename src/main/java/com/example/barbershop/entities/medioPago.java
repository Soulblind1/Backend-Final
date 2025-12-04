package com.example.barbershop.entities;

import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "medio_pago")
public class medioPago {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    
    @Column(name = "s_medio_pago", nullable = false, length = 100)
    private String medioPago;
    
    @Column(name = "n_monto", precision = 10, scale = 2)
    private BigDecimal monto;
    
    @CreationTimestamp
    @Column(name = "f_alta", updatable = false)
    private LocalDateTime fechaAlta;
    
    @Column(name = "c_activo", length = 1)
    private String activo = "S";

}
