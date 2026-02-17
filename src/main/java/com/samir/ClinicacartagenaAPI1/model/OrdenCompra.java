package com.samir.ClinicacartagenaAPI1.model;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Entidad que representa una orden de compra o factura generada para un paciente
 * por la adquisición de un servicio médico.
 */
@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Representa una transacción de compra de un servicio médico por parte de un paciente.")
public class OrdenCompra {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Schema(description = "ID único autoincremental de la orden de compra.", example = "1001")
    private Long id;

    @Schema(description = "Fecha y hora en que se generó la orden.", example = "2023-10-25T14:30:00")
    @Column(nullable = false)
    private LocalDateTime fechaCompra;

    @Schema(description = "Indica si la orden ha sido pagada (true) o está pendiente (false).", example = "false")
    @Column(name = "estado_pago", nullable = false)
    private Boolean estadoPago = false;

    @Schema(description = "Monto total de la orden.", example = "150.00")
    @Column(nullable = false)
    private BigDecimal total;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "servicio_id", nullable = false)
    @Schema(description = "El servicio médico que se está facturando.")
    private Servicio servicio;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "paciente_id", nullable = false)
    @Schema(description = "El paciente que adquiere el servicio.")
    private Paciente paciente;

}
