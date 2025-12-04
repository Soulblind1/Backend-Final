package com.example.barbershop.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.barbershop.entities.estadoServicio;

import java.util.List;
import java.util.Optional;

@Repository
public interface estadoServicioRepository extends JpaRepository<estadoServicio, Integer> {

    Optional<estadoServicio> findByEstadoServicio(String estadoServicio);
    
    List<estadoServicio> findByActivo(String activo);
}
