package org.freelance.backend.web.controller;

import org.freelance.backend.dominio.service.ProgresoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/v1/proyectos")
@CrossOrigin(origins = "*")
public class ProgresoController {

    @Autowired
    private ProgresoService progresoService;

    @GetMapping("/{id}/progreso")
    public ResponseEntity<?> obtenerProgresoProyecto(@PathVariable Long id) {
        try {
            Double progreso = progresoService.obtenerProgreso(id);
            Map<String, Object> response = new HashMap<>();
            response.put("progreso", progreso);
            response.put("proyectoId", id);
            response.put("ultimaActualizacion", LocalDateTime.now());
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("error", "Proyecto no encontrado"));
        }
    }

    @PostMapping("/{id}/recalcular-progreso")
    public ResponseEntity<?> recalcularProgreso(@PathVariable Long id) {
        try {
            progresoService.calcularProgresoProyecto(id);
            Double nuevoProgreso = progresoService.obtenerProgreso(id);

            Map<String, Object> response = new HashMap<>();
            response.put("mensaje", "Progreso recalculado exitosamente");
            response.put("progreso", nuevoProgreso);
            response.put("proyectoId", id);

            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Map.of("error", "Error al recalcular progreso: " + e.getMessage()));
        }
    }
}