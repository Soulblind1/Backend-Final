package com.example.barbershop.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.barbershop.dto.comentarioDto;
import com.example.barbershop.entities.comentario;
import com.example.barbershop.repository.comentarioRepository;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@Transactional
public class comentarioService {

    @Autowired
    private comentarioRepository comentarioRepository;
    
    public List<comentario> obtenerTodos() {
        return comentarioRepository.findAll();
    }
    
    public Optional<comentario> obtenerPorId(Integer id) {
        return comentarioRepository.findById(id);
    }
    
    public comentario guardar(comentario comentario) {
        return comentarioRepository.save(comentario);
    }
    
    public void eliminar(Integer id) {
        comentarioRepository.deleteById(id);
    }
    
    public List<comentario> obtenerPorUsuario(Integer usuarioId) {
        return comentarioRepository.findByUsuarioAltaId(usuarioId);
    }
    
    public List<comentario> obtenerPorTipoComentario(Integer tipoComentarioId) {
        return comentarioRepository.findByTipoComentarioId(tipoComentarioId);
    }
    
    public List<comentario> obtenerComentariosConAltaCalificacion(Double minCalificacion) {
        return comentarioRepository.findByCalificacionGreaterThanEqual(minCalificacion);
    }
    
    public Double obtenerCalificacionPromedioPorUsuario(Integer usuarioId) {
        return comentarioRepository.findAverageCalificacionByUsuario(usuarioId);
    }
    
    public List<comentarioDto> obtenerTodosDTO() {
        return comentarioRepository.findAll().stream()
                .map(this::convertirADTO)
                .collect(Collectors.toList());
    }
    
    private comentarioDto convertirADTO(comentario comentario) {
        comentarioDto dto = new comentarioDto();
        dto.setId(comentario.getId());
        dto.setComentario(comentario.getComentario());
        dto.setCalificacion(comentario.getCalificacion());
        dto.setFechaAlta(comentario.getFechaAlta());
        dto.setFechaActualiza(comentario.getFechaActualiza());
        dto.setActivo(comentario.getActivo());
        
        if (comentario.getUsuarioAlta() != null) {
            dto.setUsuarioAltaId(comentario.getUsuarioAlta().getId());
            dto.setUsuarioAltaNombre(comentario.getUsuarioAlta().getNombre() + " " + 
                                   comentario.getUsuarioAlta().getApellido());
        }
        
        if (comentario.getUsuarioActualiza() != null) {
            dto.setUsuarioActualizaId(comentario.getUsuarioActualiza().getId());
            dto.setUsuarioActualizaNombre(comentario.getUsuarioActualiza().getNombre() + " " + 
                                        comentario.getUsuarioActualiza().getApellido());
        }
        
        if (comentario.getTipoComentario() != null) {
            dto.setTipoComentarioId(comentario.getTipoComentario().getId());
            dto.setTipoComentario(comentario.getTipoComentario().getTipoComentario());
        }
        
        return dto;
    }
}
