package com.project.ProjectFinal.dto;

import java.time.LocalDateTime;

public class ProyectoDTO {
    private Long id_proyecto;
    private String nombre_proyecto;
    private String descripcion;
    private LocalDateTime fecha_inicio;
    private LocalDateTime fecha_fin;
    private String estado;
    private Long id_creador;

    public Long getId_proyecto() { return id_proyecto; }
    public void setId_proyecto(Long id_proyecto) { this.id_proyecto = id_proyecto; }

    public String getNombre_proyecto() { return nombre_proyecto; }
    public void setNombre_proyecto(String nombre_proyecto) { this.nombre_proyecto = nombre_proyecto; }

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
}
