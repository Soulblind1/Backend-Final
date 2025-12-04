package com.example.barbershop.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.barbershop.entities.medioPago;

import java.util.List;
import java.util.Optional;

@Repository
public interface medioPagoRepository extends JpaRepository<medioPago, Integer> {

       Optional<medioPago> findByMedioPagoIgnoreCase(String medioPago);
    List<medioPago> findByActivo(String activo);
}
