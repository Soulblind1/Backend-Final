package com.example.barbershop.entities;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
@Entity
@Table(name = "usuario")
public class usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    
    @NotBlank
    @Column(name = "s_nombre", nullable = false)
    private String nombre;
    
        @Column(name = "n_precio_barbero")
    private BigDecimal precioBarbero;

    @Column(name = "s_foto_url")
    private String fotoUrl;

    @Column(name = "s_descripcion", length = 500)
    private String descripcion;

    @NotBlank
    @Column(name = "s_apellido", nullable = false)
    private String apellido;
    
    @Column(name = "s_numero")
    private String numero;
    
    @Email
    @Column(name = "s_correo", unique = true)
    private String correo;
    
    @Column(name = "password")
    private String password;
    
    @CreationTimestamp
    @Column(name = "f_alta", updatable = false)
    private LocalDateTime fechaAlta;
    
    @UpdateTimestamp
    @Column(name = "f_actualiza")
    private LocalDateTime fechaActualiza;
    
    @Column(name = "c_activo", length = 1)
    private String activo = "S";
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "c_tipo_usuario")
    private tipoUsuario tipoUsuario;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "c_historico_usuario")
    private hitoricoUsuario historicoUsuario;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "c_comentario_usuario")
    private comentario comentarioUsuario;
    

}
