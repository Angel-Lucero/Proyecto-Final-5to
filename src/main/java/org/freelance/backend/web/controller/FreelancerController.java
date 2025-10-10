package org.freelance.backend.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.freelance.backend.dominio.dto.FreelancerDto;
import org.freelance.backend.dominio.dto.ModFreelancerDto;
import org.freelance.backend.dominio.service.FreelancerService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/v1/freelancers")
@Tag(name = "Freelancers", description = "Operaciones(CRUD) para todos los freelancers")
public class FreelancerController {

    private final FreelancerService freelancerService;

    public FreelancerController(FreelancerService freelancerService) {
        this.freelancerService = freelancerService;
    }

    @GetMapping
    @Operation(
            summary = "Obtener todos los freelancers",
            description = "Retorna una lista con todos los freelancers del sistema",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Lista de freelancers obtenida exitosamente"),
                    @ApiResponse(responseCode = "500", description = "Error interno del servidor", content = @Content)
            }
    )
    public ResponseEntity<List<FreelancerDto>> obtenerTodo() {
        return ResponseEntity.ok(this.freelancerService.obtenerTodoFreelancers());
    }

    @GetMapping("{codigo}")
    @Operation(
            summary = "Obtener freelancer a partir del código",
            description = "Retorna el freelancer que coincida con el código enviado",
            responses = {
                    @ApiResponse(responseCode = "200", description = "El freelancer fue encontrado con éxito"),
                    @ApiResponse(responseCode = "404", description = "El freelancer no fue encontrado", content = @Content),
                    @ApiResponse(responseCode = "500", description = "Error interno del servidor", content = @Content)
            }
    )
    public ResponseEntity<FreelancerDto> obtenerFreelancerPorCodigo(
            @Parameter(description = "Identificador del freelancer a recuperar", example = "1")
            @PathVariable Long codigo) {
        return ResponseEntity.ok(this.freelancerService.obtenerFreelancersPorCodigo(codigo));
    }

    @PostMapping
    @Operation(
            summary = "Crear un nuevo freelancer",
            description = "Crea un nuevo freelancer en el sistema",
            responses = {
                    @ApiResponse(responseCode = "201", description = "Freelancer creado exitosamente"),
                    @ApiResponse(responseCode = "400", description = "Datos de entrada inválidos", content = @Content),
                    @ApiResponse(responseCode = "409", description = "El freelancer ya existe", content = @Content),
                    @ApiResponse(responseCode = "500", description = "Error interno del servidor", content = @Content)
            }
    )
    public ResponseEntity<FreelancerDto> guardarFreelancer(
            @Parameter(description = "Datos del freelancer a crear")
            @RequestBody FreelancerDto freelancerDto) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(this.freelancerService.guardarFreelancers(freelancerDto));
    }

    @PutMapping("{codigo}")
    @Operation(
            summary = "Modificar un freelancer existente",
            description = "Actualiza los datos de un freelancer existente",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Freelancer modificado exitosamente"),
                    @ApiResponse(responseCode = "400", description = "Datos de entrada inválidos", content = @Content),
                    @ApiResponse(responseCode = "404", description = "Freelancer no encontrado", content = @Content),
                    @ApiResponse(responseCode = "500", description = "Error interno del servidor", content = @Content)
            }
    )
    public ResponseEntity<FreelancerDto> modificarFreelancer(
            @Parameter(description = "Identificador del freelancer a modificar", example = "1")
            @PathVariable Long codigo,
            @Parameter(description = "Datos actualizados del freelancer")
            @RequestBody @Valid ModFreelancerDto modFreelancerDto) {
        return ResponseEntity.ok(this.freelancerService.modificarFreelancers(codigo, modFreelancerDto));
    }

    @DeleteMapping("{codigo}")
    @Operation(
            summary = "Eliminar un freelancer",
            description = "Elimina un freelancer del sistema",
            responses = {
                    @ApiResponse(responseCode = "204", description = "Freelancer eliminado exitosamente"),
                    @ApiResponse(responseCode = "404", description = "Freelancer no encontrado", content = @Content),
                    @ApiResponse(responseCode = "500", description = "Error interno del servidor", content = @Content)
            }
    )
    public ResponseEntity<Void> eliminarFreelancer(
            @Parameter(description = "Identificador del freelancer a eliminar", example = "1")
            @PathVariable Long codigo) {
        this.freelancerService.eliminarFreelancers(codigo);
        return ResponseEntity.noContent().build();
    }
}