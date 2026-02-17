package com.samir.ClinicacartagenaAPI1.service;

import com.samir.ClinicacartagenaAPI1.dtos.historiaClinica.CreateHistoriaClinicaRequest;
import com.samir.ClinicacartagenaAPI1.dtos.historiaClinica.HistoriaClinicaResponse;
import com.samir.ClinicacartagenaAPI1.exceptiones.DatosInvalidosException;
import com.samir.ClinicacartagenaAPI1.exceptiones.RecursoNoEncontradoExcepcion;
import com.samir.ClinicacartagenaAPI1.mappers.HistoriaClinicaMapper;
import com.samir.ClinicacartagenaAPI1.model.Cita;
import com.samir.ClinicacartagenaAPI1.model.HistoriaClinica;
import com.samir.ClinicacartagenaAPI1.repository.CitaRepository;
import com.samir.ClinicacartagenaAPI1.repository.HistoriaClinicaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Servicio para gestionar la lógica de negocio relacionada con las historias clínicas.
 * Proporciona métodos para crear, actualizar, listar y eliminar historias clínicas.
 */
@Service
@RequiredArgsConstructor
public class HistoriaClinicaService {

    /**
     * Inyección de dependencias necesarias para el servicio.
     */
    private final HistoriaClinicaRepository historiaClinicaRepository;
    private final HistoriaClinicaMapper historiaClinicaMapper;
    private final CitaRepository citaRepository;

    /**
     * Crea una nueva entrada en la historia clínica asociada a una cita.
     * Válida que la cita exista y que no tenga ya una historia clínica asociada.
     *
     * @param historiaClinicaRequest El DTO con los datos para crear la nueva historia clínica.
     * @return Un DTO HistoriaClinicaResponse que representa la historia clínica recién creada.
     * @throws RecursoNoEncontradoExcepcion si la cita asociada no existe.
     * @throws DatosInvalidosException si ya existe una historia clínica para la cita proporcionada.
     */
    @Transactional
    public HistoriaClinicaResponse crearHistoriaClinica(CreateHistoriaClinicaRequest historiaClinicaRequest){
        Cita citaExistente = citaRepository.findById(historiaClinicaRequest.getCitaId())
                .orElseThrow(() -> new RecursoNoEncontradoExcepcion
                        ("La cita no existe con el id " + historiaClinicaRequest.getCitaId()));

        if (historiaClinicaRepository.existsByCitaId(historiaClinicaRequest.getCitaId())){
            throw new DatosInvalidosException("Ya existe una historia clínica asociada a esta cita ");
        }
        HistoriaClinica historiaClinica = historiaClinicaMapper.toEntity(historiaClinicaRequest, citaExistente);
        historiaClinica.setFechaRegistro(LocalDateTime.now());

        HistoriaClinica historiaClinicaCreada = historiaClinicaRepository.save(historiaClinica);
        return historiaClinicaMapper.toHistoriaClinicaResponse(historiaClinicaCreada);
    }

    /**
     * Actualiza una historia clínica existente.
     * No permite modificar la cita a la que está asociada la historia clínica.
     *
     * @param historiaClinicaId El ID de la historia clínica a actualizar.
     * @param historiaClinicaRequest El DTO con los nuevos datos para la historia clínica.
     * @return Un DTO HistoriaClinicaResponse con los datos actualizados.
     * @throws RecursoNoEncontradoExcepcion si la historia clínica no existe.
     * @throws DatosInvalidosException si se intenta cambiar la cita asociada.
     */
    @Transactional
    public HistoriaClinicaResponse actualizarHistoriaClinica
    (Long historiaClinicaId, CreateHistoriaClinicaRequest historiaClinicaRequest) {
        HistoriaClinica historiaClinicaExistente = historiaClinicaRepository.findById(historiaClinicaId)
                .orElseThrow(() -> new RecursoNoEncontradoExcepcion
                        ("La historia clínica no existe con el id " + historiaClinicaId));

        if (!historiaClinicaExistente.getCita().getId().equals(historiaClinicaRequest.getCitaId())){
            throw new DatosInvalidosException("No se puede cambiar la cita asociada a esta historia clínica.");
        }
        historiaClinicaExistente.setDiagnostico(historiaClinicaRequest.getDiagnostico());
        historiaClinicaExistente.setTratamiento(historiaClinicaRequest.getTratamiento());
        historiaClinicaExistente.setNotasMedicas(historiaClinicaRequest.getNotasMedicas());

        HistoriaClinica historiaClinicaActualizada = historiaClinicaRepository.save(historiaClinicaExistente);

        return historiaClinicaMapper.toHistoriaClinicaResponse(historiaClinicaActualizada);
    }

    /**
     * Obtiene una lista de todas las historias clínicas registradas en el sistema.
     *
     * @return Una lista de DTOs HistoriaClinicaResponse.
     * @throws RecursoNoEncontradoExcepcion si no hay historias clínicas registradas.
     */
    @Transactional(readOnly = true)
    public List<HistoriaClinicaResponse> listarHistoriasClinicas(){
        List<HistoriaClinica> historiaClinicas = historiaClinicaRepository.findAll();
        if (historiaClinicas.isEmpty()){
            throw new RecursoNoEncontradoExcepcion("La lista de historias clínicas no pueden estar vacías.");
        }
        return historiaClinicas.stream().map(historiaClinicaMapper::toHistoriaClinicaResponse)
                .collect(Collectors.toList());
    }

    /**
     * Elimina una historia clínica del sistema por su ID.
     *
     * @param historiaClinicaId El ID de la historia clínica a eliminar.
     * @throws RecursoNoEncontradoExcepcion si no se encuentra ninguna historia clínica con el ID proporcionado.
     */
    @Transactional
    public void eliminarHistoriaClinica(Long historiaClinicaId){
        HistoriaClinica historiaClinicaExistente = historiaClinicaRepository.findById(historiaClinicaId)
                .orElseThrow(() -> new RecursoNoEncontradoExcepcion
                        ("La historia clínica no existe con el ID " + historiaClinicaId));
        historiaClinicaRepository.deleteById(historiaClinicaId);
    }

    /**
     * Busca y obtiene una historia clínica por su ID.
     *
     * @param id El ID de la historia clínica a buscar.
     * @return Un DTO HistoriaClinicaResponse con los datos de la historia clínica encontrada.
     * @throws RecursoNoEncontradoExcepcion si no se encuentra ninguna historia clínica con el ID proporcionado.
     */
    @Transactional(readOnly = true)
    public HistoriaClinicaResponse buscarHistoriaClinicaPorId(Long id){
        HistoriaClinica historiaClinicaBuscada = historiaClinicaRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoExcepcion
                        ("La historia clínica no se encuentra con el ID " + id));
        return historiaClinicaMapper.toHistoriaClinicaResponse(historiaClinicaBuscada);
    }
}
