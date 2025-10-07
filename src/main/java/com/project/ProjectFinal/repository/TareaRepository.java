package com.project.ProjectFinal.repository;

import com.project.ProjectFinal.model.Tarea;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TareaRepository extends JpaRepository<Tarea, Long> {
    List<Tarea> findByProyecto_id(Long id);
    List<Tarea> findByCreador_id(Long id);
}
