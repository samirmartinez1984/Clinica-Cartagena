package com.samir.ClinicacartagenaAPI1.dtos.OrdenCompra;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * DTO utilizado para actualizar la información de una orden de compra existente.
 * Todos los campos son opcionales; solo se actualizarán los valores que no sean nulos.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Datos para modificar una orden de compra existente.")
public class UpdateOrdenCompraRequest {

    @Schema(description = "Nueva fecha de compra (opcional).", example = "2023-11-01T10:00:00")
    private LocalDateTime fechaCompra;

    @Schema(description = "Nuevo monto total de la orden (opcional). Debe ser mayor a cero.", example = "200.00")
    private BigDecimal total;

    @Schema(description = "Nuevo estado de pago (opcional). true = pagado, false = pendiente.", example = "true")
    private Boolean estadoPago;
}
