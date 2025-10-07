package com.project.ProjectFinal.service;

import com.project.ProjectFinal.dto.NotificacionDTO;
import com.project.ProjectFinal.model.Notificacion;
import com.project.ProjectFinal.model.Usuario;
import com.project.ProjectFinal.repository.NotificacionRepository;
import com.project.ProjectFinal.repository.ProyectoRepository;
import com.project.ProjectFinal.repository.TareaRepository;
import com.project.ProjectFinal.repository.UsuarioRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class NotificacionService {

    private final NotificacionRepository notificacionRepository;
    private final UsuarioRepository usuarioRepository;
    private final TareaRepository tareaRepository;
    private final ProyectoRepository proyectoRepository;

    public NotificacionService(NotificacionRepository notificacionRepository,
                               UsuarioRepository usuarioRepository,
                               TareaRepository tareaRepository,
                               ProyectoRepository proyectoRepository) {
        this.notificacionRepository = notificacionRepository;
        this.usuarioRepository = usuarioRepository;
        this.tareaRepository = tareaRepository;
        this.proyectoRepository = proyectoRepository;
    }

    public List<NotificacionDTO> findAll() {
        return notificacionRepository.findAll()
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public Optional<NotificacionDTO> findById(Long id) {
        return notificacionRepository.findById(id)
                .map(this::convertToDTO);
    }

    public Optional<NotificacionDTO> save(NotificacionDTO dto) {
        Optional<Usuario> destinoOpt = usuarioRepository.findById(dto.getId_destino_usuario());
        if (destinoOpt.isEmpty()) return Optional.empty();

        Notificacion notificacion = new Notificacion();
        notificacion.setMensaje(dto.getMensaje());
        notificacion.setTipo(dto.getTipo() != null ?
                Enum.valueOf(Notificacion.Tipo.class, dto.getTipo()) :
                Notificacion.Tipo.GENERAL);
        notificacion.setEstado(dto.getEstado() != null ?
                Enum.valueOf(Notificacion.Estado.class, dto.getEstado()) :
                Notificacion.Estado.NO_LEIDA);
        notificacion.setDestinoUsuario(destinoOpt.get());

        if (dto.getId_origen_tarea() != null) {
            tareaRepository.findById(dto.getId_origen_tarea())
                    .ifPresent(notificacion::setOrigenTarea);
        }

        if (dto.getId_origen_proyecto() != null) {
            proyectoRepository.findById(dto.getId_origen_proyecto())
                    .ifPresent(notificacion::setOrigenProyecto);
        }

        Notificacion saved = notificacionRepository.save(notificacion);
        return Optional.of(convertToDTO(saved));
    }

    public Optional<NotificacionDTO> update(Long id, NotificacionDTO dto) {
        return notificacionRepository.findById(id).map(notif -> {
            notif.setMensaje(dto.getMensaje());

            if (dto.getTipo() != null) {
                notif.setTipo(Enum.valueOf(Notificacion.Tipo.class, dto.getTipo()));
            }
            if (dto.getEstado() != null) {
                notif.setEstado(Enum.valueOf(Notificacion.Estado.class, dto.getEstado()));
            }

            if (dto.getId_origen_tarea() != null) {
                tareaRepository.findById(dto.getId_origen_tarea())
                        .ifPresent(notif::setOrigenTarea);
            } else {
                notif.setOrigenTarea(null);
            }

            if (dto.getId_origen_proyecto() != null) {
                proyectoRepository.findById(dto.getId_origen_proyecto())
                        .ifPresent(notif::setOrigenProyecto);
            } else {
                notif.setOrigenProyecto(null);
            }

            Notificacion updated = notificacionRepository.save(notif);
            return convertToDTO(updated);
        });
    }

    public boolean delete(Long id) {
        if (notificacionRepository.existsById(id)) {
            notificacionRepository.deleteById(id);
            return true;
        }
        return false;
    }

    private NotificacionDTO convertToDTO(Notificacion n) {
        NotificacionDTO dto = new NotificacionDTO();
        dto.setId_notificacion(n.getId());                 // Cambiado a getId()
        dto.setMensaje(n.getMensaje());
        dto.setFecha(n.getFecha());
        dto.setTipo(n.getTipo().name());
        dto.setEstado(n.getEstado().name());
        dto.setId_destino_usuario(n.getDestinoUsuario().getId()); // Cambiado a getId()

        if (n.getOrigenTarea() != null) {
            dto.setId_origen_tarea(n.getOrigenTarea().getId());     // Cambiado a getId()
        }
        if (n.getOrigenProyecto() != null) {
            dto.setId_origen_proyecto(n.getOrigenProyecto().getId()); // Cambiado a getId()
        }

        return dto;
    }
}
