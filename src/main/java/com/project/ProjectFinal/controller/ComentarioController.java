package com.project.ProjectFinal.controller;

import com.project.ProjectFinal.dto.ComentarioDTO;
import com.project.ProjectFinal.service.ComentarioService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/comentarios")
public class ComentarioController {

    private final ComentarioService comentarioService;
    public ComentarioController(ComentarioService comentarioService) { this.comentarioService = comentarioService; }

    @GetMapping
    public List<ComentarioDTO> getAll() { return comentarioService.findAll(); }

    @GetMapping("/{id}")
    public Optional<ComentarioDTO> getById(@PathVariable Long id) { return comentarioService.findById(id); }

    @PostMapping
    public Optional<ComentarioDTO> create(@RequestBody ComentarioDTO dto) { return comentarioService.save(dto); }

    @PutMapping("/{id}")
    public Optional<ComentarioDTO> update(@PathVariable Long id, @RequestBody ComentarioDTO dto) {
        return comentarioService.update(id, dto);
    }

    @DeleteMapping("/{id}")
    public boolean delete(@PathVariable Long id) { return comentarioService.delete(id); }
}
