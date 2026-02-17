package com.samir.ClinicacartagenaAPI1.controller;

import com.samir.ClinicacartagenaAPI1.dtos.cita.CitaResponse;
import com.samir.ClinicacartagenaAPI1.dtos.cita.CreateCitaRequest;
import com.samir.ClinicacartagenaAPI1.service.CitaService;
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
 * Controlador para la gestión de las Citas Médicas.
 */
@RestController
@RequestMapping("/api/citas")
@RequiredArgsConstructor
@Tag(name = "Citas", description = "API para la gestión de citas médicas")
public class CitaController {

    private final CitaService citaService;

    /**
     * Endpoint para crear una nueva cita médica.
     */
    @Operation(summary = "Crear una nueva cita", description = "Agenda una nueva cita médica para un paciente con un médico específico.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Cita creada exitosamente"),
            @ApiResponse(responseCode = "400", description = "Datos de solicitud inválidos (ej. conflicto de horario)"),
            @ApiResponse(responseCode = "404", description = "Paciente o médico no encontrado")
    })
    @PostMapping
    public ResponseEntity<CitaResponse> crearCita(@RequestBody @Valid CreateCitaRequest citaRequest){
        CitaResponse citaCreada = citaService.crearCitaMedica(citaRequest);
        return ResponseEntity.status(HttpStatus.CREATED).body(citaCreada);
    }

    /**
     * Endpoint para actualizar una cita médica existente.
     */
    @Operation(summary = "Actualizar una cita", description = "Actualiza la fecha, hora, médico o paciente de una cita existente.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Cita actualizada exitosamente"),
            @ApiResponse(responseCode = "400", description = "Datos de solicitud inválidos (ej. la cita no está programada)"),
            @ApiResponse(responseCode = "404", description = "Cita, paciente o médico no encontrado")
    })
    @PutMapping("/{id}")
    public ResponseEntity<CitaResponse> actualizarCita(@PathVariable Long id, @RequestBody @Valid CreateCitaRequest citaRequest) {
        CitaResponse citaActualizada = citaService.actualizarCitaMedica(id, citaRequest);
        return ResponseEntity.ok(citaActualizada);
    }

    /**
     * Endpoint para buscar una cita por su ID.
     */
    @Operation(summary = "Buscar una cita por ID", description = "Obtiene los detalles de una cita médica específica.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Cita encontrada"),
            @ApiResponse(responseCode = "404", description = "Cita no encontrada")
    })
    @GetMapping("/{id}")
    public ResponseEntity<CitaResponse> buscarCitaPorId(@PathVariable Long id){
        CitaResponse citaEncontrada = citaService.buscarCitaPorId(id);
        return ResponseEntity.ok(citaEncontrada);
    }

    /**
     * Endpoint para listar todas las citas médicas.
     */
    @Operation(summary = "Listar todas las citas", description = "Obtiene una lista de todas las citas registradas en el sistema.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Lista de citas obtenida"),
            @ApiResponse(responseCode = "404", description = "No se encontraron citas")
    })
    @GetMapping
    public ResponseEntity<List<CitaResponse>> listarCitas(){
        List<CitaResponse> citas = citaService.listarTodasLasCitas();
        return ResponseEntity.ok(citas);
    }

    /**
     * Endpoint para eliminar una cita médica.
     */
    @Operation(summary = "Eliminar una cita", description = "Elimina una cita médica por su ID.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Cita eliminada exitosamente"),
            @ApiResponse(responseCode = "404", description = "Cita no encontrada")
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarCitaPorId(@PathVariable Long id){
        citaService.eliminarCitaMedica(id);
        return ResponseEntity.noContent().build();
    }
}
