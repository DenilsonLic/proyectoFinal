package com.project.ProjectFinal.repository;

import com.project.ProjectFinal.model.Proyecto;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProyectoRepository extends JpaRepository<Proyecto, Long> {
    List<Proyecto> findByCreador_id(Long id);
}
