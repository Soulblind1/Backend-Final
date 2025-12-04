package com.example.barbershop.repository;


import com.example.barbershop.entities.tipoServicio;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface tipoServicioRepository extends JpaRepository<tipoServicio, Integer> {

    Optional<tipoServicio> findByTipoServicio(String tipoServicio);

    List<tipoServicio> findByActivo(String activo);
}
