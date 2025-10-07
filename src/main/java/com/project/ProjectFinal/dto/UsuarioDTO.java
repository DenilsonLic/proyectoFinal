package com.project.ProjectFinal.dto;

import com.project.ProjectFinal.model.Usuario;
import com.project.ProjectFinal.model.Usuario.Rol;

public class UsuarioDTO {
    private Long id;
    private String nombre_usuario;
    private String email;
    private String contrasena;
    private Rol rol;


    public UsuarioDTO() {}

    public UsuarioDTO(Long id, String nombre_usuario, String email,String contrasena ,Rol rol) {
        this.id = id;
        this.nombre_usuario = nombre_usuario;
        this.email = email;
        this.contrasena = contrasena;
        this.rol = rol;
    }

    // Getters y Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNombre_usuario() { return nombre_usuario; }
    public void setNombre_usuario(String nombre_usuario) { this.nombre_usuario = nombre_usuario; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getContrasena() {
        return contrasena;
    }

    public void setContrasena(String contrasena) {
        this.contrasena = contrasena;
    }

    public Rol getRol() { return rol; }
    public void setRol(Rol rol) { this.rol = rol; }

    // Métodos de mapeo entre DTO y entidad
    public static UsuarioDTO fromEntity(Usuario usuario) {
        return new UsuarioDTO(
                usuario.getId(),
                usuario.getNombre_usuario(),
                usuario.getEmail(),
                usuario.getContrasena(),
                usuario.getRol()
        );
    }

    public static Usuario toEntity(UsuarioDTO dto) {
        Usuario usuario = new Usuario();
        usuario.setId(dto.getId());
        usuario.setNombre_usuario(dto.getNombre_usuario());
        usuario.setEmail(dto.getEmail());
        usuario.setContrasena(dto.getContrasena());
        usuario.setRol(dto.getRol());
        return usuario;
    }
}
