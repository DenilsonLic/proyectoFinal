package com.project.ProjectFinal.service;

import com.project.ProjectFinal.dto.UsuarioDTO;
import com.project.ProjectFinal.model.Usuario;
import com.project.ProjectFinal.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    // Inyección de dependencias por constructor (mejor que @Autowired en campos)
    @Autowired
    public UsuarioService(UsuarioRepository usuarioRepository, PasswordEncoder passwordEncoder) {
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
    }


    // Obtener todos los usuarios
    public List<UsuarioDTO> findAll() {
        return usuarioRepository.findAll()
                .stream()
                .map(UsuarioDTO::fromEntity)
                .collect(Collectors.toList());
    }

    // Obtener usuario por ID
    public Optional<UsuarioDTO> findById(Long id) {
        return usuarioRepository.findById(id)
                .map(UsuarioDTO::fromEntity);
    }

    // =================================================================================
    // MÉTODOS CORREGIDOS CON ENCRIPTACIÓN
    // =================================================================================

    // Guardar nuevo usuario (Creación)
    public UsuarioDTO save(UsuarioDTO dto) {

        // 1. Validar que la contraseña exista para un nuevo registro
        if (dto.getContrasena() == null || dto.getContrasena().isEmpty()) {
            throw new IllegalArgumentException("La contraseña es obligatoria para un nuevo usuario.");
        }

        // 2. Convertir DTO a Entidad
        Usuario usuario = UsuarioDTO.toEntity(dto);

        // 3. CODIFICAR LA CONTRASEÑA antes de guardar (PASO CLAVE)
        String encodedPassword = passwordEncoder.encode(dto.getContrasena());
        usuario.setContrasena(encodedPassword); // Asegúrate que 'setPassword' sea el método correcto

        // 4. Guardar la entidad con la contraseña codificada
        Usuario saved = usuarioRepository.save(usuario);
        return UsuarioDTO.fromEntity(saved);
    }

    // Actualizar usuario
    public Optional<UsuarioDTO> update(Long id, UsuarioDTO dto) {
        return usuarioRepository.findById(id)
                .map(usuario -> {
                    // Actualización de campos normales
                    usuario.setNombre_usuario(dto.getNombre_usuario());
                    usuario.setEmail(dto.getEmail());

                    // Actualización de la Contraseña: SOLO si se proporciona una nueva
                    if (dto.getContrasena() != null && !dto.getContrasena().isEmpty()) {
                        usuario.setContrasena(passwordEncoder.encode(dto.getContrasena()));
                    }

                    // Actualización segura del rol
                    if (dto.getRol() != null) {
                        try {
                            usuario.setRol(dto.getRol());
                        } catch (IllegalArgumentException e) {
                            usuario.setRol(Usuario.Rol.USUARIO); // Valor por defecto
                        }
                    }

                    Usuario updated = usuarioRepository.save(usuario);
                    return UsuarioDTO.fromEntity(updated);
                });
    }

    // =================================================================================
    // OTROS MÉTODOS
    // =================================================================================

    // Eliminar usuario
    public boolean delete(Long id) {
        if (usuarioRepository.existsById(id)) {
            usuarioRepository.deleteById(id);
            return true;
        }
        return false;
    }

    // Buscar por email
    public Optional<UsuarioDTO> findByEmail(String email) {
        return usuarioRepository.findByEmail(email)
                .map(UsuarioDTO::fromEntity);
    }

    // Validar existencia de email
    public boolean existsByEmail(String email) {
        return usuarioRepository.existsByEmail (email);
    }
}