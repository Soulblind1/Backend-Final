package com.example.barbershop.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.example.barbershop.entities.servicio;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface servicioRespository extends JpaRepository<servicio, Integer> {

    List<servicio> findByClienteId(Integer clienteId);

    List<servicio> findByBarberoId(Integer barberoId);

    List<servicio> findByFechaServicioBetween(LocalDateTime start, LocalDateTime end);

    @Query("SELECT s FROM servicio s WHERE s.estadoServicio.id = :estadoId")
    List<servicio> findByEstadoServicio(@Param("estadoId") Integer estadoId);

    @Query("SELECT s FROM servicio s WHERE s.cliente.id = :clienteId AND s.estadoServicio.id = :estadoId")
    List<servicio> findByClienteAndEstado(@Param("clienteId") Integer clienteId,
                                          @Param("estadoId") Integer estadoId);

    @Query("SELECT s FROM servicio s WHERE s.barbero.id = :barberoId AND s.estadoServicio.id = :estadoId")
    List<servicio> findByBarberoAndEstado(@Param("barberoId") Integer barberoId,
                                          @Param("estadoId") Integer estadoId);

    @Query("SELECT COUNT(s) FROM servicio s WHERE s.barbero.id = :barberoId AND s.fechaServicio BETWEEN :start AND :end")
    Long countByBarberoAndFechaBetween(@Param("barberoId") Integer barberoId,
                                       @Param("start") LocalDateTime start,
                                       @Param("end") LocalDateTime end);

    @Query("SELECT s FROM servicio s " +
       "WHERE s.barbero.id = :barberoId " +
       "AND s.fechaServicio BETWEEN :start AND :end " +
       "AND s.estadoServicio.id <> :estadoCancelado")
List<servicio> findReservasDiaBarbero(@Param("barberoId") Integer barberoId,
                                      @Param("start") LocalDateTime start,
                                      @Param("end") LocalDateTime end,
                                      @Param("estadoCancelado") Integer estadoCancelado);
}
