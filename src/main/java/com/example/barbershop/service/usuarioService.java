package com.example.barbershop.service;

import com.example.barbershop.dto.usuarioDto;
import com.example.barbershop.entities.usuario;
import com.example.barbershop.repository.usuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@Transactional
public class usuarioService implements UserDetailsService {

    @Autowired
    private usuarioRepository usuarioRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public UserDetails loadUserByUsername(String correo) throws UsernameNotFoundException {
        usuario usuario = usuarioRepository.findActivoByCorreo(correo)
                .orElseThrow(() ->
                        new UsernameNotFoundException("Usuario no encontrado o inactivo: " + correo));

      String rawRole = (usuario.getTipoUsuario() != null
                ? usuario.getTipoUsuario().getTipoUsuario()
                : "CLIENTE");
String role = rawRole.toUpperCase(); // "CLIENTE", "BARBERO", "ADMIN"

        return User.builder()
                .username(usuario.getCorreo())
                .password(usuario.getPassword())
                .authorities("ROLE_" + role)
                .build();
    }

    public usuario registrarUsuario(usuario usuario) {
        usuario.setPassword(passwordEncoder.encode(usuario.getPassword()));
        usuario.setActivo("S");
        return usuarioRepository.save(usuario);
    }

    public Optional<usuario> obtenerPorId(Integer id) {
        return usuarioRepository.findById(id);
    }

    public Optional<usuario> obtenerPorCorreo(String correo) {
        return usuarioRepository.findByCorreo(correo);
    }

    public Boolean existePorCorreo(String correo) {
        return usuarioRepository.existsByCorreo(correo);
    }

    public List<usuarioDto> obtenerTodos() {
        return usuarioRepository.findAll().stream()
                .map(this::convertirADTO)
                .collect(Collectors.toList());
    }

    public List<usuarioDto> obtenerActivos() {
        return usuarioRepository.findByActivo("S").stream()
                .map(this::convertirADTO)
                .collect(Collectors.toList());
    }

   
    public List<usuarioDto> obtenerPorTipoUsuario(Integer tipoUsuarioId) {
        return usuarioRepository.findByTipoUsuarioAndActivo(tipoUsuarioId).stream()
                .map(this::convertirADTO)
                .collect(Collectors.toList());
    }

 
    public List<usuario> obtenerEntidadesPorTipoUsuario(Integer tipoUsuarioId) {
        return usuarioRepository.findByTipoUsuarioAndActivo(tipoUsuarioId);
    }

    public usuario actualizarUsuario(Integer id, usuario usuarioActualizado) {
        return usuarioRepository.findById(id)
                .map(usuario -> {
                    usuario.setNombre(usuarioActualizado.getNombre());
                    usuario.setApellido(usuarioActualizado.getApellido());
                    usuario.setNumero(usuarioActualizado.getNumero());
                    usuario.setCorreo(usuarioActualizado.getCorreo());
                    if (usuarioActualizado.getPassword() != null &&
                            !usuarioActualizado.getPassword().isEmpty()) {
                        usuario.setPassword(passwordEncoder.encode(usuarioActualizado.getPassword()));
                    }
                    usuario.setTipoUsuario(usuarioActualizado.getTipoUsuario());
                    usuario.setActivo(usuarioActualizado.getActivo());
                    return usuarioRepository.save(usuario);
                })
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado con ID: " + id));
    }

    public void desactivarUsuario(Integer id) {
        usuarioRepository.findById(id).ifPresent(usuario -> {
            usuario.setActivo("N");
            usuarioRepository.save(usuario);
        });
    }

    public usuarioDto convertirADTO(usuario usuario) {
        return new usuarioDto(
                usuario.getId(),
                usuario.getNombre(),
                usuario.getApellido(),
                usuario.getNumero(),
                usuario.getCorreo(),
                usuario.getFechaAlta(),
                usuario.getFechaActualiza(),
                usuario.getActivo(),
                usuario.getTipoUsuario() != null ? usuario.getTipoUsuario().getId() : null,
                usuario.getTipoUsuario() != null ? usuario.getTipoUsuario().getTipoUsuario() : null
        );
    }
}