package com.samir.ClinicacartagenaAPI1.controller;

import com.samir.ClinicacartagenaAPI1.dtos.inventario.CreateInventarioRequest;
import com.samir.ClinicacartagenaAPI1.dtos.inventario.InventarioResponse;
import com.samir.ClinicacartagenaAPI1.service.InventarioService;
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
 * Controlador para la gestión del inventario de medicamentos y suministros.
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/inventarios")
@Tag(name = "Inventario", description = "API para la gestión del inventario")
public class InventarioController {

    private final InventarioService inventarioService;

    /**
     * Endpoint para crear un nuevo item en el inventario.
     */
    @Operation(summary = "Crear un nuevo item de inventario", description = "Crea un nuevo medicamento o suministro en el inventario.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Item creado exitosamente"),
            @ApiResponse(responseCode = "400", description = "Datos de solicitud inválidos")
    })
    @PostMapping
    public ResponseEntity<InventarioResponse> crearInventario(@RequestBody @Valid CreateInventarioRequest inventarioRequest){
        InventarioResponse inventarioCreado = inventarioService.crearInventario(inventarioRequest);
        return ResponseEntity.status(HttpStatus.CREATED).body(inventarioCreado);
    }

    /**
     * Endpoint para actualizar un item existente en el inventario.
     */
    @Operation(summary = "Actualizar un item de inventario", description = "Actualiza los datos de un medicamento o suministro existente.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Item actualizado exitosamente"),
            @ApiResponse(responseCode = "400", description = "Datos de solicitud inválidos"),
            @ApiResponse(responseCode = "404", description = "Item de inventario no encontrado")
    })
    @PutMapping("/{id}")
    public ResponseEntity<InventarioResponse> actualizarInventario
            (@PathVariable Long id, @RequestBody @Valid CreateInventarioRequest inventarioRequest){
        InventarioResponse inventarioActualizado = inventarioService.actualizarInventario(id, inventarioRequest);
        return ResponseEntity.ok(inventarioActualizado);
    }

    /**
     * Endpoint para buscar un item de inventario por su ID.
     */
    @Operation(summary = "Buscar un item de inventario por ID", description = "Obtiene los detalles de un item de inventario específico.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Item encontrado"),
            @ApiResponse(responseCode = "404", description = "Item de inventario no encontrado")
    })
    @GetMapping("/{id}")
    public ResponseEntity<InventarioResponse> buscarInventarioPorId(@PathVariable Long id){
        InventarioResponse inventarioEncontrado = inventarioService.buscarInventarioPorId(id);
        return ResponseEntity.ok(inventarioEncontrado);
    }

    /**
     * Endpoint para listar todos los items del inventario.
     */
    @Operation(summary = "Listar todos los items de inventario", description = "Obtiene una lista de todos los medicamentos y suministros en el inventario.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Lista de inventario obtenida"),
            @ApiResponse(responseCode = "404", description = "No se encontraron items en el inventario")
    })
    @GetMapping
    public ResponseEntity<List<InventarioResponse>> listarInventarios(){
        List<InventarioResponse> inventarios = inventarioService.listarLosInventarios();
        return ResponseEntity.ok(inventarios);
    }

    /**
     * Endpoint para eliminar un item del inventario.
     */
    @Operation(summary = "Eliminar un item de inventario", description = "Elimina un medicamento o suministro del inventario por su ID.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Item eliminado exitosamente"),
            @ApiResponse(responseCode = "400", description = "No se puede eliminar el item porque está asociado a una receta"),
            @ApiResponse(responseCode = "404", description = "Item de inventario no encontrado")
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarInventario(@PathVariable Long id){
        inventarioService.eliminarInventario(id);
        return ResponseEntity.noContent().build();
    }
}
