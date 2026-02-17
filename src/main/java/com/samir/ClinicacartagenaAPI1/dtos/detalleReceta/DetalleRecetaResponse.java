package com.samir.ClinicacartagenaAPI1.dtos.detalleReceta;

import com.samir.ClinicacartagenaAPI1.dtos.inventario.InventarioResponse;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * DTO para representar la respuesta de un medicamento específico dentro de una receta.
 * Incluye la información completa del medicamento prescrito.
 */
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "Representa un medicamento prescrito y su cantidad en una respuesta de receta.")
public class DetalleRecetaResponse {

    @Schema(description = "ID único del detalle de la receta.", example = "45")
    private Long id;

    @Schema(description = "Número de unidades prescritas del medicamento.", example = "30")
    private Integer cantidad;

    @Schema(description = "Información detallada del medicamento prescrito desde el inventario.")
    private InventarioResponse inventario;
}
