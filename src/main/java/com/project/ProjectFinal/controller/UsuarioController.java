package com.project.ProjectFinal.controller;

import com.project.ProjectFinal.dto.UsuarioDTO;
import com.project.ProjectFinal.service.UsuarioService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/Usuarios")
public class UsuarioController {

    private final UsuarioService usuarioService;
    public UsuarioController(UsuarioService usuarioService) { this.usuarioService = usuarioService; }

    @GetMapping
    public List<UsuarioDTO> getAll() { return usuarioService.findAll(); }

    @GetMapping("/{id}")
    public Optional<UsuarioDTO> getById(@PathVariable Long id) { return usuarioService.findById(id); }

    @PostMapping
    public UsuarioDTO create(@RequestBody UsuarioDTO dto) { return usuarioService.save(dto); }

    @PutMapping("/{id}")
    public Optional<UsuarioDTO> update(@PathVariable Long id, @RequestBody UsuarioDTO dto) {
        return usuarioService.update(id, dto);
    }

    @DeleteMapping("/{id}")
    public boolean delete(@PathVariable Long id) { return usuarioService.delete(id); }
}
