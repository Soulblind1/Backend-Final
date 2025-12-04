package com.example.barbershop.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.example.barbershop.entities.comentario;

import java.util.List;

@Repository
public interface comentarioRepository extends JpaRepository<comentario, Integer>{

    List<comentario> findByUsuarioAltaId(Integer usuarioId);
    
    @Query("SELECT c FROM comentario c WHERE c.calificacion >= :minCalificacion")
    List<comentario> findByCalificacionGreaterThanEqual(@Param("minCalificacion") Double minCalificacion);
    
    @Query("SELECT AVG(c.calificacion) FROM comentario c WHERE c.usuarioAlta.id = :usuarioId")
    Double findAverageCalificacionByUsuario(@Param("usuarioId") Integer usuarioId);
    
    List<comentario> findByTipoComentarioId(Integer tipoComentarioId);
}
