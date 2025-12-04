package com.example.barbershop.service;

import com.example.barbershop.constants.EstadosServicio;
import com.example.barbershop.dto.servicioDto;
import com.example.barbershop.entities.estadoServicio;
import com.example.barbershop.entities.servicio;
import com.example.barbershop.entities.usuario;
import com.example.barbershop.repository.servicioRespository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@Transactional
public class servicioService {

    @Autowired
    private servicioRespository servicioRepository;

  

    public List<servicio> obtenerTodos() {
        return servicioRepository.findAll();
    }

    public Optional<servicio> obtenerPorId(Integer id) {
        return servicioRepository.findById(id);
    }

    public servicio guardar(servicio servicio) {
        return servicioRepository.save(servicio);
    }

    public void eliminar(Integer id) {
        servicioRepository.deleteById(id);
    }

    // ===== CONSULTAS =====

    public List<servicio> obtenerPorCliente(Integer clienteId) {
        return servicioRepository.findByClienteId(clienteId);
    }

    public List<servicio> obtenerPorBarbero(Integer barberoId) {
        return servicioRepository.findByBarberoId(barberoId);
    }

    public List<servicio> obtenerPorRangoFechas(LocalDateTime inicio, LocalDateTime fin) {
        return servicioRepository.findByFechaServicioBetween(inicio, fin);
    }

    public List<servicio> obtenerPorEstado(Integer estadoId) {
        return servicioRepository.findByEstadoServicio(estadoId);
    }

    public List<servicioDto> obtenerTodosDTO() {
        return servicioRepository.findAll().stream()
                .map(this::convertirADTO)
                .collect(Collectors.toList());
    }


    public servicio actualizarEstadoServicio(Integer servicioId, Integer nuevoEstadoId) {
        servicio s = servicioRepository.findById(servicioId)
                .orElseThrow(() ->
                        new RuntimeException("Servicio no encontrado con ID: " + servicioId));

        estadoServicio est = new estadoServicio();
        est.setId(nuevoEstadoId);
        s.setEstadoServicio(est);

        return servicioRepository.save(s);
    }

    public servicio marcarFinalizado(Integer servicioId) {
        servicio s = servicioRepository.findById(servicioId)
                .orElseThrow(() -> new RuntimeException("Servicio no encontrado"));

        LocalDateTime ahora = LocalDateTime.now();
        if (ahora.isBefore(s.getFechaServicio())) {
            throw new IllegalStateException(
                    "No se puede marcar como finalizado antes de la hora reservada");
        }

  
        if (s.getEstadoServicio() == null ||
                s.getEstadoServicio().getId() == EstadosServicio.PENDIENTE) {

            estadoServicio est = new estadoServicio();
            est.setId(EstadosServicio.FINALIZADO);
            s.setEstadoServicio(est);
            return servicioRepository.save(s);
        }

        return s;
    }

  
    public servicio rechazarReserva(Integer servicioId) {
        servicio s = servicioRepository.findById(servicioId)
                .orElseThrow(() -> new RuntimeException("Servicio no encontrado"));

        LocalDateTime ahora = LocalDateTime.now();
        LocalDateTime limite = s.getFechaServicio().minusHours(1);

        if (!ahora.isBefore(limite)) {
            throw new IllegalStateException(
                    "No se puede rechazar la reserva con menos de 1 hora de anticipación");
        }

        estadoServicio est = new estadoServicio();
        est.setId(EstadosServicio.RECHAZADO);
        s.setEstadoServicio(est);

        return servicioRepository.save(s);
    }

    // ===== MAPEADOR A DTO =====

    public servicioDto convertirADTO(servicio servicio) {
        servicioDto dto = new servicioDto();
        dto.setId(servicio.getId());
        dto.setFechaServicio(servicio.getFechaServicio());
        dto.setDireccion(servicio.getDireccion());
        dto.setLobgeo(servicio.getLobgeo());
        dto.setObservaciones(servicio.getObservaciones());
        dto.setFechaAlta(servicio.getFechaAlta());

        if (servicio.getTipoServicio() != null) {
            dto.setTipoServicioId(servicio.getTipoServicio().getId());
            dto.setTipoServicio(servicio.getTipoServicio().getTipoServicio());
        }

        if (servicio.getMedioPago() != null) {
            dto.setMedioPagoId(servicio.getMedioPago().getId());
            dto.setMedioPago(servicio.getMedioPago().getMedioPago());
        }

        if (servicio.getEstadoServicio() != null) {
            dto.setEstadoServicioId(servicio.getEstadoServicio().getId());
            dto.setEstadoServicio(servicio.getEstadoServicio().getEstadoServicio());
        }

        if (servicio.getCliente() != null) {
            dto.setClienteId(servicio.getCliente().getId());
            dto.setClienteNombre(
                    servicio.getCliente().getNombre() + " " + servicio.getCliente().getApellido()
            );
        }

        if (servicio.getBarbero() != null) {
            dto.setBarberoId(servicio.getBarbero().getId());
            dto.setBarberoNombre(
                    servicio.getBarbero().getNombre() + " " + servicio.getBarbero().getApellido()
            );
        }

        if (servicio.getComentario() != null) {
            dto.setComentarioId(servicio.getComentario().getId());
        }

        if (servicio.getHistoricoServicio() != null) {
            dto.setHistoricoServicioId(servicio.getHistoricoServicio().getId());
        }

       
        String obs = servicio.getObservaciones();
        if (obs != null) {
            int idx = obs.indexOf("Tel:");
            if (idx != -1) {
                String tel = obs.substring(idx + 4).trim();
                dto.setTelefono(tel);
            }
        }

        return dto;
    }
}