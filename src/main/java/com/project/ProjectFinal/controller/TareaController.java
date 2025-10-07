package com.project.ProjectFinal.controller;

import com.project.ProjectFinal.dto.TareaDTO;
import com.project.ProjectFinal.service.TareaService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/tareas")
public class TareaController {

    private final TareaService tareaService;
    public TareaController(TareaService tareaService) { this.tareaService = tareaService; }

    @GetMapping
    public List<TareaDTO> getAll() { return tareaService.findAll(); }

    @GetMapping("/{id}")
    public Optional<TareaDTO> getById(@PathVariable Long id) { return tareaService.findById(id); }

    @PostMapping
    public Optional<TareaDTO> create(@RequestBody TareaDTO dto) { return tareaService.save(dto); }

    @PutMapping("/{id}")
    public Optional<TareaDTO> update(@PathVariable Long id, @RequestBody TareaDTO dto) {
        return tareaService.update(id, dto);
    }

    @DeleteMapping("/{id}")
    public boolean delete(@PathVariable Long id) { return tareaService.delete(id); }
}
