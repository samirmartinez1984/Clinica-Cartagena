package com.samir.ClinicacartagenaAPI1.controller;

import com.samir.ClinicacartagenaAPI1.dtos.paciente.CreatePacienteRequest;
import com.samir.ClinicacartagenaAPI1.dtos.paciente.PacienteResponse;
import com.samir.ClinicacartagenaAPI1.service.PacienteService;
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
 * Controlador para la gestión de Pacientes.
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/pacientes")
@Tag(name = "Pacientes", description = "API para la gestión de pacientes")
public class PacienteController {

    public final PacienteService pacienteService;

    /**
     * Endpoint para crear un nuevo paciente.
     */
    @Operation(summary = "Crear un nuevo paciente", description = "Registra un nuevo paciente en el sistema.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Paciente creado exitosamente"),
            @ApiResponse(responseCode = "400", description = "Datos de solicitud inválidos (ej. documento o teléfono ya existen)")
    })
    @PostMapping
    public ResponseEntity<PacienteResponse> crearPaciente(@RequestBody @Valid CreatePacienteRequest pacienteRequest){
        PacienteResponse pacienteCreado = pacienteService.crearPaciente(pacienteRequest);
        return ResponseEntity.status(HttpStatus.CREATED).body(pacienteCreado);
    }

    /**
     * Endpoint para actualizar un paciente existente.
     */
    @Operation(summary = "Actualizar un paciente", description = "Actualiza los datos de un paciente existente por su ID.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Paciente actualizado exitosamente"),
            @ApiResponse(responseCode = "400", description = "Datos de solicitud inválidos"),
            @ApiResponse(responseCode = "404", description = "Paciente no encontrado")
    })
    @PutMapping("/{id}")
    public ResponseEntity<PacienteResponse> actualizarPaciente(@PathVariable Long id,
                                                               @RequestBody @Valid CreatePacienteRequest pacienteRequest){
        PacienteResponse pacienteActualizado = pacienteService.actualizarPaciente(id, pacienteRequest);
        return ResponseEntity.ok(pacienteActualizado);
    }

    /**
     * Endpoint para buscar un paciente por su ID.
     */
    @Operation(summary = "Buscar paciente por ID", description = "Obtiene los detalles de un paciente específico por su ID.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Paciente encontrado"),
            @ApiResponse(responseCode = "404", description = "Paciente no encontrado")
    })
    @GetMapping("/{id}")
    public ResponseEntity<PacienteResponse> buscarPacientePorId(@PathVariable Long id){
        PacienteResponse pacienteBuscado = pacienteService.buscarPacientePorId(id);
        return ResponseEntity.ok(pacienteBuscado);
    }

    /**
     * Endpoint para listar todos los pacientes.
     */
    @Operation(summary = "Listar todos los pacientes", description = "Obtiene una lista de todos los pacientes registrados.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Lista de pacientes obtenida"),
            @ApiResponse(responseCode = "404", description = "No se encontraron pacientes")
    })
    @GetMapping
    public ResponseEntity<List<PacienteResponse>> listarPacientes(){
        List<PacienteResponse> pacientes = pacienteService.listarPacientes();
        return ResponseEntity.ok(pacientes);
    }

    /**
     * Endpoint para eliminar un paciente por su ID.
     */
    @Operation(summary = "Eliminar un paciente", description = "Elimina un paciente del sistema por su ID.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Paciente eliminado exitosamente"),
            @ApiResponse(responseCode = "404", description = "Paciente no encontrado")
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarPacientePorId(@PathVariable Long id){
        pacienteService.eliminarPaciente(id);
        return ResponseEntity.noContent().build();
    }
}
