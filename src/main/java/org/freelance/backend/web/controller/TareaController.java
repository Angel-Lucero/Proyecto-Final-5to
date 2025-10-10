package org.freelance.backend.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.freelance.backend.dominio.dto.ModTareaDto;
import org.freelance.backend.dominio.dto.TareaDto;

import org.freelance.backend.dominio.service.TareaService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/v1/tareas")
@Tag(name = "Tareas", description = "Operaciones(CRUD) para todas las tareas")
public class TareaController {

    private final TareaService tareaService;

    public TareaController(TareaService tareaService) {
        this.tareaService = tareaService;
    }


    @GetMapping
    @Operation(
            summary = "Obtener todas las tareas",
            description = "Retorna una lista con todas las tareas del sistema",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Lista de tareas obtenida exitosamente"),
                    @ApiResponse(responseCode = "500", description = "Error interno del servidor", content = @Content)
            }
    )
    public ResponseEntity<List<TareaDto>> obtenerTodo() {
        return ResponseEntity.ok(tareaService.obtenerTodoTarea());
    }

    @GetMapping("{codigo}")
    @Operation(
            summary = "Obtener tarea a partir del código",
            description = "Retorna la tarea que coincida con el código enviado",
            responses = {
                    @ApiResponse(responseCode = "200", description = "La tarea fue encontrada con éxito"),
                    @ApiResponse(responseCode = "404", description = "La tarea no fue encontrada", content = @Content),
                    @ApiResponse(responseCode = "500", description = "Error interno del servidor", content = @Content)
            }
    )
    public ResponseEntity<TareaDto> obtenerTareaPorCodigo(
            @Parameter(description = "Identificador de la tarea a recuperar", example = "5")
            @PathVariable Long codigo) {
        return ResponseEntity.ok(tareaService.obtenerTareaPorCodigo(codigo));
    }

    @PostMapping
    @Operation(
            summary = "Crear una nueva tarea",
            description = "Crea una nueva tarea en el sistema",
            responses = {
                    @ApiResponse(responseCode = "201", description = "Tarea creada exitosamente"),
                    @ApiResponse(responseCode = "400", description = "Datos de entrada inválidos", content = @Content),
                    @ApiResponse(responseCode = "409", description = "La tarea ya existe", content = @Content),
                    @ApiResponse(responseCode = "500", description = "Error interno del servidor", content = @Content)
            }
    )
    public ResponseEntity<TareaDto> guardarTarea(
            @Parameter(description = "Datos de la tarea a crear")
            @RequestBody TareaDto tareaDto) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(tareaService.guardarTarea(tareaDto));
    }

    @PutMapping("{codigo}")
    @Operation(
            summary = "Modificar una tarea existente",
            description = "Actualiza los datos de una tarea existente",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Tarea modificada exitosamente"),
                    @ApiResponse(responseCode = "400", description = "Datos de entrada inválidos", content = @Content),
                    @ApiResponse(responseCode = "404", description = "Tarea no encontrada", content = @Content),
                    @ApiResponse(responseCode = "500", description = "Error interno del servidor", content = @Content)
            }
    )
    public ResponseEntity<TareaDto> modificarTarea(
            @Parameter(description = "Identificador de la tarea a modificar", example = "5")
            @PathVariable Long codigo,
            @Parameter(description = "Datos actualizados de la tarea")
            @RequestBody @Valid ModTareaDto modTareaDto) {
        return ResponseEntity.ok(tareaService.modificarTarea(codigo, modTareaDto));
    }

    @DeleteMapping("{codigo}")
    @Operation(
            summary = "Eliminar una tarea",
            description = "Elimina una tarea del sistema",
            responses = {
                    @ApiResponse(responseCode = "204", description = "Tarea eliminada exitosamente"),
                    @ApiResponse(responseCode = "404", description = "Tarea no encontrada", content = @Content),
                    @ApiResponse(responseCode = "500", description = "Error interno del servidor", content = @Content)
            }
    )
    public ResponseEntity<Void> eliminarTarea(
            @Parameter(description = "Identificador de la tarea a eliminar", example = "5")
            @PathVariable Long codigo) {
        tareaService.eliminarTarea(codigo);
        return ResponseEntity.noContent().build();
    }
}