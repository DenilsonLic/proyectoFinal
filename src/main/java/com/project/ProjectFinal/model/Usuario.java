package com.project.ProjectFinal.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

import java.util.Objects;

@Entity
@Table(name = "usuario")
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Debe ingresar su nombre")
    private String nombre_usuario;

    @NotBlank(message = "Debe ingresar su E-mail")
    @Email
    @Column(unique = true)
    private String email;

    @NotBlank(message = "Debe ingresar su contraseña")
    private String contrasena;

    @Enumerated(EnumType.STRING)
    private Rol rol = Rol.USUARIO;

    public enum Rol {
        ADMIN, USUARIO, COLABORADOR
    }

    public Usuario() {}

    public Usuario(Long id, String nombre_usuario, String email, String contrasena, Rol rol) {
        this.id = id;
        this.nombre_usuario = nombre_usuario;
        this.email = email;
        this.contrasena = contrasena;
        this.rol = rol;
    }

    public Usuario(String nombre_usuario, String email, String contrasena) {
        this.nombre_usuario = nombre_usuario;
        this.email = email;
        this.contrasena = contrasena;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNombre_usuario() { return nombre_usuario; }
    public void setNombre_usuario(String nombre_usuario) { this.nombre_usuario = nombre_usuario; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getContrasena() { return contrasena; }
    public void setContrasena(String contrasena) { this.contrasena = contrasena; }

    public Rol getRol() { return rol; }
    public void setRol(Rol rol) { this.rol = rol; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Usuario)) return false;
        Usuario usuario = (Usuario) o;
        return id != null && Objects.equals(id, usuario.id);
    }

    @Override
    public int hashCode() { return Objects.hash(id); }
}
