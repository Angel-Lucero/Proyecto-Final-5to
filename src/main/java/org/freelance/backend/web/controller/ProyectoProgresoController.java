package org.freelance.backend.web.controller;

import lombok.RequiredArgsConstructor;
import org.freelance.backend.dominio.service.ProyectoProgresoService;
import org.freelance.backend.persistence.entity.ProyectoEntity;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/proyectos/progreso")
@RequiredArgsConstructor
public class ProyectoProgresoController {

    private final ProyectoProgresoService progresoService;

    @GetMapping("/{id}")
    public ResponseEntity<ProyectoEntity> obtenerProgreso(@PathVariable Long id) {
        ProyectoEntity proyecto = progresoService.obtenerProgresoProyecto(id);
        return ResponseEntity.ok(proyecto);
    }

    @PostMapping("/recalcular/{id}")
    public ResponseEntity<ProyectoEntity> recalcular(@PathVariable Long id) {
        ProyectoEntity proyecto = progresoService.obtenerProgresoProyecto(id);
        return ResponseEntity.ok(proyecto);
    }
}