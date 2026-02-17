package com.samir.ClinicacartagenaAPI1.controller;

import com.samir.ClinicacartagenaAPI1.dtos.receta.CreateRecetaRequest;
import com.samir.ClinicacartagenaAPI1.dtos.receta.RecetaResponse;
import com.samir.ClinicacartagenaAPI1.service.RecetaService;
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

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/recetas")
@Tag(name = "Recetas", description = "API para la gestión de recetas médicas")
public class RecetaController {

    private final RecetaService recetaService;

    @Operation(summary = "Crear una nueva receta", description = "Crea una nueva receta médica y descuenta el stock de los medicamentos correspondientes.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Receta creada exitosamente"),
            @ApiResponse(responseCode = "400", description = "Datos de solicitud inválidos (ej. stock insuficiente)"),
            @ApiResponse(responseCode = "404", description = "Historia clínica o medicamento no encontrado")
    })
    @PostMapping
    public ResponseEntity<RecetaResponse> crearReceta(@Valid @RequestBody CreateRecetaRequest recetaRequest){
        RecetaResponse recetaCreada = recetaService.crearReceta(recetaRequest);
        return ResponseEntity.status(HttpStatus.CREATED).body(recetaCreada);
    }

    @Operation(summary = "Actualizar una receta existente", description = "Actualiza una receta, reponiendo el stock original y descontando el nuevo.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Receta actualizada exitosamente"),
            @ApiResponse(responseCode = "400", description = "Datos de solicitud inválidos"),
            @ApiResponse(responseCode = "404", description = "Receta, historia clínica o medicamento no encontrado")
    })
    @PutMapping("/{id}")
    public ResponseEntity<RecetaResponse> actualizarReceta(@PathVariable Long id, @Valid @RequestBody CreateRecetaRequest recetaRequest){
        RecetaResponse recetaActualizada = recetaService.actualizarReceta(recetaRequest, id);
        return ResponseEntity.ok(recetaActualizada);
    }

    @Operation(summary = "Buscar una receta por ID", description = "Obtiene los detalles de una receta específica por su ID.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Receta encontrada"),
            @ApiResponse(responseCode = "404", description = "Receta no encontrada")
    })
    @GetMapping("/{id}")
    public ResponseEntity<RecetaResponse> buscarRecetaPorId(@PathVariable Long id){
        RecetaResponse recetaEncontrada = recetaService.buscarRecetaPorId(id);
        return ResponseEntity.ok(recetaEncontrada);
    }

    @Operation(summary = "Listar todas las recetas", description = "Obtiene una lista de todas las recetas registradas en el sistema.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Lista de recetas obtenida"),
            @ApiResponse(responseCode = "404", description = "No se encontraron recetas")
    })
    @GetMapping
    public ResponseEntity<List<RecetaResponse>> listarTodasLasRecetas(){
        List<RecetaResponse> recetas = recetaService.listarRecetas();
        return ResponseEntity.ok(recetas);
    }

    @Operation(summary = "Anular una receta", description = "Anula una receta existente, la marca como inactiva y repone el stock de sus medicamentos.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Receta anulada exitosamente"),
            @ApiResponse(responseCode = "400", description = "La receta ya ha sido anulada"),
            @ApiResponse(responseCode = "404", description = "Receta no encontrada")
    })
    @PutMapping("/{id}/anular")
    public ResponseEntity<Void> anularReceta(@PathVariable Long id){
        recetaService.anularReceta(id);
        return ResponseEntity.noContent().build();
    }
}
