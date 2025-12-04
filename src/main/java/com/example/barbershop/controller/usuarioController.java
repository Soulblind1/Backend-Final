package com.example.barbershop.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.barbershop.dto.usuarioDto;
import com.example.barbershop.entities.usuario;
import com.example.barbershop.service.usuarioService;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/usuarios")
@CrossOrigin(origins = "*")
public class usuarioController {

    @Autowired
    private usuarioService usuarioService;
    
    @GetMapping
    public List<usuarioDto> obtenerTodos() {
        return usuarioService.obtenerTodos();
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<usuarioDto> obtenerPorId(@PathVariable Integer id) {
        Optional<usuario> usuario = usuarioService.obtenerPorId(id);
        if (usuario.isPresent()) {
            return ResponseEntity.ok(usuarioService.convertirADTO(usuario.get()));
        }
        return ResponseEntity.notFound().build();
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<usuario> actualizarUsuario(@PathVariable Integer id, @RequestBody usuario usuario) {
        try {
            usuario usuarioActualizado = usuarioService.actualizarUsuario(id, usuario);
            return ResponseEntity.ok(usuarioActualizado);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> desactivarUsuario(@PathVariable Integer id) {
        usuarioService.desactivarUsuario(id);
        return ResponseEntity.ok().build();
    }
}
