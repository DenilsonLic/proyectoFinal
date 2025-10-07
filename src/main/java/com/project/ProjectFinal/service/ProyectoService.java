package com.project.ProjectFinal.service;

import com.project.ProjectFinal.dto.ProyectoDTO;
import com.project.ProjectFinal.model.Proyecto;
import com.project.ProjectFinal.model.Usuario;
import com.project.ProjectFinal.repository.ProyectoRepository;
import com.project.ProjectFinal.repository.UsuarioRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class ProyectoService {

    private final ProyectoRepository proyectoRepository;
    private final UsuarioRepository usuarioRepository;

    public ProyectoService(ProyectoRepository proyectoRepository, UsuarioRepository usuarioRepository) {
        this.proyectoRepository = proyectoRepository;
        this.usuarioRepository = usuarioRepository;
    }

    public List<ProyectoDTO> findAll() {
        return proyectoRepository.findAll()
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public Optional<ProyectoDTO> findById(Long id) {
        return proyectoRepository.findById(id).map(this::convertToDTO);
    }

    public Optional<ProyectoDTO> save(ProyectoDTO dto) {
        Optional<Usuario> creadorOpt = usuarioRepository.findById(dto.getId_creador());
        if (creadorOpt.isEmpty()) return Optional.empty();

        Proyecto proyecto = new Proyecto();
        proyecto.setNombre_proyecto(dto.getNombre_proyecto());
        proyecto.setDescripcion(dto.getDescripcion());
        proyecto.setFecha_inicio(dto.getFecha_inicio() != null ? dto.getFecha_inicio() : LocalDateTime.now());
        proyecto.setFecha_fin(dto.getFecha_fin());
        proyecto.setEstado(dto.getEstado() != null ? Proyecto.Estado.valueOf(dto.getEstado()) : Proyecto.Estado.PENDIENTE);
        proyecto.setCreador(creadorOpt.get());

        Proyecto saved = proyectoRepository.save(proyecto);
        return Optional.of(convertToDTO(saved));
    }

    public Optional<ProyectoDTO> update(Long id, ProyectoDTO dto) {
        Optional<Usuario> creadorOpt = usuarioRepository.findById(dto.getId_creador());
        if (creadorOpt.isEmpty()) return Optional.empty();

        return proyectoRepository.findById(id).map(proyecto -> {
            proyecto.setNombre_proyecto(dto.getNombre_proyecto());
            proyecto.setDescripcion(dto.getDescripcion());
            proyecto.setFecha_inicio(dto.getFecha_inicio());
            proyecto.setFecha_fin(dto.getFecha_fin());
            proyecto.setEstado(dto.getEstado() != null ? Proyecto.Estado.valueOf(dto.getEstado()) : proyecto.getEstado());
            proyecto.setCreador(creadorOpt.get());

            Proyecto updated = proyectoRepository.save(proyecto);
            return convertToDTO(updated);
        });
    }

    public boolean delete(Long id) {
        if (proyectoRepository.existsById(id)) {
            proyectoRepository.deleteById(id);
            return true;
        }
        return false;
    }

    private ProyectoDTO convertToDTO(Proyecto proyecto) {
        ProyectoDTO dto = new ProyectoDTO();
        dto.setId_proyecto(proyecto.getId());                 // Cambiado a getId()
        dto.setNombre_proyecto(proyecto.getNombre_proyecto());
        dto.setDescripcion(proyecto.getDescripcion());
        dto.setFecha_inicio(proyecto.getFecha_inicio());
        dto.setFecha_fin(proyecto.getFecha_fin());
        dto.setEstado(proyecto.getEstado() != null ? proyecto.getEstado().name() : null);
        if (proyecto.getCreador() != null) {
            dto.setId_creador(proyecto.getCreador().getId()); // Cambiado a getId()
        }
        return dto;
    }
}
