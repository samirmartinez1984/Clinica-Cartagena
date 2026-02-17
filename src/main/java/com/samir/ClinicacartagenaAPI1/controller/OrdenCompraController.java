package com.samir.ClinicacartagenaAPI1.controller;

import com.samir.ClinicacartagenaAPI1.dtos.OrdenCompra.CreateOrdenCompraRequest;
import com.samir.ClinicacartagenaAPI1.dtos.OrdenCompra.OrdenCompraResponse;
import com.samir.ClinicacartagenaAPI1.dtos.OrdenCompra.UpdateOrdenCompraRequest;
import com.samir.ClinicacartagenaAPI1.service.OrdenCompraService;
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
 * Controlador REST para la gestión de Órdenes de Compra.
 * Permite crear, actualizar, listar, buscar y confirmar pagos de órdenes de compra.
 */
@RestController
@RequestMapping("/api/orden")
@Tag(name = "Ordenes de Compra", description = "API para la gestión de transacciones y facturación de servicios")
@RequiredArgsConstructor
public class OrdenCompraController {

    private final OrdenCompraService ordenCompraService;

    /**
     * Crea una nueva orden de compra.
     *
     * @param ordenCompraRequest DTO con la información de la orden a crear.
     * @return La orden de compra creada.
     */
    @Operation(summary = "Crear orden de compra", description = "Genera una nueva orden de compra para un paciente y un servicio.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Orden creada exitosamente",
                    content = @Content(schema = @Schema(implementation = OrdenCompraResponse.class))),
            @ApiResponse(responseCode = "400", description = "Datos inválidos (servicio inactivo, paciente no existe)"),
            @ApiResponse(responseCode = "404", description = "Recurso no encontrado")
    })
    @PostMapping
    public ResponseEntity<OrdenCompraResponse> crearOrdenCompra(@RequestBody @Valid CreateOrdenCompraRequest ordenCompraRequest){
        OrdenCompraResponse ordenCompraCreada = ordenCompraService.crearOrdenCompra(ordenCompraRequest);
        return ResponseEntity.status(HttpStatus.CREATED).body(ordenCompraCreada);
    }

    /**
     * Actualiza una orden de compra existente.
     *
     * @param id ID de la orden a actualizar.
     * @param ordenCompraRequest DTO con los nuevos datos.
     * @return La orden de compra actualizada.
     */
    @Operation(summary = "Actualizar orden", description = "Modifica los datos de una orden de compra existente (fecha, total, estado).")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Orden actualizada exitosamente"),
            @ApiResponse(responseCode = "404", description = "Orden no encontrada"),
            @ApiResponse(responseCode = "400", description = "Datos inválidos (total negativo)")
    })
    @PutMapping("/{id}")
    public ResponseEntity<OrdenCompraResponse> actualizarOrdenCompra(
            @Parameter(description = "ID de la orden a actualizar") @PathVariable Long id,
            @RequestBody @Valid UpdateOrdenCompraRequest ordenCompraRequest){
        OrdenCompraResponse ordenCompraActualizada = ordenCompraService.actualizarOrdenCompra(id, ordenCompraRequest);
        return ResponseEntity.ok(ordenCompraActualizada);
    }

    /**
     * Lista todas las órdenes de compra.
     *
     * @return Lista de órdenes de compra.
     */
    @Operation(summary = "Listar todas las órdenes", description = "Obtiene el historial completo de órdenes de compra.")
    @ApiResponse(responseCode = "200", description = "Lista recuperada exitosamente")
    @GetMapping
    public ResponseEntity<List<OrdenCompraResponse>> listarOrdenCompra(){
        List<OrdenCompraResponse> ordenesCompra = ordenCompraService.listarOrdenes();
        return ResponseEntity.ok(ordenesCompra);
    }

    /**
     * Lista las órdenes de compra de un paciente específico.
     *
     * @param pacienteId ID del paciente.
     * @return Lista de órdenes del paciente.
     */
    @Operation(summary = "Listar órdenes por paciente", description = "Obtiene el historial de compras de un paciente específico.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Lista recuperada exitosamente"),
            @ApiResponse(responseCode = "404", description = "Paciente no encontrado o sin compras")
    })
    @GetMapping("/paciente/{pacienteId}")
    public ResponseEntity<List<OrdenCompraResponse>> listarOrdenCompraPorPaciente(
            @Parameter(description = "ID del paciente") @PathVariable Long pacienteId){
        List<OrdenCompraResponse> ordenesCompra = ordenCompraService.listarOrdenesPorPaciente(pacienteId);
        return ResponseEntity.ok(ordenesCompra);
    }

    /**
     * Busca una orden de compra por su ID.
     *
     * @param id ID de la orden.
     * @return La orden encontrada.
     */
    @Operation(summary = "Buscar orden por ID", description = "Obtiene los detalles de una orden de compra específica.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Orden encontrada"),
            @ApiResponse(responseCode = "404", description = "Orden no encontrada")
    })
    @GetMapping("/{id}")
    public ResponseEntity<OrdenCompraResponse> buscarOrdenCompraPorId(
            @Parameter(description = "ID de la orden a buscar") @PathVariable Long id) {
        OrdenCompraResponse ordenCompraEncontrada = ordenCompraService.buscarOrdenPorId(id);
        return ResponseEntity.ok(ordenCompraEncontrada);
    }

    /**
     * Confirma el pago de una orden de compra.
     *
     * @param id ID de la orden a confirmar.
     * @return La orden con estado de pago actualizado.
     */
    @Operation(summary = "Confirmar pago", description = "Marca una orden de compra como pagada.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Pago confirmado exitosamente"),
            @ApiResponse(responseCode = "404", description = "Orden no encontrada")
    })
    @PutMapping("/confirmar/{id}")
    public ResponseEntity<OrdenCompraResponse> confirmarPago(
            @Parameter(description = "ID de la orden a confirmar") @PathVariable Long id) {
        OrdenCompraResponse ordenCompraConfirmada = ordenCompraService.confirmarOrden(id);
        return ResponseEntity.ok(ordenCompraConfirmada);
    }
}
