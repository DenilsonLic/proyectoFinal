package com.project.ProjectFinal.dto;

import java.time.LocalDateTime;

public class TareaDTO {
    private Long id_tarea;
    private String nombre_tarea;
    private String descripcion;
    private LocalDateTime fecha_inicio;
    private LocalDateTime fecha_fin;
    private String estado;
    private Long id_creador;
    private Long id_proyecto;

    public Long getId_tarea() { return id_tarea; }
    public void setId_tarea(Long id_tarea) { this.id_tarea = id_tarea; }

    public String getNombre_tarea() { return nombre_tarea; }
    public void setNombre_tarea(String nombre_tarea) { this.nombre_tarea = nombre_tarea; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    public LocalDateTime getFecha_inicio() { return fecha_inicio; }
    public void setFecha_inicio(LocalDateTime fecha_inicio) { this.fecha_inicio = fecha_inicio; }

    public LocalDateTime getFecha_fin() { return fecha_fin; }
    public void setFecha_fin(LocalDateTime fecha_fin) { this.fecha_fin = fecha_fin; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }

    public Long getId_creador() { return id_creador; }
    public void setId_creador(Long id_creador) { this.id_creador = id_creador; }

    public Long getId_proyecto() { return id_proyecto; }
    public void setId_proyecto(Long id_proyecto) { this.id_proyecto = id_proyecto; }
}
