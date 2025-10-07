package com.project.ProjectFinal.controller;

import com.project.ProjectFinal.dto.AsignacionDTO;
import com.project.ProjectFinal.service.AsignacionService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/asignaciones")
public class AsignacionController {

    private final AsignacionService asignacionService;
    public AsignacionController(AsignacionService asignacionService) { this.asignacionService = asignacionService; }

    @GetMapping
    public List<AsignacionDTO> getAll() { return asignacionService.findAll(); }

    @GetMapping("/{id}")
    public Optional<AsignacionDTO> getById(@PathVariable Long id) { return asignacionService.findById(id); }

    @PostMapping
    public Optional<AsignacionDTO> create(@RequestBody AsignacionDTO dto) { return asignacionService.save(dto); }

    @PutMapping("/{id}")
    public Optional<AsignacionDTO> update(@PathVariable Long id, @RequestBody AsignacionDTO dto) {
        return asignacionService.update(id, dto);
    }

    @DeleteMapping("/{id}")
    public boolean delete(@PathVariable Long id) { return asignacionService.delete(id); }
}
