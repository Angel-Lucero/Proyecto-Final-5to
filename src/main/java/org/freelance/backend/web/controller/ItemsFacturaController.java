package org.freelance.backend.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.freelance.backend.dominio.dto.ItemFacturaDto;
import org.freelance.backend.dominio.dto.ModItemFacturaDto;
import org.freelance.backend.dominio.service.ItemFacturaService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/v1/items-factura")
@Tag(name = "Items de Factura", description = "Operaciones(CRUD) para los items de factura")
public class ItemsFacturaController {

    private final ItemFacturaService itemFacturaService;

    public ItemsFacturaController(ItemFacturaService itemFacturaService) {
        this.itemFacturaService = itemFacturaService;
    }

    @GetMapping
    @Operation(
            summary = "Obtener todos los items de factura",
            description = "Retorna una lista con todos los items de factura del sistema",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Lista de items de factura obtenida exitosamente"),
                    @ApiResponse(responseCode = "500", description = "Error interno del servidor", content = @Content)
            }
    )
    public ResponseEntity<List<ItemFacturaDto>> obtenerTodo() {
        return ResponseEntity.ok(itemFacturaService.obtenerTodoItemsFactura());
    }

    @GetMapping("{codigo}")
    @Operation(
            summary = "Obtener item de factura a partir del código",
            description = "Retorna el item de factura que coincida con el código enviado",
            responses = {
                    @ApiResponse(responseCode = "200", description = "El item de factura fue encontrado con éxito"),
                    @ApiResponse(responseCode = "404", description = "El item de factura no fue encontrado", content = @Content),
                    @ApiResponse(responseCode = "500", description = "Error interno del servidor", content = @Content)
            }
    )
    public ResponseEntity<ItemFacturaDto> obtenerItemFacturaPorCodigo(
            @Parameter(description = "Identificador del item de factura a recuperar", example = "5")
            @PathVariable Long codigo) {
        return ResponseEntity.ok(itemFacturaService.obtenerItemFacturaPorCodigo(codigo));
    }

    @PostMapping
    @Operation(
            summary = "Crear un nuevo item de factura",
            description = "Crea un nuevo item de factura en el sistema",
            responses = {
                    @ApiResponse(responseCode = "201", description = "Item de factura creado exitosamente"),
                    @ApiResponse(responseCode = "400", description = "Datos de entrada inválidos", content = @Content),
                    @ApiResponse(responseCode = "500", description = "Error interno del servidor", content = @Content)
            }
    )
    public ResponseEntity<ItemFacturaDto> guardarItemFactura(
            @Parameter(description = "Datos del item de factura a crear")
            @RequestBody ItemFacturaDto itemFacturaDto) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(itemFacturaService.guardarItemFactura(itemFacturaDto));
    }

    @PutMapping("{codigo}")
    @Operation(
            summary = "Modificar un item de factura existente",
            description = "Actualiza los datos de un item de factura existente",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Item de factura modificado exitosamente"),
                    @ApiResponse(responseCode = "400", description = "Datos de entrada inválidos", content = @Content),
                    @ApiResponse(responseCode = "404", description = "Item de factura no encontrado", content = @Content),
                    @ApiResponse(responseCode = "500", description = "Error interno del servidor", content = @Content)
            }
    )
    public ResponseEntity<ItemFacturaDto> modificarItemFactura(
            @Parameter(description = "Identificador del item de factura a modificar", example = "5")
            @PathVariable Long codigo,
            @Parameter(description = "Datos actualizados del item de factura")
            @RequestBody @Valid ModItemFacturaDto modItemFacturaDto) {
        return ResponseEntity.ok(itemFacturaService.modificarItemFactura(codigo, modItemFacturaDto));
    }

    @DeleteMapping("{codigo}")
    @Operation(
            summary = "Eliminar un item de factura",
            description = "Elimina un item de factura del sistema",
            responses = {
                    @ApiResponse(responseCode = "204", description = "Item de factura eliminado exitosamente"),
                    @ApiResponse(responseCode = "404", description = "Item de factura no encontrado", content = @Content),
                    @ApiResponse(responseCode = "500", description = "Error interno del servidor", content = @Content)
            }
    )
    public ResponseEntity<Void> eliminarItemFactura(
            @Parameter(description = "Identificador del item de factura a eliminar", example = "5")
            @PathVariable Long codigo) {
        itemFacturaService.eliminarItemFactura(codigo);
        return ResponseEntity.noContent().build();
    }
}