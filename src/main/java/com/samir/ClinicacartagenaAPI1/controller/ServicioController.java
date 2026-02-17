package com.samir.ClinicacartagenaAPI1.controller;

import com.samir.ClinicacartagenaAPI1.dtos.servicio.CreateServicioRequest;
import com.samir.ClinicacartagenaAPI1.dtos.servicio.ServicioResponse;
import com.samir.ClinicacartagenaAPI1.service.ServicioService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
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
 * Controlador REST para la gestión de Servicios Médicos.
 * Proporciona endpoints para crear, listar, buscar, actualizar y desactivar servicios.
 */
@RestController
@RequestMapping("/api/servicios")
@Tag(name = "Servicios", description = "API para la gestión del catálogo de servicios médicos")
@RequiredArgsConstructor
public class ServicioController {

    private final ServicioService servicioService;

    /**
     * Crea un nuevo servicio médico en el sistema.
     *
     * @param servicioRequest DTO con la información del servicio a crear.
     * @return El servicio creado con su ID asignado.
     */
    @Operation(summary = "Crear un nuevo servicio", description = "Registra un nuevo servicio médico en el catálogo.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Servicio creado exitosamente",
                    content = @Content(schema = @Schema(implementation = ServicioResponse.class))),
            @ApiResponse(responseCode = "400", description = "Datos inválidos o nombre duplicado")
    })
    @PostMapping
    public ResponseEntity<ServicioResponse> crearServicio(@RequestBody @Valid CreateServicioRequest servicioRequest) {
        ServicioResponse servicioCreado = servicioService.crearServicio(servicioRequest);
        return ResponseEntity.status(HttpStatus.CREATED).body(servicioCreado);
    }

    /**
     * Actualiza la información de un servicio existente.
     *
     * @param id ID del servicio a actualizar.
     * @param servicioRequest DTO con los nuevos datos.
     * @return El servicio actualizado.
     */
    @Operation(summary = "Actualizar servicio", description = "Modifica los datos de un servicio médico existente.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Servicio actualizado exitosamente"),
            @ApiResponse(responseCode = "404", description = "Servicio no encontrado"),
            @ApiResponse(responseCode = "400", description = "Datos inválidos")
    })
    @PutMapping("/{id}")
    public ResponseEntity<ServicioResponse> actualizarServicio(
            @Parameter(description = "ID del servicio a actualizar") @PathVariable Long id,
            @RequestBody @Valid CreateServicioRequest servicioRequest) {
        ServicioResponse servicioActualizado = servicioService.actualizarServicio(id, servicioRequest);
        return ResponseEntity.ok(servicioActualizado);
    }

    /**
     * Obtiene la lista de todos los servicios médicos.
     *
     * @return Lista de servicios.
     */
    @Operation(summary = "Listar servicios", description = "Obtiene el catálogo completo de servicios médicos.")
    @ApiResponse(responseCode = "200", description = "Lista de servicios recuperada exitosamente")
    @GetMapping
    public ResponseEntity<List<ServicioResponse>> listarServicios() {
        List<ServicioResponse> servicios = servicioService.listarServicios();
        return ResponseEntity.ok(servicios);
    }

    /**
     * Busca un servicio específico por su ID.
     *
     * @param id ID del servicio.
     * @return El servicio encontrado.
     */
    @Operation(summary = "Buscar servicio por ID", description = "Obtiene los detalles de un servicio específico.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Servicio encontrado"),
            @ApiResponse(responseCode = "404", description = "Servicio no encontrado")
    })
    @GetMapping("/{id}")
    public ResponseEntity<ServicioResponse> buscarServicioPorId(
            @Parameter(description = "ID del servicio a buscar") @PathVariable Long id) {
        ServicioResponse servicioEncontrado = servicioService.buscarServicioPorId(id);
        return ResponseEntity.ok(servicioEncontrado);
    }

    /**
     * Desactiva (elimina lógicamente) un servicio médico.
     *
     * @param id ID del servicio a desactivar.
     * @return El servicio con su estado actualizado a inactivo.
     */
    @Operation(summary = "Desactivar servicio", description = "Inhabilita un servicio médico (borrado lógico).")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Servicio desactivado exitosamente"),
            @ApiResponse(responseCode = "404", description = "Servicio no encontrado")
    })
    @DeleteMapping("/{id}") // Cambiado de @GetMapping a @DeleteMapping para evitar conflicto y seguir estándares REST
    public ResponseEntity<ServicioResponse> desactivarServicio(
            @Parameter(description = "ID del servicio a desactivar") @PathVariable Long id) {
        ServicioResponse servicioDesactivado = servicioService.desactivarServicio(id);
        return ResponseEntity.ok(servicioDesactivado);
    }
}
