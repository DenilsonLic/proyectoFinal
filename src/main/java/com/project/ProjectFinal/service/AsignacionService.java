package com.project.ProjectFinal.service;

import com.project.ProjectFinal.dto.AsignacionDTO;
import com.project.ProjectFinal.model.Asignacion;
import com.project.ProjectFinal.model.Tarea;
import com.project.ProjectFinal.model.Usuario;
import com.project.ProjectFinal.repository.AsignacionRepository;
import com.project.ProjectFinal.repository.TareaRepository;
import com.project.ProjectFinal.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class AsignacionService {

    @Autowired
    private AsignacionRepository asignacionRepository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private TareaRepository tareaRepository;

    // Obtener todas las asignaciones
    public List<AsignacionDTO> findAll() {
        return asignacionRepository.findAll()
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    // Obtener asignación por ID
    public Optional<AsignacionDTO> findById(Long id) {
        return asignacionRepository.findById(id).map(this::convertToDTO);
    }

    // Guardar una nueva asignación
    public Optional<AsignacionDTO> save(AsignacionDTO dto) {
        Optional<Usuario> usuarioOpt = usuarioRepository.findById(dto.getId_usuario());
        Optional<Tarea> tareaOpt = tareaRepository.findById(dto.getId_tarea());

        if (usuarioOpt.isEmpty() || tareaOpt.isEmpty()) return Optional.empty();

        boolean exists = asignacionRepository.existsByUsuarioAndTarea(usuarioOpt.get(), tareaOpt.get());
        if (exists) return Optional.empty();

        Asignacion asignacion = new Asignacion();
        asignacion.setUsuario(usuarioOpt.get());
        asignacion.setTarea(tareaOpt.get());

        Asignacion saved = asignacionRepository.save(asignacion);
        return Optional.of(convertToDTO(saved));
    }

    // Actualizar asignación existente
    public Optional<AsignacionDTO> update(Long id, AsignacionDTO dto) {
        Optional<Usuario> usuarioOpt = usuarioRepository.findById(dto.getId_usuario());
        Optional<Tarea> tareaOpt = tareaRepository.findById(dto.getId_tarea());

        if (usuarioOpt.isEmpty() || tareaOpt.isEmpty()) return Optional.empty();

        return asignacionRepository.findById(id).map(asignacion -> {
            asignacion.setUsuario(usuarioOpt.get());
            asignacion.setTarea(tareaOpt.get());
            return convertToDTO(asignacionRepository.save(asignacion));
        });
    }

    // Eliminar asignación
    public boolean delete(Long id) {
        if (!asignacionRepository.existsById(id)) return false;
        asignacionRepository.deleteById(id);
        return true;
    }

    // Conversión de entidad a DTO
    private AsignacionDTO convertToDTO(Asignacion asignacion) {
        AsignacionDTO dto = new AsignacionDTO();
        dto.setId_asignacion(asignacion.getId());        // Cambiado a getId()
        dto.setId_usuario(asignacion.getUsuario().getId()); // Cambiado a getId()
        dto.setId_tarea(asignacion.getTarea().getId());     // Cambiado a getId()
        return dto;
    }
}
