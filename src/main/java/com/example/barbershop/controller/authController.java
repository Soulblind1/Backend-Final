package com.example.barbershop.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import com.example.barbershop.dto.authRequest;
import com.example.barbershop.dto.authResponse;
import com.example.barbershop.entities.usuario;
import com.example.barbershop.security.jwtUtils;
import com.example.barbershop.service.usuarioService;

@RestController
@RequestMapping("/auth")
@CrossOrigin(origins = "*") 
public class authController {

    @Autowired
    private AuthenticationManager authenticationManager;
    
    @Autowired
    private jwtUtils jwtUtil;
    
    @Autowired
    private usuarioService usuarioService;
            
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody authRequest authRequest) {
        try {
            authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(authRequest.getCorreo(), authRequest.getPassword())
            );
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Credenciales inválidas");
        }
        
        final UserDetails userDetails = usuarioService.loadUserByUsername(authRequest.getCorreo());
        final String jwt = jwtUtil.generateToken(userDetails);
        
        usuario usuario = usuarioService.obtenerPorCorreo(authRequest.getCorreo())
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
        
        String nombreCompleto = usuario.getNombre() + " " + usuario.getApellido();
        String tipoUsuario = usuario.getTipoUsuario() != null ? 
                           usuario.getTipoUsuario().getTipoUsuario() : "CLIENTE";
        
        return ResponseEntity.ok(new authResponse(jwt, usuario.getCorreo(), 
                nombreCompleto, tipoUsuario, usuario.getId())); 
    }
    
    @PostMapping("/registro")
    public ResponseEntity<?> registrarUsuario(@RequestBody usuario usuario) {
        if (usuarioService.existePorCorreo(usuario.getCorreo())) {
            return ResponseEntity.badRequest().body("El correo ya está registrado");
        }
        
        usuario usuarioRegistrado = usuarioService.registrarUsuario(usuario);
        return ResponseEntity.ok(usuarioRegistrado);
    }
}
