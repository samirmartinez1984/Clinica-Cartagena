package com.samir.ClinicacartagenaAPI1.model;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Entidad que representa un item en el inventario de medicamentos de la clínica.
 * Controla el stock, fechas de vencimiento y otra información relevante de cada medicamento.
 */
@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "Representa un medicamento o insumo en el inventario de la clínica.")
public class Inventario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Schema(description = "ID único autoincrement del item de inventario.", example = "1")
    private Long id;

    @Schema(description = "Nombre comercial o genérico del medicamento.", example = "Paracetamol")
    @Column(nullable = false)
    private String nombreMedicamento;

    @Schema(description = "Presentación del medicamento (ej. tabletas, jarabe, etc.).", example = "Tabletas 500mg")
    private String presentacion;

    @Schema(description = "Cantidad actual de unidades disponibles en stock.", example = "100")
    @Column(nullable = false)
    private Integer cantidadDisponible;

    @Schema(description = "Nivel mínimo de stock antes de generar una alerta de reabastecimiento.", example = "20")
    private Integer cantidadMinima;

    @Schema(description = "Fecha en que el lote actual del medicamento ingresó al inventario.", example = "2023-01-15")
    private LocalDate fechaIngreso;

    @Schema(description = "Fecha de vencimiento del lote actual del medicamento.", example = "2025-12-31")
    private LocalDate fechaVencimiento;

    @Schema(description = "Observaciones o notas adicionales sobre el medicamento o su almacenamiento.")
    private String observaciones;

    @OneToMany(mappedBy = "inventario", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<DetalleReceta> detalleRecetas = new ArrayList<>();
}
