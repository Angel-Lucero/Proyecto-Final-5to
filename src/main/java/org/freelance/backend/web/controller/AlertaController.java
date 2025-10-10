package org.freelance.backend.web.controller;

import org.freelance.backend.dominio.service.AlertaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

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

    @GetMapping("/freelancers/{freelancerId}")
    public ResponseEntity<?> obtenerAlertasFreelancer(@PathVariable Long freelancerId) {
        try {
            Map<String, Object> alertas = alertaService.obtenerAlertasFreelancer(freelancerId);
            return ResponseEntity.ok(alertas);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("error", e.getMessage()));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Map.of("error", "Error al obtener alertas del freelancer: " + e.getMessage()));
        }
    }

    @GetMapping("/clientes/{clienteId}")
    public ResponseEntity<?> obtenerAlertasCliente(@PathVariable Long clienteId) {
        try {
            Map<String, Object> alertas = alertaService.obtenerAlertasCliente(clienteId);
            return ResponseEntity.ok(alertas);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("error", e.getMessage()));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Map.of("error", "Error al obtener alertas del cliente: " + e.getMessage()));
        }
    }
}