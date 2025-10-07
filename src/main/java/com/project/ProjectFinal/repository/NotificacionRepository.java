package com.project.ProjectFinal.repository;

import com.project.ProjectFinal.model.Notificacion;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface NotificacionRepository extends JpaRepository<Notificacion, Long> {
    List<Notificacion> findByDestinoUsuario_id(Long id);
}
