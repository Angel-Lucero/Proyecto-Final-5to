package org.freelance.backend.web.controller;

import org.freelance.backend.dominio.service.TiempoService;
import org.freelance.backend.persistence.entity.TareaEntity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/v1/tareas")
@CrossOrigin(origins = "*")
public class TiempoController {

    @Autowired
    private TiempoService tiempoService;

    @PutMapping("/{id}/horas")
    public ResponseEntity<?> registrarHorasReales(
            @PathVariable Long id,
            @RequestBody Map<String, Object> request) {

        try {
            Integer horasReales = (Integer) request.get("horasReales");
            String notas = (String) request.get("notas");

            if (horasReales == null || horasReales < 0) {
                return ResponseEntity.badRequest()
                        .body(Map.of("error", "Las horas reales deben ser un número positivo"));
            }

            TareaEntity tareaActualizada = tiempoService.registrarHorasReales(id, horasReales, notas);

            Map<String, Object> response = new HashMap<>();
            response.put("mensaje", "Horas registradas exitosamente");
            response.put("tareaId", id);
            response.put("horasReales", tareaActualizada.getHorasReales());
            response.put("horasEstimadas", tareaActualizada.getHorasEstimadas());
            response.put("ultimaActualizacion", tareaActualizada.getUltimaActualizacionHoras());

            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("error", e.getMessage()));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Map.of("error", "Error al registrar horas: " + e.getMessage()));
        }
    }

    @GetMapping("/{id}/comparativa-horas")
    public ResponseEntity<?> obtenerComparativaHoras(@PathVariable Long id) {
        try {
            Map<String, Object> comparativa = tiempoService.obtenerComparativaHoras(id);
            return ResponseEntity.ok(comparativa);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("error", e.getMessage()));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Map.of("error", "Error al obtener comparativa: " + e.getMessage()));
        }
    }

    @GetMapping("/sobrepaso-horas")
    public ResponseEntity<?> obtenerTareasConSobrepaso() {
        try {
            List<Map<String, Object>> tareas = tiempoService.obtenerTareasConSobrepaso();

            Map<String, Object> response = new HashMap<>();
            response.put("totalTareas", tareas.size());
            response.put("tareas", tareas);

            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Map.of("error", "Error al obtener tareas: " + e.getMessage()));
        }
    }
}