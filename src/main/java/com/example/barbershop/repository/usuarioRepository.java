package com.example.barbershop.repository;

import com.example.barbershop.entities.usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface usuarioRepository extends JpaRepository<usuario, Integer> {

    Optional<usuario> findByCorreo(String correo);

    Boolean existsByCorreo(String correo);

    List<usuario> findByActivo(String activo);

    @Query("SELECT u FROM usuario u WHERE u.tipoUsuario.id = :tipoUsuarioId AND u.activo = 'S'")
    List<usuario> findByTipoUsuarioAndActivo(@Param("tipoUsuarioId") Integer tipoUsuarioId);

    @Query("SELECT u FROM usuario u WHERE u.correo = :correo AND u.activo = 'S'")
    Optional<usuario> findActivoByCorreo(@Param("correo") String correo);

    @Query("SELECT u FROM usuario u WHERE u.correo = :correo AND u.activo = 'S'")
    Optional<usuario> findByCorreoAndActivo(@Param("correo") String correo);
}