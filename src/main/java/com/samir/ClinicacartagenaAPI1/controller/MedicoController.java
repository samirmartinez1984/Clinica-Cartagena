package com.samir.ClinicacartagenaAPI1.controller;

import com.samir.ClinicacartagenaAPI1.dtos.medico.CreateMedicoRequest;
import com.samir.ClinicacartagenaAPI1.dtos.medico.MedicoResponse;
import com.samir.ClinicacartagenaAPI1.service.MedicoService;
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
 * Controlador para la gestión de Médicos.
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/medicos")
@Tag(name = "Médicos", description = "API para la gestión de médicos")
public class MedicoController {

    private final MedicoService medicoService;

    /**
     * Endpoint para crear un nuevo médico.
     */
    @Operation(summary = "Crear un nuevo médico", description = "Registra un nuevo médico en el sistema.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Médico creado exitosamente"),
            @ApiResponse(responseCode = "400", description = "Datos de solicitud inválidos (ej. email o teléfono ya existen)")
    })
    @PostMapping
    public ResponseEntity<MedicoResponse> crearMedico(@RequestBody @Valid CreateMedicoRequest medicoRequest){
        MedicoResponse medicoCreado = medicoService.crearMedico(medicoRequest);
        return ResponseEntity.status(HttpStatus.CREATED).body(medicoCreado);
    }

    /**
     * Endpoint para actualizar un médico existente.
     */
    @Operation(summary = "Actualizar un médico", description = "Actualiza los datos de un médico existente por su ID.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Médico actualizado exitosamente"),
            @ApiResponse(responseCode = "400", description = "Datos de solicitud inválidos"),
            @ApiResponse(responseCode = "404", description = "Médico no encontrado")
    })
    @PutMapping("/{id}")
    public ResponseEntity<MedicoResponse> actualizarMedico(@PathVariable Long id,
                                                           @RequestBody @Valid CreateMedicoRequest medicoRequest){
        MedicoResponse medicoActualizado = medicoService.actualizarMedico(id, medicoRequest);
        return ResponseEntity.ok(medicoActualizado);
    }

    /**
     * Endpoint para listar todos los médicos.
     */
    @Operation(summary = "Listar todos los médicos", description = "Obtiene una lista de todos los médicos registrados.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Lista de médicos obtenida"),
            @ApiResponse(responseCode = "404", description = "No se encontraron médicos")
    })
    @GetMapping
    public ResponseEntity<List<MedicoResponse>> listarTodosLosMedicos(){
        List<MedicoResponse> medicos = medicoService.listarMedicos();
        return ResponseEntity.ok(medicos);
    }

    /**
     * Endpoint para buscar un médico por su ID.
     */
    @Operation(summary = "Buscar médico por ID", description = "Obtiene los detalles de un médico específico por su ID.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Médico encontrado"),
            @ApiResponse(responseCode = "404", description = "Médico no encontrado")
    })
    @GetMapping("/{id}")
    public ResponseEntity<MedicoResponse> buscarMedicoPorId(@PathVariable Long id){
        MedicoResponse medicoBuscado = medicoService.buscarMedicoPorId(id);
        return ResponseEntity.ok(medicoBuscado);
    }

    /**
     * Endpoint para eliminar un médico por su ID.
     */
    @Operation(summary = "Eliminar un médico", description = "Elimina un médico del sistema por su ID.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Médico eliminado exitosamente"),
            @ApiResponse(responseCode = "404", description = "Médico no encontrado")
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarMedico(@PathVariable Long id){
        medicoService.eliminarMedico(id);
        return ResponseEntity.noContent().build();
    }
}
