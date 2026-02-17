package com.samir.ClinicacartagenaAPI1.dtos.OrdenCompra;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

/**
 * DTO utilizado para solicitar la creación de una nueva orden de compra.
 * Contiene los identificadores necesarios para vincular la compra con un paciente y un servicio.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Datos requeridos para generar una nueva orden de compra.")
public class CreateOrdenCompraRequest {

    @NotNull(message = "El ID del paciente es obligatorio.")
    @Schema(description = "ID único del paciente que realiza la compra.", example = "10")
    private Long pacienteId;

    @NotNull(message = "El ID del servicio es obligatorio.")
    @Schema(description = "ID único del servicio médico que se desea adquirir.", example = "5")
    private Long servicioId;

    @Schema(description = "Monto total de la compra. Nota: Este valor puede ser recalculado por el servidor basado en el precio actual del servicio.", example = "150.00")
    private BigDecimal total;

    @Schema(description = "Estado inicial del pago. Por defecto se crea como falso (pendiente).", example = "false")
    private Boolean estadoPago;
}
