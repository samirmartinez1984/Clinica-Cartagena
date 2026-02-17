package com.samir.ClinicacartagenaAPI1.model;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * Entidad que representa un ítem o línea específica dentro de una Receta.
 * Cada DetalleReceta corresponde a un medicamento o tratamiento del inventario,
 * con su dosificación, frecuencia, duración y otras indicaciones.
 */
@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "Representa un medicamento específico, su cantidad y dosificación dentro de una receta.")
@Table(name = "detalle_receta")
public class DetalleReceta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Schema(description = "ID único auto incremental del detalle de la receta.", example = "1")
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "receta_id", nullable = false)
    private Receta receta;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "inventario_id", nullable = false)
    @Schema(description = "El medicamento del inventario que se está prescribiendo.")
    private Inventario inventario;

    @Schema(description = "Número de unidades prescritas del medicamento.", example = "30")
    @Column(nullable = false)
    private Integer cantidad;

    @Schema(description = "Dosis prescrita del medicamento (e.g., '500 mg').", example = "500 mg")
    private String dosis;

    @Schema(description = "Frecuencia con la que se debe tomar el medicamento (e.g., 'Cada 8 horas').", example = "Cada 8 horas")
    private String frecuencia;

    @Schema(description = "Duración del tratamiento (e.g., '7 días').", example = "7 días")
    private String duracion;

    @Schema(description = "Indicaciones adicionales para el paciente (e.g., 'Tomar después de las comidas').", example = "Tomar después de las comidas.")
    private String indicaciones;

    @Schema(description = "Indica si este ítem de la receta está activo (true) o ha sido anulado (false).", defaultValue = "true")
    private Boolean activa = true;

}
