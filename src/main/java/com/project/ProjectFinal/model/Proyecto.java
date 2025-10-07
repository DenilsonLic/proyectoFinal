package com.project.ProjectFinal.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;

import java.time.LocalDateTime;
import java.util.Objects;

@Entity
@Table(name = "Proyecto")
public class Proyecto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Ingrese el nombre del proyecto")
    private String nombre_proyecto;

    private String descripcion;
    private LocalDateTime fecha_inicio;
    private LocalDateTime fecha_fin;

    @Enumerated(EnumType.STRING)
    private Estado estado;

    public enum Estado { ACTIVO, COMPLETADO, PENDIENTE, PROXIMO }

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_creador", nullable = false)
    private Usuario creador;

    public Proyecto() {}

    public Proyecto(Long id, String nombre_proyecto, String descripcion, LocalDateTime fecha_inicio, LocalDateTime fecha_fin, Estado estado, Usuario creador) {
        this.id = id;
        this.nombre_proyecto = nombre_proyecto;
        this.descripcion = descripcion;
        this.fecha_inicio = fecha_inicio;
        this.fecha_fin = fecha_fin;
        this.estado = estado;
        this.creador = creador;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNombre_proyecto() { return nombre_proyecto; }
    public void setNombre_proyecto(String nombre_proyecto) { this.nombre_proyecto = nombre_proyecto; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    public LocalDateTime getFecha_inicio() { return fecha_inicio; }
    public void setFecha_inicio(LocalDateTime fecha_inicio) { this.fecha_inicio = fecha_inicio; }

    public LocalDateTime getFecha_fin() { return fecha_fin; }
    public void setFecha_fin(LocalDateTime fecha_fin) { this.fecha_fin = fecha_fin; }

    public Estado getEstado() { return estado; }
    public void setEstado(Estado estado) { this.estado = estado; }

    public Usuario getCreador() { return creador; }
    public void setCreador(Usuario creador) { this.creador = creador; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Proyecto)) return false;
        Proyecto proyecto = (Proyecto) o;
        return id != null && Objects.equals(id, proyecto.id);
    }

    @Override
    public int hashCode() { return Objects.hash(id); }
}
