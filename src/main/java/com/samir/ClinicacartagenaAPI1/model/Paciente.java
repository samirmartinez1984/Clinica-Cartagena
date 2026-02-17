package com.samir.ClinicacartagenaAPI1.model;

import com.samir.ClinicacartagenaAPI1.enums.Genero;
import com.samir.ClinicacartagenaAPI1.enums.TipoDocumento;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Entidad que representa a un paciente de la clínica.
 * Almacena la información demográfica, de contacto, historial de citas y compras.
 * Está asociado a una cuenta de Usuario para el acceso al sistema.
 */
@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Schema(description = "Representa a un paciente registrado en la clínica.")
@Table(name = "paciente")
public class Paciente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Schema(description = "ID único autoincremental del paciente.", example = "1")
    private Long id;

    @Schema(description = "Nombre completo del paciente.", example = "Ana María López")
    private String nombre;

    @Schema(description = "Número de documento de identidad del paciente.", example = "1029384756")
    @Column(unique = true, nullable = false)
    private String documento;

    @Schema(description = "Fecha de nacimiento del paciente.", example = "1985-05-20")
    private LocalDate fechaNacimiento;

    @Schema(description = "Número de teléfono de contacto del paciente.", example = "3109876543")
    private String telefono;

    @Schema(description = "Correo electrónico de contacto del paciente (debe coincidir con el de su cuenta de usuario).", example = "ana.lopez@email.com")
    @Column(unique = true)
    private String email;

    @Schema(description = "Dirección de residencia del paciente.", example = "Carrera 10 #20-30, Cartagena")
    private String direccion;

    @Schema(description = "Fecha y hora en que el paciente fue registrado en el sistema.")
    private LocalDateTime fechaRegistro;

    @Schema(description = "Indica si el paciente está activo en el sistema.", defaultValue = "true")
    private Boolean activo;

    @Enumerated(EnumType.STRING)
    @Schema(description = "Tipo de documento de identidad del paciente.", example = "CC")
    private TipoDocumento tipoDocumento;

    @Enumerated(EnumType.STRING)
    @Schema(description = "Género del paciente.", example = "FEMENINO")
    private Genero sexo;

    @OneToMany(mappedBy = "paciente", cascade = CascadeType.ALL, orphanRemoval = true)
    @Schema(description = "Historial de citas médicas del paciente.")
    private List<Cita> citas = new ArrayList<>();

    /**
     * Relación uno a uno con la entidad Usuario.
     * Este es el lado dueño de la relación y contiene la clave foránea 'usuario_id'.
     */
    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "usuario_id", referencedColumnName = "id")
    @Schema(description = "Cuenta de usuario asociada para autenticación en el sistema.")
    private Usuario usuario;

    @OneToMany(mappedBy = "paciente", cascade = CascadeType.ALL, orphanRemoval = true)
    @Schema(description = "Historial de órdenes de compra o facturas generadas para este paciente.")
    private List<OrdenCompra> ordenesCompra = new ArrayList<>();

}
