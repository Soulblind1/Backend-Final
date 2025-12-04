package com.example.barbershop.repository;

import com.example.barbershop.entities.barberoDisponibilidad;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.Optional;

public interface BarberoDisponibilidadRepository
        extends JpaRepository<barberoDisponibilidad, Integer> {

    Optional<barberoDisponibilidad> findByBarberoIdAndFecha(Integer barberoId, LocalDate fecha);
}