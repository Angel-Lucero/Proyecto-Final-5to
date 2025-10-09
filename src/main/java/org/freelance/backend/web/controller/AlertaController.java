package org.freelance.backend.web.controller;

import org.freelance.backend.dominio.service.AlertaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/v1/alertas")
@CrossOrigin(origins = "*")
public class AlertaController {

    @Autowired
    private AlertaService alertaService;

    @GetMapping("/sistema")
    public ResponseEntity<?> obtenerTodasLasAlertas() {
        try {
            Map<String, Object> alertas = alertaService.obtenerAlertasSistema();

            alertas.put("resumen", Map.of(
                    "totalProyectosProximos", ((List<?>) alertas.get("proyectosProximos")).size(),
                    "totalProyectosVencidos", ((List<?>) alertas.get("proyectosVencidos")).size(),
                    "totalTareasSobrepasadas", ((List<?>) alertas.get("tareasSobrepasadas")).size(),
                    "totalProyectosConAlertas", ((List<?>) alertas.get("proyectosConAlertas")).size()
            ));

            return ResponseEntity.ok(alertas);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Map.of("error", "Error al obtener alertas: " + e.getMessage()));
        }
    }
}