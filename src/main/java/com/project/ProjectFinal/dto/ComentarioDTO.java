package com.project.ProjectFinal.dto;

import java.time.LocalDateTime;

public class ComentarioDTO {
    private Long id_comentario;
    private String contenido;
    private LocalDateTime fecha;
    private Long id_usuario;
    private Long id_tarea;
    private Long id_proyecto;

    public Long getId_comentario() { return id_comentario; }
    public void setId_comentario(Long id_comentario) { this.id_comentario = id_comentario; }

    public String getContenido() { return contenido; }
    public void setContenido(String contenido) { this.contenido = contenido; }

    public LocalDateTime getFecha() { return fecha; }
    public void setFecha(LocalDateTime fecha) { this.fecha = fecha; }

    public Long getId_usuario() { return id_usuario; }
    public void setId_usuario(Long id_usuario) { this.id_usuario = id_usuario; }

    public Long getId_tarea() { return id_tarea; }
    public void setId_tarea(Long id_tarea) { this.id_tarea = id_tarea; }

    public Long getId_proyecto() { return id_proyecto; }
    public void setId_proyecto(Long id_proyecto) { this.id_proyecto = id_proyecto; }
}
