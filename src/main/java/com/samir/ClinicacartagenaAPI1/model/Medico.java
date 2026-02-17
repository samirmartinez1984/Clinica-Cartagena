package com.samir.ClinicacartagenaAPI1.model;

import com.samir.ClinicacartagenaAPI1.enums.TipoDocumento;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

/**
 * Entidad que representa a un médico que trabaja en la clínica.
 * Contiene su información personal, de contacto y su especialidad.
 */
@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Schema(description = "Representa a un médico de la clínica.")
public class Medico {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Schema(description = "ID único autoincrement del médico.", example = "1")
    private Long id;

    @Schema(description = "Nombre completo del médico.", example = "Dr. Carlos Pérez")
    private String nombre;

    @Schema(description = "Número de documento de identidad del médico.", example = "12345678")
    private String documento;

    @Schema(description = "Especialidad principal del médico.", example = "Cardiología")
    private String especialidad;

    @Schema(description = "Número de teléfono de contacto del médico.", example = "3001234567")
    private String telefono;

    @Schema(description = "Correo electrónico de contacto del médico.", example = "carlos.perez@clinicacg.com")
    private String email;

    @Schema(description = "Dirección de residencia del médico.", example = "Avenida Siempre Viva 742")
    private String direccion;

    @Schema(description = "Indica si el médico está actualmente activo en el sistema.", defaultValue = "true")
    private Boolean activo;

    @Enumerated(EnumType.STRING)
    private TipoDocumento tipoDocumento;

    @OneToOne
    @JoinColumn(name = "usuario_id", nullable = false)
    private Usuario usuario;


    @OneToMany(mappedBy = "medico", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Cita> citas = new ArrayList<>();
}
