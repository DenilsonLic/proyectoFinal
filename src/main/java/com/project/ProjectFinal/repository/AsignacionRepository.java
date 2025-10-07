package com.project.ProjectFinal.repository;

import com.project.ProjectFinal.model.Asignacion;
import com.project.ProjectFinal.model.Tarea;
import com.project.ProjectFinal.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface AsignacionRepository extends JpaRepository<Asignacion, Long> {

    @Query("SELECT a FROM Asignacion a WHERE a.usuario.id = :idUsuario")
    List<Asignacion> findByUsuarioId(@Param("idUsuario") Long idUsuario);

    @Query("SELECT a FROM Asignacion a WHERE a.tarea.id = :idTarea")
    List<Asignacion> findByTareaId(@Param("idTarea") Long idTarea);

    @Query("SELECT CASE WHEN COUNT(a) > 0 THEN true ELSE false END FROM Asignacion a WHERE a.usuario = :usuario AND a.tarea = :tarea")
    boolean existsByUsuarioAndTarea(@Param("usuario") Usuario usuario, @Param("tarea") Tarea tarea);
}
