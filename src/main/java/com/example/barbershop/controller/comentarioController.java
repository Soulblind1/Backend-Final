package com.example.barbershop.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.barbershop.entities.comentario;
import com.example.barbershop.service.comentarioService;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/comentarios")
@CrossOrigin(origins = "*")
public class comentarioController {

    @Autowired
    private comentarioService comentarioService;
    
    @GetMapping
    public List<comentario> obtenerTodos() {
        return comentarioService.obtenerTodos();
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<comentario> obtenerPorId(@PathVariable Integer id) {
        Optional<comentario> comentario = comentarioService.obtenerPorId(id);
        return comentario.map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }
    
    @PostMapping
    public comentario crearComentario(@RequestBody comentario comentario) {
        return comentarioService.guardar(comentario);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<comentario> actualizarComentario(@PathVariable Integer id, @RequestBody comentario comentario) {
        if (!comentarioService.obtenerPorId(id).isPresent()) {
            return ResponseEntity.notFound().build();
        }
        comentario.setId(id);
        return ResponseEntity.ok(comentarioService.guardar(comentario));
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarComentario(@PathVariable Integer id) {
        comentarioService.eliminar(id);
        return ResponseEntity.ok().build();
    }
    
    @GetMapping("/usuario/{usuarioId}")
    public List<comentario> obtenerPorUsuario(@PathVariable Integer usuarioId) {
        return comentarioService.obtenerPorUsuario(usuarioId);
    }
}
