package com.example.barbershop.controller;

import com.example.barbershop.constants.EstadosServicio;
import com.example.barbershop.dto.CrearReservaRequest;
import com.example.barbershop.dto.servicioDto;
import com.example.barbershop.entities.estadoServicio;
import com.example.barbershop.entities.medioPago;
import com.example.barbershop.entities.servicio;
import com.example.barbershop.entities.usuario;
import com.example.barbershop.repository.medioPagoRepository;
import com.example.barbershop.service.servicioService;
import com.example.barbershop.service.usuarioService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/servicios")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
public class servicioController {

    private final servicioService servicioService;
    private final usuarioService usuarioService;
    private final medioPagoRepository medioPagoRepository;

    // ===== CRUD BÁSICO PARA ADMIN (usa DTO) =====

    @GetMapping
    public List<servicioDto> obtenerTodos() {
        return servicioService.obtenerTodosDTO();
    }

    @GetMapping("/{id}")
    public ResponseEntity<servicioDto> obtenerPorId(@PathVariable Integer id) {
        Optional<servicio> servOpt = servicioService.obtenerPorId(id);
        if (servOpt.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(servicioService.convertirADTO(servOpt.get()));
    }

    // ===== CONSULTAS POR CLIENTE / BARBERO (front cliente / barbero) =====

    @GetMapping("/cliente/{clienteId}")
    public List<servicioDto> obtenerPorCliente(@PathVariable Integer clienteId) {
        return servicioService.obtenerPorCliente(clienteId).stream()
                .map(servicioService::convertirADTO)
                .collect(Collectors.toList());
    }

    @GetMapping("/barbero/{barberoId}")
    public List<servicioDto> obtenerPorBarbero(@PathVariable Integer barberoId) {
        return servicioService.obtenerPorBarbero(barberoId).stream()
                .map(servicioService::convertirADTO)
                .collect(Collectors.toList());
    }

    // ===== RESERVA DESDE FRONT CLIENTE =====

    @PostMapping("/reservar")
    public ResponseEntity<servicioDto> reservar(@RequestBody CrearReservaRequest req) {
        System.out.println(">>> [RESERVAR] payload recibido: " + req);

        LocalDateTime fechaHora = LocalDateTime.parse(req.getFechaServicio());

        usuario cliente = usuarioService.obtenerPorId(req.getClienteId())
                .orElseThrow(() -> new RuntimeException("Cliente no encontrado"));

        usuario barbero = usuarioService.obtenerPorId(req.getBarberoId())
                .orElseThrow(() -> new RuntimeException("Barbero no encontrado"));

        servicio s = new servicio();
        s.setFechaServicio(fechaHora);
        s.setDireccion(req.getDireccion());
        s.setLobgeo(null);
        s.setObservaciones("Reserva vía web. Tel: " + req.getTelefono());
        s.setCliente(cliente);
        s.setBarbero(barbero);

        // Estado inicial: PENDIENTE
        estadoServicio pendiente = new estadoServicio();
        pendiente.setId(EstadosServicio.PENDIENTE);
        s.setEstadoServicio(pendiente);

        // ===== NUEVO: asignar medio de pago =====
        if (req.getMetodoPago() != null && !req.getMetodoPago().isBlank()) {
            String metodo = req.getMetodoPago().toUpperCase();
            medioPago mp = medioPagoRepository
                    .findByMedioPagoIgnoreCase(metodo)
                    .orElseThrow(() ->
                            new RuntimeException("Medio de pago no válido: " + metodo));
            s.setMedioPago(mp);
        }

        servicio guardado = servicioService.guardar(s);
        servicioDto dto = servicioService.convertirADTO(guardado);
        dto.setTelefono(req.getTelefono());

        return ResponseEntity.ok(dto);
    }

    // ===== CAMBIOS DE ESTADO (FINALIZAR / RECHAZAR) =====

    @PatchMapping("/{id}/finalizar")
    public ResponseEntity<servicioDto> finalizar(@PathVariable Integer id) {
        try {
            servicio actualizado = servicioService.marcarFinalizado(id);
            return ResponseEntity.ok(servicioService.convertirADTO(actualizado));
        } catch (IllegalStateException e) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, e.getMessage());
        }
    }

    @PatchMapping("/{id}/rechazar")
    public ResponseEntity<servicioDto> rechazar(@PathVariable Integer id) {
        try {
            servicio actualizado = servicioService.rechazarReserva(id);
            return ResponseEntity.ok(servicioService.convertirADTO(actualizado));
        } catch (IllegalStateException e) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, e.getMessage());
        }
    }
}
