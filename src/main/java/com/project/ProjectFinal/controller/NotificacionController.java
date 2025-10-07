package com.project.ProjectFinal.controller;

import com.project.ProjectFinal.dto.NotificacionDTO;
import com.project.ProjectFinal.service.NotificacionService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/notificaciones")
public class NotificacionController {

    private final NotificacionService notificacionService;
    public NotificacionController(NotificacionService notificacionService) { this.notificacionService = notificacionService; }

    @GetMapping
    public List<NotificacionDTO> getAll() { return notificacionService.findAll(); }

    @GetMapping("/{id}")
    public Optional<NotificacionDTO> getById(@PathVariable Long id) { return notificacionService.findById(id); }

    @PostMapping
    public Optional<NotificacionDTO> create(@RequestBody NotificacionDTO dto) { return notificacionService.save(dto); }

    @PutMapping("/{id}")
    public Optional<NotificacionDTO> update(@PathVariable Long id, @RequestBody NotificacionDTO dto) {
        return notificacionService.update(id, dto);
    }

    @DeleteMapping("/{id}")
    public boolean delete(@PathVariable Long id) { return notificacionService.delete(id); }
}
