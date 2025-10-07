package com.project.ProjectFinal.service;

import com.project.ProjectFinal.dto.ComentarioDTO;
import com.project.ProjectFinal.model.Comentario;
import com.project.ProjectFinal.model.Proyecto;
import com.project.ProjectFinal.model.Tarea;
import com.project.ProjectFinal.model.Usuario;
import com.project.ProjectFinal.repository.ComentarioRepository;
import com.project.ProjectFinal.repository.ProyectoRepository;
import com.project.ProjectFinal.repository.TareaRepository;
import com.project.ProjectFinal.repository.UsuarioRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class ComentarioService {

    private final ComentarioRepository comentarioRepository;
    private final UsuarioRepository usuarioRepository;
    private final TareaRepository tareaRepository;
    private final ProyectoRepository proyectoRepository;

    public ComentarioService(ComentarioRepository comentarioRepository,
                             UsuarioRepository usuarioRepository,
                             TareaRepository tareaRepository,
                             ProyectoRepository proyectoRepository) {
        this.comentarioRepository = comentarioRepository;
        this.usuarioRepository = usuarioRepository;
        this.tareaRepository = tareaRepository;
        this.proyectoRepository = proyectoRepository;
    }

    public List<ComentarioDTO> findAll() {
        return comentarioRepository.findAll()
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public Optional<ComentarioDTO> findById(Long id) {
        return comentarioRepository.findById(id).map(this::convertToDTO);
    }

    public Optional<ComentarioDTO> save(ComentarioDTO dto) {
        Optional<Usuario> usuarioOpt = usuarioRepository.findById(dto.getId_usuario());
        if (usuarioOpt.isEmpty()) return Optional.empty();

        Tarea tarea = null;
        if (dto.getId_tarea() != null) {
            tarea = tareaRepository.findById(dto.getId_tarea()).orElse(null);
        }

        Proyecto proyecto = null;
        if (dto.getId_proyecto() != null) {
            proyecto = proyectoRepository.findById(dto.getId_proyecto()).orElse(null);
        }

        Comentario comentario = new Comentario();
        comentario.setContenido(dto.getContenido());
        comentario.setFecha(LocalDateTime.now());
        comentario.setUsuario(usuarioOpt.get());
        comentario.setTarea(tarea);
        comentario.setProyecto(proyecto);

        Comentario saved = comentarioRepository.save(comentario);
        return Optional.of(convertToDTO(saved));
    }

    public Optional<ComentarioDTO> update(Long id, ComentarioDTO dto) {
        return comentarioRepository.findById(id).map(comentario -> {
            comentario.setContenido(dto.getContenido());

            if (dto.getId_tarea() != null) {
                comentario.setTarea(tareaRepository.findById(dto.getId_tarea()).orElse(null));
            } else {
                comentario.setTarea(null);
            }

            if (dto.getId_proyecto() != null) {
                comentario.setProyecto(proyectoRepository.findById(dto.getId_proyecto()).orElse(null));
            } else {
                comentario.setProyecto(null);
            }

            Comentario updated = comentarioRepository.save(comentario);
            return convertToDTO(updated);
        });
    }

    public boolean delete(Long id) {
        if (comentarioRepository.existsById(id)) {
            comentarioRepository.deleteById(id);
            return true;
        }
        return false;
    }

    private ComentarioDTO convertToDTO(Comentario comentario) {
        ComentarioDTO dto = new ComentarioDTO();
        dto.setId_comentario(comentario.getId());          // Cambiado a getId()
        dto.setContenido(comentario.getContenido());
        dto.setFecha(comentario.getFecha());
        dto.setId_usuario(comentario.getUsuario().getId()); // Cambiado a getId()

        if (comentario.getTarea() != null) {
            dto.setId_tarea(comentario.getTarea().getId());  // Cambiado a getId()
        }

        if (comentario.getProyecto() != null) {
            dto.setId_proyecto(comentario.getProyecto().getId()); // Cambiado a getId()
        }

        return dto;
    }
}
