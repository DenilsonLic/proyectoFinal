package com.project.ProjectFinal.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;

import java.time.LocalDateTime;
import java.util.Objects;

@Entity
@Table(name = "Notificacion")
public class Notificacion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "El mensaje de la notificación no puede estar vacío")
    private String mensaje;

    private LocalDateTime fecha;

    @Enumerated(EnumType.STRING)
    private Tipo tipo = Tipo.GENERAL;

    public enum Tipo { RECORDATORIO, ASIGNACION, COMENTARIO, GENERAL }

    @Enumerated(EnumType.STRING)
    private Estado estado = Estado.NO_LEIDA;

    public enum Estado { LEIDA, NO_LEIDA }

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_destino_usuario", nullable = false)
    private Usuario destinoUsuario;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_origen_tarea")
    private Tarea origenTarea;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_origen_proyecto")
    private Proyecto origenProyecto;

    public Notificacion() {}

    public Notificacion(String mensaje, Usuario destinoUsuario, Tarea origenTarea, Proyecto origenProyecto) {
        this.mensaje = mensaje;
        this.destinoUsuario = destinoUsuario;
        this.origenTarea = origenTarea;
        this.origenProyecto = origenProyecto;
        this.fecha = LocalDateTime.now();
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getMensaje() { return mensaje; }
    public void setMensaje(String mensaje) { this.mensaje = mensaje; }

    public LocalDateTime getFecha() { return fecha; }
    public void setFecha(LocalDateTime fecha) { this.fecha = fecha; }

    public Tipo getTipo() { return tipo; }
    public void setTipo(Tipo tipo) { this.tipo = tipo; }

    public Estado getEstado() { return estado; }
    public void setEstado(Estado estado) { this.estado = estado; }

    public Usuario getDestinoUsuario() { return destinoUsuario; }
    public void setDestinoUsuario(Usuario destinoUsuario) { this.destinoUsuario = destinoUsuario; }

    public Tarea getOrigenTarea() { return origenTarea; }
    public void setOrigenTarea(Tarea origenTarea) { this.origenTarea = origenTarea; }

    public Proyecto getOrigenProyecto() { return origenProyecto; }
    public void setOrigenProyecto(Proyecto origenProyecto) { this.origenProyecto = origenProyecto; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Notificacion)) return false;
        Notificacion that = (Notificacion) o;
        return id != null && Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() { return Objects.hash(id); }
}
