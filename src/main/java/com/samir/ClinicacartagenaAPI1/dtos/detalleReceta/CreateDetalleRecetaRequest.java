package com.samir.ClinicacartagenaAPI1.dtos.detalleReceta;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * DTO para representar un medicamento específico dentro de una solicitud de creación de receta.
 * Cada instancia de este DTO corresponde a una línea en la prescripción.
 */
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@NotEmpty
@Schema(description = "Representa un medicamento y su cantidad en una solicitud de receta.")
public class CreateDetalleRecetaRequest {

    @NotNull(message = "El ID del item de inventario (medicamento) no puede ser nulo.")
    @Schema(description = "ID del medicamento en el inventario.", example = "10")
    private Long inventarioId;

    @NotNull(message = "La cantidad recetada no puede ser nula.")
    @Min(value = 1, message = "La cantidad debe ser como mínimo 1.")
    @Schema(description = "Número de unidades del medicamento a prescribir.", example = "30")
    private Integer cantidad;
}
