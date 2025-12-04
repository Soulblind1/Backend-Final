package com.example.barbershop.service;

import com.example.barbershop.entities.barberoDisponibilidad;
import com.example.barbershop.entities.servicio;
import com.example.barbershop.repository.BarberoDisponibilidadRepository;
import com.example.barbershop.repository.servicioRespository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.*;
import java.time.temporal.ChronoUnit;
import java.util.*;
import java.util.stream.Collectors;

@Service
@Transactional
@RequiredArgsConstructor
public class BarberoDisponibilidadService {

    private final BarberoDisponibilidadRepository dispRepo;
    private final servicioRespository servicioRepo;

    public barberoDisponibilidad guardarDisponibilidad(Integer barberoId,
                                                       LocalDate fecha,
                                                       LocalTime horaInicio,
                                                       LocalTime horaFin,
                                                       Integer duracionBloque) {

        barberoDisponibilidad disp = dispRepo
                .findByBarberoIdAndFecha(barberoId, fecha)
                .orElseGet(barberoDisponibilidad::new);

        disp.setBarbero(new com.example.barbershop.entities.usuario());
        disp.getBarbero().setId(barberoId);

        disp.setFecha(fecha);
        disp.setHoraInicio(horaInicio);
        disp.setHoraFin(horaFin);
        disp.setDuracionBloque(duracionBloque);

        return dispRepo.save(disp);
    }

    public List<LocalTime> obtenerSlotsDisponibles(Integer barberoId, LocalDate fecha,
                                                   Integer estadoCanceladoId) {
        Optional<barberoDisponibilidad> opt = dispRepo.findByBarberoIdAndFecha(barberoId, fecha);
        if (opt.isEmpty()) return Collections.emptyList();

        barberoDisponibilidad disp = opt.get();

        LocalDateTime start = fecha.atStartOfDay();
        LocalDateTime end = fecha.plusDays(1).atStartOfDay();

        List<servicio> reservas = servicioRepo.findReservasDiaBarbero(
                barberoId, start, end, estadoCanceladoId
        );

        Set<LocalTime> horasOcupadas = reservas.stream()
                .map(s -> s.getFechaServicio().toLocalTime().truncatedTo(ChronoUnit.MINUTES))
                .collect(Collectors.toSet());

        List<LocalTime> libres = new ArrayList<>();
        LocalTime t = disp.getHoraInicio();

        while (!t.isAfter(disp.getHoraFin().minusMinutes(disp.getDuracionBloque()))) {
            if (!horasOcupadas.contains(t)) {
                libres.add(t);
            }
            t = t.plusMinutes(disp.getDuracionBloque());
        }
        return libres;
    }
}