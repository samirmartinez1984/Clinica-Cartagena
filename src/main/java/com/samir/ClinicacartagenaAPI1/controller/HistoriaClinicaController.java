package com.samir.ClinicacartagenaAPI1.controller;

import com.samir.ClinicacartagenaAPI1.dtos.historiaClinica.CreateHistoriaClinicaRequest;
import com.samir.ClinicacartagenaAPI1.dtos.historiaClinica.HistoriaClinicaResponse;
import com.samir.ClinicacartagenaAPI1.service.HistoriaClinicaService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controlador para la gestión de las Historias Clínicas.
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/hc")
@Tag(name = "Historias Clínicas", description = "API para la gestión de las entradas de la historia clínica")
public class HistoriaClinicaController {

    private final HistoriaClinicaService historiaClinicaService;

    /**
     * Endpoint para crear una nueva entrada en la historia clínica.
     */
    @Operation(summary = "Crear una nueva historia clínica", description = "Crea una nueva entrada en la historia clínica asociada a una cita.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Historia clínica creada exitosamente"),
            @ApiResponse(responseCode = "400", description = "Datos de solicitud inválidos (ej. ya existe una HC para la cita)"),
            @ApiResponse(responseCode = "404", description = "La cita asociada no fue encontrada")
    })
    @PostMapping
    public ResponseEntity<HistoriaClinicaResponse> crearHistoriaClinica
            (@RequestBody @Valid CreateHistoriaClinicaRequest historiaClinicaRequest) {
        HistoriaClinicaResponse historiaClinicaCreada = historiaClinicaService.crearHistoriaClinica(historiaClinicaRequest);
        return ResponseEntity.status(HttpStatus.CREATED).body(historiaClinicaCreada);
    }

    /**
     * Endpoint para actualizar una historia clínica existente.
     */
    @Operation(summary = "Actualizar una historia clínica", description = "Actualiza el diagnóstico, tratamiento o notas de una historia clínica existente.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Historia clínica actualizada exitosamente"),
            @ApiResponse(responseCode = "400", description = "Datos de solicitud inválidos (ej. intento de cambiar la cita)"),
            @ApiResponse(responseCode = "404", description = "Historia clínica no encontrada")
    })
    @PutMapping("/{id}")
    public ResponseEntity<HistoriaClinicaResponse> actualizarHistoriaClinica
            (@PathVariable Long id, @RequestBody @Valid CreateHistoriaClinicaRequest historiaClinicaRequest){
        HistoriaClinicaResponse hcActualizada = historiaClinicaService
                .actualizarHistoriaClinica(id, historiaClinicaRequest);
        return ResponseEntity.ok(hcActualizada);
    }

    /**
     * Endpoint para listar todas las historias clínicas.
     */
    @Operation(summary = "Listar todas las historias clínicas", description = "Obtiene una lista de todas las entradas de historias clínicas en el sistema.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Lista de historias clínicas obtenida"),
            @ApiResponse(responseCode = "404", description = "No se encontraron historias clínicas")
    })
    @GetMapping
    public ResponseEntity<List<HistoriaClinicaResponse>> listarHistoriasClinicas(){
        List<HistoriaClinicaResponse> historiasClinicas = historiaClinicaService.listarHistoriasClinicas();
        return ResponseEntity.ok(historiasClinicas);
    }

    /**
     * Endpoint para buscar una historia clínica por su ID.
     */
    @Operation(summary = "Buscar historia clínica por ID", description = "Obtiene los detalles de una entrada de historia clínica específica.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Historia clínica encontrada"),
            @ApiResponse(responseCode = "404", description = "Historia clínica no encontrada")
    })
    @GetMapping("/{id}")
    public ResponseEntity<HistoriaClinicaResponse> buscarHistoriaClinicaPorId(@PathVariable Long id){
        HistoriaClinicaResponse hcEncontrada = historiaClinicaService.buscarHistoriaClinicaPorId(id);
        return ResponseEntity.ok(hcEncontrada);
    }

    /**
     * Endpoint para eliminar una historia clínica.
     */
    @Operation(summary = "Eliminar una historia clínica", description = "Elimina una entrada de historia clínica por su ID.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Historia clínica eliminada exitosamente"),
            @ApiResponse(responseCode = "404", description = "Historia clínica no encontrada")
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarHistoriaClinica(@PathVariable Long id) {
        historiaClinicaService.eliminarHistoriaClinica(id);
        return ResponseEntity.noContent().build();
    }
}
