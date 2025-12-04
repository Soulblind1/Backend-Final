package com.example.barbershop.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.barbershop.entities.tipoUsuario;

import java.util.List;
import java.util.Optional;

@Repository
public interface tipoUsuarioRepository extends JpaRepository<tipoUsuario, Integer>{

    Optional<tipoUsuario> findByTipoUsuario(String tipoUsuario);
    
    List<tipoUsuario> findByActivo(String activo);
}
