package com.samir.ClinicacartagenaAPI1.model;

import com.samir.ClinicacartagenaAPI1.enums.CategoriaServicio;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

/**
 * Entidad que representa un servicio médico ofrecido por la clínica.
 * Puede ser una consulta, un examen o un procedimiento, y tiene un precio asociado.
 */
@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Representa un servicio médico disponible en el catálogo de la clínica.")
public class Servicio {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Schema(description = "ID único autoincremental del servicio.", example = "1")
    private Long id;

    @Schema(description = "Nombre del servicio médico.", example = "Consulta General")
    @Column(nullable = false)
    private String nombreServicio;

    @Schema(description = "Descripción detallada del servicio.", example = "Evaluación médica básica para pacientes nuevos.")
    private String descripcion;

    @Schema(description = "Precio unitario del servicio.", example = "50.00")
    @Column(nullable = false)
    private Double precio;

    @Schema(description = "Indica si el servicio está activo y disponible para ser ordenado.", defaultValue = "true")
    private Boolean activo = true;

    @Enumerated(EnumType.STRING)
    @Schema(description = "Categoría a la que pertenece el servicio.", example = "CONSULTA_EXTERNA")
    @Column(nullable = false)
    private CategoriaServicio categoria;

    @OneToMany(mappedBy = "servicio", cascade = CascadeType.ALL, orphanRemoval = true)
    @Schema(description = "Lista de órdenes de compra que han solicitado este servicio.")
    private List<OrdenCompra> ordenesCompra = new ArrayList<>();
}
