package org.freelance.backend.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.freelance.backend.dominio.dto.ModPagoDto;
import org.freelance.backend.dominio.dto.PagoDto;
import org.freelance.backend.dominio.service.PagoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/v1/pagos")
@Tag(name = "Pagos", description = "Operaciones(CRUD) para todos los pagos")
public class PagoController {

    private final PagoService pagoService;

    public PagoController(PagoService pagoService) {
        this.pagoService = pagoService;
    }

    @GetMapping
    @Operation(
            summary = "Obtener todos los pagos",
            description = "Retorna una lista con todos los pagos del sistema",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Lista de pagos obtenida exitosamente"),
                    @ApiResponse(responseCode = "500", description = "Error interno del servidor", content = @Content)
            }
    )
    public ResponseEntity<List<PagoDto>> obtenerTodo() {
        return ResponseEntity.ok(pagoService.obtenerTodoPago());
    }

    @GetMapping("{codigo}")
    @Operation(
            summary = "Obtener pago a partir del código",
            description = "Retorna el pago que coincida con el código enviado",
            responses = {
                    @ApiResponse(responseCode = "200", description = "El pago fue encontrado con éxito"),
                    @ApiResponse(responseCode = "404", description = "El pago no fue encontrado", content = @Content),
                    @ApiResponse(responseCode = "500", description = "Error interno del servidor", content = @Content)
            }
    )
    public ResponseEntity<PagoDto> obtenerPagoPorCodigo(
            @Parameter(description = "Identificador del pago a recuperar", example = "5")
            @PathVariable Long codigo) {
        return ResponseEntity.ok(pagoService.obtenerPagoPorCodigo(codigo));
    }

    @PostMapping
    @Operation(
            summary = "Crear un nuevo pago",
            description = "Crea un nuevo pago en el sistema",
            responses = {
                    @ApiResponse(responseCode = "201", description = "Pago creado exitosamente"),
                    @ApiResponse(responseCode = "400", description = "Datos de entrada inválidos", content = @Content),
                    @ApiResponse(responseCode = "409", description = "El pago ya existe", content = @Content),
                    @ApiResponse(responseCode = "500", description = "Error interno del servidor", content = @Content)
            }
    )
    public ResponseEntity<PagoDto> guardarPago(
            @Parameter(description = "Datos del pago a crear")
            @RequestBody PagoDto pagoDto) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(pagoService.guardarPago(pagoDto));
    }

    @PutMapping("{codigo}")
    @Operation(
            summary = "Modificar un pago existente",
            description = "Actualiza los datos de un pago existente",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Pago modificado exitosamente"),
                    @ApiResponse(responseCode = "400", description = "Datos de entrada inválidos", content = @Content),
                    @ApiResponse(responseCode = "404", description = "Pago no encontrado", content = @Content),
                    @ApiResponse(responseCode = "500", description = "Error interno del servidor", content = @Content)
            }
    )
    public ResponseEntity<PagoDto> modificarPago(
            @Parameter(description = "Identificador del pago a modificar", example = "5")
            @PathVariable Long codigo,
            @Parameter(description = "Datos actualizados del pago")
            @RequestBody @Valid ModPagoDto modPagoDto) {
        return ResponseEntity.ok(pagoService.modificarPago(codigo, modPagoDto));
    }

    @DeleteMapping("{codigo}")
    @Operation(
            summary = "Eliminar un pago",
            description = "Elimina un pago del sistema",
            responses = {
                    @ApiResponse(responseCode = "204", description = "Pago eliminado exitosamente"),
                    @ApiResponse(responseCode = "404", description = "Pago no encontrado", content = @Content),
                    @ApiResponse(responseCode = "500", description = "Error interno del servidor", content = @Content)
            }
    )
    public ResponseEntity<Void> eliminarPago(
            @Parameter(description = "Identificador del pago a eliminar", example = "5")
            @PathVariable Long codigo) {
        pagoService.eliminarPago(codigo);
        return ResponseEntity.noContent().build();
    }
}