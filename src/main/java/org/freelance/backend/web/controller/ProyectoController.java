package org.freelance.backend.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.freelance.backend.dominio.dto.ModProyectoDto;
import org.freelance.backend.dominio.dto.ProyectoDto;
import org.freelance.backend.dominio.service.ProyectoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/v1/proyectos")
@Tag(name = "Proyectos", description = "Operaciones(CRUD) para todos los proyectos")
public class ProyectoController {

    private final ProyectoService proyectoService;

    public ProyectoController(ProyectoService proyectoService) {
        this.proyectoService = proyectoService;
    }

    @GetMapping
    @Operation(
            summary = "Obtener todos los proyectos",
            description = "Retorna una lista con todos los proyectos del sistema",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Lista de proyectos obtenida exitosamente"),
                    @ApiResponse(responseCode = "500", description = "Error interno del servidor", content = @Content)
            }
    )
    public ResponseEntity<List<ProyectoDto>> obtenerTodo() {
        return ResponseEntity.ok(this.proyectoService.obtenerTodoProyectos());
    }

    @GetMapping("{codigo}")
    @Operation(
            summary = "Obtener proyecto a partir del código",
            description = "Retorna el proyecto que coincida con el código enviado",
            responses = {
                    @ApiResponse(responseCode = "200", description = "El proyecto fue encontrado con éxito"),
                    @ApiResponse(responseCode = "404", description = "Proyecto no encontrado", content = @Content),
                    @ApiResponse(responseCode = "500", description = "Error interno del servidor", content = @Content)
            }
    )
    public ResponseEntity<ProyectoDto> obtenerProyectoPorCodigo(
            @Parameter(description = "Identificador del proyecto a recuperar", example = "5")
            @PathVariable Long codigo) {
        return ResponseEntity.ok(this.proyectoService.obtenerProyectoPorCodigo(codigo));
    }

    @PostMapping
    @Operation(
            summary = "Crear un nuevo proyecto",
            description = "Crea un nuevo proyecto en el sistema",
            responses = {
                    @ApiResponse(responseCode = "201", description = "Proyecto creado exitosamente"),
                    @ApiResponse(responseCode = "400", description = "Datos de entrada inválidos", content = @Content),
                    @ApiResponse(responseCode = "409", description = "El proyecto ya existe", content = @Content),
                    @ApiResponse(responseCode = "500", description = "Error interno del servidor", content = @Content)
            }
    )
    public ResponseEntity<ProyectoDto> guardarProyecto(
            @Parameter(description = "Datos del proyecto a crear")
            @RequestBody ProyectoDto proyectoDto) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(this.proyectoService.guardarProyecto(proyectoDto));
    }

    @PutMapping("{codigo}")
    @Operation(
            summary = "Modificar un proyecto existente",
            description = "Actualiza los datos de un proyecto existente",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Proyecto modificado exitosamente"),
                    @ApiResponse(responseCode = "400", description = "Datos de entrada inválidos", content = @Content),
                    @ApiResponse(responseCode = "404", description = "Proyecto no encontrado", content = @Content),
                    @ApiResponse(responseCode = "500", description = "Error interno del servidor", content = @Content)
            }
    )
    public ResponseEntity<ProyectoDto> modificarProyecto(
            @Parameter(description = "Identificador del proyecto a modificar", example = "5")
            @PathVariable Long codigo,
            @Parameter(description = "Datos actualizados del proyecto")
            @RequestBody @Valid ModProyectoDto modProyectoDto) {
        return ResponseEntity.ok(this.proyectoService.modificarProyecto(codigo, modProyectoDto));
    }

    @DeleteMapping("{codigo}")
    @Operation(
            summary = "Eliminar un proyecto",
            description = "Elimina un proyecto del sistema",
            responses = {
                    @ApiResponse(responseCode = "204", description = "Proyecto eliminado exitosamente"),
                    @ApiResponse(responseCode = "404", description = "Proyecto no encontrado", content = @Content),
                    @ApiResponse(responseCode = "500", description = "Error interno del servidor", content = @Content)
            }
    )
    public ResponseEntity<Void> eliminarProyecto(
            @Parameter(description = "Identificador del proyecto a eliminar", example = "5")
            @PathVariable Long codigo) {
        this.proyectoService.eliminarProyecto(codigo);
        return ResponseEntity.noContent().build();
    }
}

