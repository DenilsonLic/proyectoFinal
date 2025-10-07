package com.project.ProjectFinal.service;

import com.project.ProjectFinal.dto.TareaDTO;
import com.project.ProjectFinal.model.Proyecto;
import com.project.ProjectFinal.model.Tarea;
import com.project.ProjectFinal.model.Usuario;
import com.project.ProjectFinal.repository.ProyectoRepository;
import com.project.ProjectFinal.repository.TareaRepository;
import com.project.ProjectFinal.repository.UsuarioRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class TareaService {

    private final TareaRepository tareaRepository;
    private final UsuarioRepository usuarioRepository;
    private final ProyectoRepository proyectoRepository;

    public TareaService(TareaRepository tareaRepository, UsuarioRepository usuarioRepository, ProyectoRepository proyectoRepository) {
        this.tareaRepository = tareaRepository;
        this.usuarioRepository = usuarioRepository;
        this.proyectoRepository = proyectoRepository;
    }

    public List<TareaDTO> findAll() {
        return tareaRepository.findAll()
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public Optional<TareaDTO> findById(Long id) {
        return tareaRepository.findById(id).map(this::convertToDTO);
    }

    public Optional<TareaDTO> save(TareaDTO dto) {
        Optional<Usuario> creadorOpt = usuarioRepository.findById(dto.getId_creador());
        Optional<Proyecto> proyectoOpt = proyectoRepository.findById(dto.getId_proyecto());

        if (creadorOpt.isEmpty() || proyectoOpt.isEmpty()) return Optional.empty();

        Tarea tarea = new Tarea();
        tarea.setNombre_tarea(dto.getNombre_tarea());
        tarea.setDescripcion(dto.getDescripcion());
        tarea.setFecha_inicio(dto.getFecha_inicio() != null ? dto.getFecha_inicio() : LocalDateTime.now());
        tarea.setFecha_fin(dto.getFecha_fin());
        tarea.setEstado(dto.getEstado() != null ? Tarea.Estado.valueOf(dto.getEstado()) : Tarea.Estado.PENDIENTE);
        tarea.setCreador(creadorOpt.get());
        tarea.setProyecto(proyectoOpt.get());

        Tarea saved = tareaRepository.save(tarea);
        return Optional.of(convertToDTO(saved));
    }

    public Optional<TareaDTO> update(Long id, TareaDTO dto) {
        Optional<Usuario> creadorOpt = usuarioRepository.findById(dto.getId_creador());
        Optional<Proyecto> proyectoOpt = proyectoRepository.findById(dto.getId_proyecto());

        if (creadorOpt.isEmpty() || proyectoOpt.isEmpty()) return Optional.empty();

        return tareaRepository.findById(id).map(tarea -> {
            tarea.setNombre_tarea(dto.getNombre_tarea());
            tarea.setDescripcion(dto.getDescripcion());
            tarea.setFecha_inicio(dto.getFecha_inicio());
            tarea.setFecha_fin(dto.getFecha_fin());
            tarea.setEstado(dto.getEstado() != null ? Tarea.Estado.valueOf(dto.getEstado()) : tarea.getEstado());
            tarea.setCreador(creadorOpt.get());
            tarea.setProyecto(proyectoOpt.get());

            Tarea updated = tareaRepository.save(tarea);
            return convertToDTO(updated);
        });
    }

    public boolean delete(Long id) {
        if (tareaRepository.existsById(id)) {
            tareaRepository.deleteById(id);
            return true;
        }
        return false;
    }

    private TareaDTO convertToDTO(Tarea tarea) {
        TareaDTO dto = new TareaDTO();
        dto.setId_tarea(tarea.getId());                 // Cambiado a getId()
        dto.setNombre_tarea(tarea.getNombre_tarea());
        dto.setDescripcion(tarea.getDescripcion());
        dto.setFecha_inicio(tarea.getFecha_inicio());
        dto.setFecha_fin(tarea.getFecha_fin());
        dto.setEstado(tarea.getEstado() != null ? tarea.getEstado().name() : null);

        if (tarea.getCreador() != null) {
            dto.setId_creador(tarea.getCreador().getId()); // Cambiado a getId()
        }
        if (tarea.getProyecto() != null) {
            dto.setId_proyecto(tarea.getProyecto().getId()); // Cambiado a getId()
        }
        return dto;
    }
}
