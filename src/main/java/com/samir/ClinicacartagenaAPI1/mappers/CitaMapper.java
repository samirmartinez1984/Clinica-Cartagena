package com.samir.ClinicacartagenaAPI1.mappers;

import com.samir.ClinicacartagenaAPI1.dtos.cita.CitaResponse;
import com.samir.ClinicacartagenaAPI1.dtos.cita.CreateCitaRequest;
import com.samir.ClinicacartagenaAPI1.model.Cita;
import com.samir.ClinicacartagenaAPI1.model.Medico;
import com.samir.ClinicacartagenaAPI1.model.Paciente;
import org.springframework.stereotype.Component;

@Component
public class CitaMapper {

    /**
     * Convierte un DTO de request a una entidad cita. Nota: este método no guarda
     * en la BD. Solo crea el objeto. Las entidades pacientes y médico deben ser
     * obtenidas en el servicio.
     */
    public Cita toEntity(CreateCitaRequest citaRequest, Medico medico, Paciente paciente) {

        Cita cita = new Cita();
        cita.setFechaHora(citaRequest.getFechaHora());
        cita.setMotivoConsulta(citaRequest.getMotivoConsulta());
        cita.setMedico(medico);
        cita.setPaciente(paciente);
        return cita;
    }
    /**
    * Convierte una entidad Cita a un DTO de respuesta. REQUEST
     */
    public CitaResponse toCitaResponse(Cita cita) {
        CitaResponse citaResponse = new CitaResponse();
        citaResponse.setId(cita.getId());
        citaResponse.setFechaHora(cita.getFechaHora());
        citaResponse.setMotivoConsulta(cita.getMotivoConsulta());
        citaResponse.setObservaciones(cita.getObservaciones());
        citaResponse.setEstado(cita.getEstado());

        if (cita.getPaciente() != null) {
            citaResponse.setNombrePaciente(cita.getPaciente().getNombre());
        }
        if (cita.getMedico() != null) {
            citaResponse.setNombreMedico(cita.getMedico().getNombre());
        }
        if (cita.getHistoriaClinica() != null) {
            citaResponse.setHistoriaClinicaId(cita.getHistoriaClinica().getId());
        }
        return citaResponse;
    }
}
