package org.freelance.backend.web.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.freelance.backend.dominio.dto.HorasTareaDto;
import org.freelance.backend.dominio.dto.TareaDto;
import org.freelance.backend.dominio.service.TareaHorasService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/tareas/horas")
@RequiredArgsConstructor
public class TareaHorasController {

    private final TareaHorasService tareaHorasService;

    @PostMapping("/{id}/registrar")
    public ResponseEntity<TareaDto> registrarHoras(
            @PathVariable Long id,
            @Valid @RequestBody HorasTareaDto horasDto
    ) {
        TareaDto tareaActualizada = tareaHorasService.registrarHoras(id, horasDto.horasTrabajadas());
        return ResponseEntity.ok(tareaActualizada);
    }
}