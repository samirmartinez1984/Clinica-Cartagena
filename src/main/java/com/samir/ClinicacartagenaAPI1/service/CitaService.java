package com.samir.ClinicacartagenaAPI1.service;

import com.samir.ClinicacartagenaAPI1.dtos.cita.CitaResponse;
import com.samir.ClinicacartagenaAPI1.dtos.cita.CreateCitaRequest;
import com.samir.ClinicacartagenaAPI1.enums.EstadoCita;
import com.samir.ClinicacartagenaAPI1.exceptiones.DatosInvalidosException;
import com.samir.ClinicacartagenaAPI1.exceptiones.RecursoNoEncontradoExcepcion;
import com.samir.ClinicacartagenaAPI1.mappers.CitaMapper;
import com.samir.ClinicacartagenaAPI1.model.Cita;
import com.samir.ClinicacartagenaAPI1.model.Medico;
import com.samir.ClinicacartagenaAPI1.model.Paciente;
import com.samir.ClinicacartagenaAPI1.repository.CitaRepository;
import com.samir.ClinicacartagenaAPI1.repository.MedicoRepository;
import com.samir.ClinicacartagenaAPI1.repository.PacienteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Servicio para gestionar la lógica de negocio relacionada con las citas médicas.
 * Proporciona métodos para crear, actualizar, listar y eliminar citas.
 */
@Service
@RequiredArgsConstructor
public class CitaService {

    /**
     * Inyeccion de dependencias necesarias en el citaService.
     */
    private final CitaRepository citaRepository;
    private final PacienteRepository pacienteRepository;
    private final MedicoRepository medicoRepository;
    private final CitaMapper citaMapper;

    /**
     * Crea una nueva cita médica en el sistema.
     * Válida la existencia del paciente y del médico, y comprueba que no haya conflictos de horario para el médico.
     *
     * @param citaRequest El DTO con los datos para crear la nueva cita.
     * @return Un DTO CitaResponse que representa a la cita recién creada.
     * @throws RecursoNoEncontradoExcepcion si el paciente o el médico no existen.
     * @throws DatosInvalidosException si el médico ya tiene una cita en el horario especificado.
     */
    @Transactional
    public CitaResponse crearCitaMedica(CreateCitaRequest citaRequest) {

        Paciente paciente = pacienteRepository.findById(citaRequest.getPacienteId())
                .orElseThrow(() -> new RecursoNoEncontradoExcepcion
                        ("El paciente no existe con el ID" + citaRequest.getPacienteId()));

        Medico medico = medicoRepository.findById(citaRequest.getMedicoId())
                .orElseThrow(() -> new RecursoNoEncontradoExcepcion
                        ("El medico no existe con el ID" + citaRequest.getMedicoId()));

        if (citaRepository.existsByMedicoIdAndFechaHora( citaRequest.getMedicoId(), citaRequest.getFechaHora())) {
            throw new DatosInvalidosException("El medico ya tiene una cita programada en ese horario");
        }
        /*
          1. Se convierte de DTO a entidad
          2. Se asigna el estado programada a la cita por defecto desde el backend.
          3. Sé gurda la cita creada en la BD.
          4. Se retorna la cita guardada convertida en DTO cita responsé
         */
        Cita cita = citaMapper.toEntity(citaRequest, medico, paciente);
        cita.setEstado(EstadoCita.PROGRAMADA);
        Cita citaCreada = citaRepository.save(cita);
        return citaMapper.toCitaResponse(citaCreada);
    }

    /**
     * Actualiza una cita médica existente.
     * Permite cambiar la fecha, hora, médico y paciente de una cita que esté en estado 'PROGRAMADA'.
     *
     * @param citaId El ID de la cita a actualizar.
     * @param citaRequest El DTO con los nuevos datos para la cita.
     * @return Un DTO CitaResponse que representa a la cita con sus datos actualizados.
     * @throws RecursoNoEncontradoExcepcion si la cita, el paciente o el médico no existen.
     * @throws DatosInvalidosException si la cita no está en estado 'PROGRAMADA' o si hay un conflicto de horario.
     */
    @Transactional
    public CitaResponse actualizarCitaMedica(Long citaId, CreateCitaRequest citaRequest) {

        Cita citaExistente = citaRepository.findById(citaId)
                .orElseThrow(() -> new RecursoNoEncontradoExcepcion
                        ("La cita no existe con el ID " + citaId));

        if (citaExistente.getEstado() != EstadoCita.PROGRAMADA) {
            throw new DatosInvalidosException("La cita no esta programada");
        }

        Paciente paciente = pacienteRepository.findById(citaRequest.getPacienteId())
                .orElseThrow(() -> new RecursoNoEncontradoExcepcion
                        ("El paciente no existe con el ID " + citaRequest.getPacienteId()));

        Medico medico = medicoRepository.findById(citaRequest.getMedicoId())
                .orElseThrow(() -> new RecursoNoEncontradoExcepcion
                        ("El medico no existe con el ID " + citaRequest.getMedicoId()));

        if (citaRepository.existsByMedicoIdAndFechaHora( citaRequest.getMedicoId(), citaRequest.getFechaHora())) {
            throw new DatosInvalidosException("El medico ya tiene una cita en este horario");
        }
        // Se actualizan los campos del DTO permitidos.
        citaExistente.setFechaHora(citaRequest.getFechaHora());
        citaExistente.setMotivoConsulta(citaExistente.getMotivoConsulta());
        citaExistente.setMedico(medico);
        citaExistente.setPaciente(paciente);

        // se guarda la cita actualizada en BD.
        Cita citaActualizada = citaRepository.save(citaExistente);

        // se convierte a una respuesta DTO
        return citaMapper.toCitaResponse(citaActualizada);
    }

    /**
     * Obtiene una lista de todas las citas registradas en el sistema.
     *
     * @return Una lista de DTOs CitaResponse.
     * @throws RecursoNoEncontradoExcepcion si no hay citas registradas en la base de datos.
     */
    @Transactional(readOnly = true)
    public List<CitaResponse>listarTodasLasCitas() {
        List<Cita> citas = citaRepository.findAll();
        if (citas.isEmpty()) {
            throw new RecursoNoEncontradoExcepcion("La lista de citas no puede estar vacia");
        }
        return citas.stream().map(citaMapper::toCitaResponse)
                .collect(Collectors.toList());
    }

    /**
     * Elimina una cita médica del sistema por su ID.
     * Primero verifica que la cita exista antes de proceder con la eliminación.
     *
     * @param citaId El ID de la cita a eliminar.
     * @throws RecursoNoEncontradoExcepcion si no se encuentra ninguna cita con el ID proporcionado.
     */
    @Transactional
    public void eliminarCitaMedica(Long citaId){
        Cita citaExistente = citaRepository.findById(citaId)
                .orElseThrow(() -> new RecursoNoEncontradoExcepcion
                        ("La cita no se encuentra con el ID " + citaId));
        citaRepository.deleteById(citaId);
    }

    /**
     * Busca y obtiene una cita por su ID.
     *
     * @param citaId El ID de la cita a buscar.
     * @return Un DTO CitaResponse con los datos de la cita encontrada.
     * @throws RecursoNoEncontradoExcepcion si no se encuentra ninguna cita con el ID proporcionado.
     */
    @Transactional(readOnly = true)
    public CitaResponse buscarCitaPorId(Long citaId){
        Cita citaEncontrada = citaRepository.findById(citaId)
                .orElseThrow(() -> new RecursoNoEncontradoExcepcion
                        ("La cita no existe con el ID " + citaId));
        return citaMapper.toCitaResponse(citaEncontrada);
    }
}
