package org.freelance.backend.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.freelance.backend.dominio.dto.ContratoDto;
import org.freelance.backend.dominio.dto.ModContratoDto;
import org.freelance.backend.dominio.service.ContratoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/v1/contratos")
@Tag(name = "Contratos", description = "Operaciones(CRUD) para todos los contratos")
public class ContratoController {

    private final ContratoService contratoService;

    public ContratoController(ContratoService contratoService) {
        this.contratoService = contratoService;
    }

    @GetMapping
    @Operation(
            summary = "Obtener todos los contratos",
            description = "Retorna una lista con todos los contratos del sistema",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Lista de contratos obtenida exitosamente"),
                    @ApiResponse(responseCode = "500", description = "Error interno del servidor", content = @Content)
            }
    )
    public ResponseEntity<List<ContratoDto>> obtenerTodo() {
        return ResponseEntity.ok(this.contratoService.obtenerTodoContratos());
    }

    @GetMapping("{codigo}")
    @Operation(
            summary = "Obtener contrato a partir del código",
            description = "Retorna el contrato que coincida con el código enviado",
            responses = {
                    @ApiResponse(responseCode = "200", description = "El contrato fue encontrado con éxito"),
                    @ApiResponse(responseCode = "404", description = "El contrato no fue encontrado", content = @Content),
                    @ApiResponse(responseCode = "500", description = "Error interno del servidor", content = @Content)
            }
    )
    public ResponseEntity<ContratoDto> obtenerContratoPorCodigo(
            @Parameter(description = "Identificador del contrato a recuperar", example = "5")
            @PathVariable Long codigo) {
        return ResponseEntity.ok(this.contratoService.obtenerContratoPorCodigo(codigo));
    }

    @PostMapping
    @Operation(
            summary = "Crear un nuevo contrato",
            description = "Crea un nuevo contrato en el sistema",
            responses = {
                    @ApiResponse(responseCode = "201", description = "Contrato creado exitosamente"),
                    @ApiResponse(responseCode = "400", description = "Datos de entrada inválidos", content = @Content),
                    @ApiResponse(responseCode = "409", description = "El contrato ya existe", content = @Content),
                    @ApiResponse(responseCode = "500", description = "Error interno del servidor", content = @Content)
            }
    )
    public ResponseEntity<ContratoDto> guardarContrato(
            @Parameter(description = "Datos del contrato a crear")
            @RequestBody ContratoDto contratoDto) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(this.contratoService.guardarContrato(contratoDto));
    }

    @PutMapping("{codigo}")
    @Operation(
            summary = "Modificar un contrato existente",
            description = "Actualiza los datos de un contrato existente",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Contrato modificado exitosamente"),
                    @ApiResponse(responseCode = "400", description = "Datos de entrada inválidos", content = @Content),
                    @ApiResponse(responseCode = "404", description = "Contrato no encontrado", content = @Content),
                    @ApiResponse(responseCode = "500", description = "Error interno del servidor", content = @Content)
            }
    )
    public ResponseEntity<ContratoDto> modificarContrato(
            @Parameter(description = "Identificador del contrato a modificar", example = "5")
            @PathVariable Long codigo,
            @Parameter(description = "Datos actualizados del contrato")
            @RequestBody @Valid ModContratoDto modContratoDto) {
        return ResponseEntity.ok(this.contratoService.modificarContrato(codigo, modContratoDto));
    }

    @DeleteMapping("{codigo}")
    @Operation(
            summary = "Eliminar un contrato",
            description = "Elimina un contrato del sistema",
            responses = {
                    @ApiResponse(responseCode = "204", description = "Contrato eliminado exitosamente"),
                    @ApiResponse(responseCode = "404", description = "Contrato no encontrado", content = @Content),
                    @ApiResponse(responseCode = "500", description = "Error interno del servidor", content = @Content)
            }
    )
    public ResponseEntity<Void> eliminarContrato(
            @Parameter(description = "Identificador del contrato a eliminar", example = "5")
            @PathVariable Long codigo) {
        this.contratoService.eliminarContrato(codigo);
        return ResponseEntity.noContent().build();
    }
}



