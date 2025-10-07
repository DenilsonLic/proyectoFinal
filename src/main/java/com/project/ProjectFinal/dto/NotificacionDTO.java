package com.project.ProjectFinal.dto;

import java.time.LocalDateTime;

public class NotificacionDTO {
    private Long id_notificacion;
    private String mensaje;
    private LocalDateTime fecha;
    private String tipo;
    private String estado;
    private Long id_destino_usuario;
    private Long id_origen_tarea;
    private Long id_origen_proyecto;

    public Long getId_notificacion() { return id_notificacion; }
    public void setId_notificacion(Long id_notificacion) { this.id_notificacion = id_notificacion; }

    public String getMensaje() { return mensaje; }
    public void setMensaje(String mensaje) { this.mensaje = mensaje; }

    public LocalDateTime getFecha() { return fecha; }
    public void setFecha(LocalDateTime fecha) { this.fecha = fecha; }

    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }

    public Long getId_destino_usuario() { return id_destino_usuario; }
    public void setId_destino_usuario(Long id_destino_usuario) { this.id_destino_usuario = id_destino_usuario; }

    public Long getId_origen_tarea() { return id_origen_tarea; }
    public void setId_origen_tarea(Long id_origen_tarea) { this.id_origen_tarea = id_origen_tarea; }

    public Long getId_origen_proyecto() { return id_origen_proyecto; }
    public void setId_origen_proyecto(Long id_origen_proyecto) { this.id_origen_proyecto = id_origen_proyecto; }
}
