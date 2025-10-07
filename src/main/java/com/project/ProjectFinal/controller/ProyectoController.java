package com.project.ProjectFinal.controller;

import com.project.ProjectFinal.dto.ProyectoDTO;
import com.project.ProjectFinal.service.ProyectoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/proyectos")
public class ProyectoController {

    private final ProyectoService proyectoService;
    public ProyectoController(ProyectoService proyectoService) { this.proyectoService = proyectoService; }

    @GetMapping
    public List<ProyectoDTO> getAll() { return proyectoService.findAll(); }

    @GetMapping("/{id}")
    public Optional<ProyectoDTO> getById(@PathVariable Long id) { return proyectoService.findById(id); }

    @PostMapping
    public Optional<ProyectoDTO> create(@RequestBody ProyectoDTO dto) { return proyectoService.save(dto); }

    @PutMapping("/{id}")
    public Optional<ProyectoDTO> update(@PathVariable Long id, @RequestBody ProyectoDTO dto) {
        return proyectoService.update(id, dto);
    }

    @DeleteMapping("/{id}")
    public boolean delete(@PathVariable Long id) { return proyectoService.delete(id); }
}
