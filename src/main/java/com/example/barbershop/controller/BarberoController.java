package com.example.barbershop.controller;

import com.example.barbershop.dto.BarberoDetalleDto;
import com.example.barbershop.dto.BarberoResumenDto;
import com.example.barbershop.dto.servicioDto;
import com.example.barbershop.entities.usuario;
import com.example.barbershop.service.BarberoDisponibilidadService;
import com.example.barbershop.service.servicioService;
import com.example.barbershop.service.usuarioService;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.User;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/barberos")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
public class BarberoController {

    private final usuarioService usuarioService;
    private final servicioService servicioService;
    private final BarberoDisponibilidadService dispService;

    private static final Integer TIPO_USUARIO_BARBERO_ID = 2;
    private static final Integer ESTADO_CANCELADO_ID = 3;

    // ===== LISTA DE BARBEROS PARA EL CLIENTE =====
    @GetMapping
    public List<BarberoResumenDto> listarBarberos() {
        return usuarioService.obtenerEntidadesPorTipoUsuario(TIPO_USUARIO_BARBERO_ID)
                .stream()
                .map(this::toResumen)
                .collect(Collectors.toList());
    }

    @GetMapping("/{id}")
    public ResponseEntity<BarberoDetalleDto> detalle(@PathVariable Integer id) {
        usuario u = usuarioService.obtenerPorId(id)
                .orElseThrow(() -> new RuntimeException("Barbero no encontrado"));

        return ResponseEntity.ok(toDetalle(u));
    }

    // ===== DEFINIR DISPONIBILIDAD DEL BARBERO =====
    @PostMapping("/me/disponibilidad")
    public ResponseEntity<Void> definirDisponibilidad(
            @AuthenticationPrincipal User principal,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fecha,
            @RequestParam @DateTimeFormat(pattern = "HH:mm") LocalTime horaInicio,
            @RequestParam @DateTimeFormat(pattern = "HH:mm") LocalTime horaFin,
            @RequestParam(defaultValue = "60") Integer duracionBloque) {

        usuario barbero = usuarioService.obtenerPorCorreo(principal.getUsername())
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        dispService.guardarDisponibilidad(barbero.getId(), fecha, horaInicio, horaFin, duracionBloque);
        return ResponseEntity.ok().build();
    }

    // ===== SLOTS DISPONIBLES PARA UN DÍA =====
    @GetMapping("/{barberoId}/slots")
    public ResponseEntity<List<String>> slotsDisponibles(
            @PathVariable Integer barberoId,
            @RequestParam
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fecha) {

        System.out.println(">>> slotsDisponibles barberoId=" + barberoId + " fecha=" + fecha);

       
        List<LocalTime> horas = dispService.obtenerSlotsDisponibles(barberoId, fecha, ESTADO_CANCELADO_ID);

       
        LocalDate hoy = LocalDate.now();
        if (fecha.isEqual(hoy)) {
            LocalTime ahora = LocalTime.now();
            horas = horas.stream()
                    .filter(h -> h.isAfter(ahora))
                    .collect(Collectors.toList());
        }

  
        List<String> slots = horas.stream()
                .map(LocalTime::toString)
                .collect(Collectors.toList());

        return ResponseEntity.ok(slots);
    }

    // ===== RESERVAS PENDIENTES DEL BARBERO =====
    @GetMapping("/me/reservas/pendientes")
    public List<servicioDto> reservasPendientes(@AuthenticationPrincipal User principal) {
        usuario barbero = usuarioService.obtenerPorCorreo(principal.getUsername())
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        var hoy = LocalDate.now();

        return servicioService.obtenerPorBarbero(barbero.getId()).stream()
            
                .filter(s -> !s.getFechaServicio().toLocalDate().isBefore(hoy))
                .map(servicioService::convertirADTO)
                .collect(Collectors.toList());
    }

    // ===== HISTÓRICO DE RESERVAS DEL BARBERO =====
    @GetMapping("/me/reservas/historico")
    public List<servicioDto> reservasHistoricas(@AuthenticationPrincipal User principal) {
        usuario barbero = usuarioService.obtenerPorCorreo(principal.getUsername())
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        var hoy = LocalDate.now();

        return servicioService.obtenerPorBarbero(barbero.getId()).stream()
              
                .filter(s -> s.getFechaServicio().toLocalDate().isBefore(hoy))
                .map(servicioService::convertirADTO)
                .collect(Collectors.toList());
    }

    // ===== MAPPERS =====
    private BarberoResumenDto toResumen(usuario u) {
        BarberoResumenDto dto = new BarberoResumenDto();
        dto.setId(u.getId());
        dto.setNombreCompleto(u.getNombre() + " " + u.getApellido());

        BigDecimal precio = u.getPrecioBarbero() != null ? u.getPrecioBarbero() : BigDecimal.ZERO;
        dto.setPrecio(precio);

        dto.setFotoUrl(u.getFotoUrl());
        return dto;
    }

    private BarberoDetalleDto toDetalle(usuario u) {
        BarberoDetalleDto dto = new BarberoDetalleDto();
        dto.setId(u.getId());
        dto.setNombreCompleto(u.getNombre() + " " + u.getApellido());

        BigDecimal precio = u.getPrecioBarbero() != null ? u.getPrecioBarbero() : BigDecimal.ZERO;
        dto.setPrecio(precio);

        dto.setFotoUrl(u.getFotoUrl());
        dto.setDescripcion(u.getDescripcion());
        return dto;
    }
}