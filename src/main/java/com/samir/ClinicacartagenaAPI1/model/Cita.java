package com.samir.ClinicacartagenaAPI1.model;

import com.samir.ClinicacartagenaAPI1.enums.EstadoCita;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

/**
 * Entidad que representa una cita médica agendada en la clínica.
 * Contiene información sobre el paciente, el médico, la fecha, el motivo y el estado de la cita.
 */
@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "Representa una cita médica en la clínica")
public class Cita {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Schema(description = "ID único autoincremental de la cita.", example = "1")
    private Long id;

    @Schema(description = "Fecha y hora programada para la cita.", example = "2024-10-28T14:30:00")
    private LocalDateTime fechaHora;

    @Schema(description = "Motivo principal de la consulta del paciente.", example = "Revisión anual")
    private String motivoConsulta;

    @Schema(description = "Observaciones o notas adicionales sobre la cita.", example = "Paciente refiere dolor de cabeza ocasional.")
    private String observaciones;

    @Schema(description = "Nombre del usuario que registró la cita en el sistema.", example = "recepcionista_ana")
    private String creadoPor;

    @Enumerated(EnumType.STRING)
    @Schema(description = "Estado actual de la cita (PROGRAMADA, COMPLETADA, CANCELADA).", example = "PROGRAMADA")
   private EstadoCita estado;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "medico_id", nullable = false)
    @Schema(description = "El médico asignado a la cita.")
    private Medico medico;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "paciente_id", nullable = false)
    @Schema(description = "El paciente que tiene la cita.")
    private Paciente paciente;

    @OneToOne(mappedBy = "cita", cascade = CascadeType.ALL)
    @Schema(description = "La entrada de la historia clínica asociada a esta cita, si ya ha sido generada.")
    private HistoriaClinica historiaClinica;

}
