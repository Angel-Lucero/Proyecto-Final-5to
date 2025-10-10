package org.freelance.backend.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.freelance.backend.dominio.dto.ClienteDto;
import org.freelance.backend.dominio.dto.ModClienteDto;
import org.freelance.backend.dominio.service.ClienteService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/v1/clientes")
@Tag(name = "Clientes", description = "Operaciones(CRUD) para todos los cli entes")
public class ClienteController {

    private final ClienteService clienteService;

    public ClienteController(ClienteService clienteService) {
        this.clienteService = clienteService;
    }

    @GetMapping
    @Operation(
            summary = "Obtener todos los clientes",
            description = "Retorna una lista con todos los clientes del sistema",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Lista de clientes obtenida exitosamente"),
                    @ApiResponse(responseCode = "500", description = "Error interno del servidor", content = @Content)
            }
    )
    public ResponseEntity<List<ClienteDto>> obtenerTodo() {
        return ResponseEntity.ok(clienteService.obtenerTodoClientes());
    }

    @GetMapping("{codigo}")
    @Operation(
            summary = "Obtener cliente a partir del código",
            description = "Retorna el cliente que coincida con el código enviado",
            responses = {
                    @ApiResponse(responseCode = "200", description = "El cliente fue encontrado con éxito"),
                    @ApiResponse(responseCode = "404", description = "El cliente no fue encontrado", content = @Content),
                    @ApiResponse(responseCode = "500", description = "Error interno del servidor", content = @Content)
            }
    )
    public ResponseEntity<ClienteDto> obtenerClientePorCodigo(
            @Parameter(description = "Identificador del cliente a recuperar", example = "5")
            @PathVariable Long codigo) {
        return ResponseEntity.ok(clienteService.obtenerClientePorCodigo(codigo));
    }

    @PostMapping
    @Operation(
            summary = "Crear un nuevo cliente",
            description = "Crea un nuevo cliente en el sistema",
            responses = {
                    @ApiResponse(responseCode = "201", description = "Cliente creado exitosamente"),
                    @ApiResponse(responseCode = "400", description = "Datos de entrada inválidos", content = @Content),
                    @ApiResponse(responseCode = "409", description = "El cliente ya existe", content = @Content),
                    @ApiResponse(responseCode = "500", description = "Error interno del servidor", content = @Content)
            }
    )
    public ResponseEntity<ClienteDto> guardarCliente(
            @Parameter(description = "Datos del cliente a crear")
            @RequestBody ClienteDto clienteDto) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(clienteService.guardarCliente(clienteDto));
    }

    @PutMapping("{codigo}")
    @Operation(
            summary = "Modificar un cliente existente",
            description = "Actualiza los datos de un cliente existente",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Cliente modificado exitosamente"),
                    @ApiResponse(responseCode = "400", description = "Datos de entrada inválidos", content = @Content),
                    @ApiResponse(responseCode = "404", description = "Cliente no encontrado", content = @Content),
                    @ApiResponse(responseCode = "500", description = "Error interno del servidor", content = @Content)
            }
    )
    public ResponseEntity<ClienteDto> modificarCliente(
            @Parameter(description = "Identificador del cliente a modificar", example = "5")
            @PathVariable Long codigo,
            @Parameter(description = "Datos actualizados del cliente")
            @RequestBody @Valid ModClienteDto modClienteDto) {
        return ResponseEntity.ok(clienteService.modificarCliente(codigo, modClienteDto));
    }

    @DeleteMapping("{codigo}")
    @Operation(
            summary = "Eliminar un cliente",
            description = "Elimina un cliente del sistema",
            responses = {
                    @ApiResponse(responseCode = "204", description = "Cliente eliminado exitosamente"),
                    @ApiResponse(responseCode = "404", description = "Cliente no encontrado", content = @Content),
                    @ApiResponse(responseCode = "500", description = "Error interno del servidor", content = @Content)
            }
    )
    public ResponseEntity<Void> eliminarCliente(
            @Parameter(description = "Identificador del cliente a eliminar", example = "5")
            @PathVariable Long codigo) {
        clienteService.eliminarCliente(codigo);
        return ResponseEntity.noContent().build();
    }
}


