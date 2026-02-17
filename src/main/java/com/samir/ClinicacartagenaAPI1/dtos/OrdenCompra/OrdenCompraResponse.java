package com.samir.ClinicacartagenaAPI1.dtos.OrdenCompra;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * DTO de respuesta que representa una Orden de Compra.
 * Incluye información financiera, estado del pago y detalles descriptivos del servicio y paciente asociados.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "DTO de respuesta con la información detallada de una orden de compra.")
public class OrdenCompraResponse {

    @Schema(description = "ID único de la orden de compra.", example = "1001")
    private Long id;

    @Schema(description = "Monto total de la compra.", example = "150.00")
    private BigDecimal total;

    @Schema(description = "Estado del pago (true = pagado, false = pendiente).", example = "true")
    private Boolean estadoPago;

    @Schema(description = "Fecha y hora en que se realizó la compra.", example = "2023-10-25T14:30:00")
    private LocalDateTime fechaCompra;

    // --- Campos agregados para enriquecer la respuesta ---

    @Schema(description = "Nombre del servicio adquirido.", example = "Consulta General")
    private String nombreServicio;

    @Schema(description = "Nombre del paciente que realizó la compra.", example = "Juan Pérez")
    private String nombrePaciente;
}
