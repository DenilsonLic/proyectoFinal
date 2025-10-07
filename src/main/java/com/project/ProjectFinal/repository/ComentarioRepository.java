package com.project.ProjectFinal.repository;

import com.project.ProjectFinal.model.Comentario;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ComentarioRepository extends JpaRepository<Comentario, Long> {
    List<Comentario> findByUsuario_id(Long id);
    List<Comentario> findByTarea_id(Long id);
    List<Comentario> findByProyecto_id(Long id);
}
