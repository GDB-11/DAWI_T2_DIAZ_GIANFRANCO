package com.cibertec.app.controller;

import com.cibertec.app.model.DocenteRequest;
import com.cibertec.app.model.DocenteResponse;
import com.cibertec.app.service.DocenteService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/docentes")
@Tag(name = "Docentes", description = "Operaciones relacionadas con docentes")
public class DocenteController {

    private final DocenteService docenteService;

    public DocenteController(DocenteService docenteService) {
        this.docenteService = docenteService;
    }

    @GetMapping
    @Operation(summary = "Obtener todos los docentes", operationId = "obtenerDocentes")
    @ApiResponse(responseCode = "200", description = "Lista de docentes")
    public ResponseEntity<List<DocenteResponse>> obtenerDocentes() {
        return ResponseEntity.ok(docenteService.findAll());
    }

    @PostMapping
    @Operation(summary = "Registrar un nuevo docente", operationId = "registrarDocente")
    @ApiResponse(responseCode = "201", description = "Docente registrado correctamente",
            content = @Content(schema = @Schema(implementation = DocenteResponse.class)))
    @ApiResponse(responseCode = "400", description = "Datos inválidos", content = @Content)
    public ResponseEntity<DocenteResponse> registrarDocente(@Valid @RequestBody DocenteRequest request) {
        DocenteResponse response = docenteService.create(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtener un docente por ID", operationId = "obtenerDocentePorId")
    @ApiResponse(responseCode = "200", description = "Docente encontrado",
            content = @Content(schema = @Schema(implementation = DocenteResponse.class)))
    @ApiResponse(responseCode = "404", description = "Docente no encontrado", content = @Content)
    public ResponseEntity<DocenteResponse> obtenerDocentePorId(
            @Parameter(description = "Identificador del docente") @PathVariable Long id) {
        return ResponseEntity.ok(docenteService.findById(id));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar un docente", operationId = "actualizarDocente")
    @ApiResponse(responseCode = "200", description = "Docente actualizado correctamente",
            content = @Content(schema = @Schema(implementation = DocenteResponse.class)))
    @ApiResponse(responseCode = "404", description = "Docente no encontrado", content = @Content)
    public ResponseEntity<DocenteResponse> actualizarDocente(
            @PathVariable Long id, @Valid @RequestBody DocenteRequest request) {
        return ResponseEntity.ok(docenteService.update(id, request));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar un docente", operationId = "eliminarDocente")
    @ApiResponse(responseCode = "204", description = "Docente eliminado correctamente", content = @Content)
    @ApiResponse(responseCode = "404", description = "Docente no encontrado", content = @Content)
    public ResponseEntity<Void> eliminarDocente(@PathVariable Long id) {
        docenteService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
