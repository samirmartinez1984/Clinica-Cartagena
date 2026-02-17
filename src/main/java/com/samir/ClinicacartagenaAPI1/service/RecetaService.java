package com.samir.ClinicacartagenaAPI1.service;

import com.samir.ClinicacartagenaAPI1.dtos.detalleReceta.CreateDetalleRecetaRequest;
import com.samir.ClinicacartagenaAPI1.dtos.receta.CreateRecetaRequest;
import com.samir.ClinicacartagenaAPI1.dtos.receta.RecetaResponse;
import com.samir.ClinicacartagenaAPI1.exceptiones.DatosInvalidosException;
import com.samir.ClinicacartagenaAPI1.exceptiones.RecursoNoEncontradoExcepcion;
import com.samir.ClinicacartagenaAPI1.mappers.RecetaMapper;
import com.samir.ClinicacartagenaAPI1.model.DetalleReceta;
import com.samir.ClinicacartagenaAPI1.model.HistoriaClinica;
import com.samir.ClinicacartagenaAPI1.model.Inventario;
import com.samir.ClinicacartagenaAPI1.model.Receta;
import com.samir.ClinicacartagenaAPI1.repository.HistoriaClinicaRepository;
import com.samir.ClinicacartagenaAPI1.repository.InventarioRepository;
import com.samir.ClinicacartagenaAPI1.repository.RecetaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Servicio para gestionar la lógica de negocio de las recetas médicas.
 * Proporciona métodos para crear, actualizar, buscar, listar y anular recetas,
 * interactuando con los repositorios y otros servicios para asegurar la integridad de los datos.
 */
@Service
@RequiredArgsConstructor
public class RecetaService {

    private final RecetaRepository recetaRepository;
    private final RecetaMapper recetaMapper;
    private final HistoriaClinicaRepository historiaClinicaRepository;
    private final InventarioService inventarioService;
    private final InventarioRepository inventarioRepository;

    /**
     * Crea una nueva receta en el sistema.
     * <p>
     * El proceso es transaccional y sigue estos pasos:
     * 1. Válida que la historia clínica proporcionada exista.
     * 2. Convierte el DTO de entrada a una entidad {@link Receta}.
     * 3. Carga las entidades completas de {@link Inventario} para cada detalle.
     * 4. Persiste la receta y sus detalles en una sola operación gracias a la cascada.
     * 5. Convierte la entidad guardada a un DTO de respuesta.
     * <p>
     * <b>Importante:</b> Este método actualmente no descuenta el stock del inventario.
     *
     * @param recetaRequest El DTO con los datos de la receta a crear.
     * @return Un DTO {@link RecetaResponse} que representa la receta recién creada.
     * @throws RecursoNoEncontradoExcepcion si la historia clínica o alguno de los medicamentos no existen.
     */
    @Transactional
    public RecetaResponse crearReceta(CreateRecetaRequest recetaRequest) {

        // 1. Validar que la historia clínica exista.
        HistoriaClinica historiaClinicaExistente = historiaClinicaRepository
                .findById(recetaRequest.getHistoriaClinicaId())
                .orElseThrow(() -> new RecursoNoEncontradoExcepcion
                        ("La historia clínica no existe con el ID " + recetaRequest.getHistoriaClinicaId()));

        // 2. Convertir el request a entidad Receta (con inventarios solo con ID)
        Receta receta = recetaMapper.toEntity(recetaRequest);

        // 3. Reemplazar la historia clínica placeholder por la real
        receta.setHistoriaClinica(historiaClinicaExistente);

        // 4. Cargar inventarios reales y completar los detalles
        receta.getDetalles().forEach(detalle -> {

            // Cargar inventario real
            Inventario inventario = inventarioRepository.findById(detalle.getInventario().getId())
                    .orElseThrow(() -> new RecursoNoEncontradoExcepcion("Inventario no encontrado con ID " + detalle.getInventario().getId()));

            detalle.setInventario(inventario);
            detalle.setReceta(receta);
            detalle.setActiva(true);
        });

        // 5. Guardar receta + detalles en cascada
        Receta recetaGuardada = recetaRepository.save(receta);

        // 6. Convertir a response
        return recetaMapper.toResponse(recetaGuardada);
    }

    /**
     * Actualiza una receta existente.
     * <p>
     * La operación es transaccional y realiza los siguientes pasos:
     * 1. Válida que la receta a actualizar exista.
     * 2. Repone el stock de todos los medicamentos de la receta original.
     * 3. Elimina los detalles anteriores de la receta.
     * 4. Válida que la nueva historia clínica (si ha cambiado) exista.
     * 5. Procesa la nueva lista de detalles:
     *    - Válida cada medicamento del inventario.
     *    - Descuenta el stock para cada nuevo medicamento.
     *    - Crea las nuevas entidades {@link DetalleReceta}.
     * 6. Asigna los nuevos detalles a la receta y la guarda.
     *
     * @param recetaRequest El DTO con los nuevos datos de la receta.
     * @param recetaId El ID de la receta a actualizar.
     * @return Un DTO {@link RecetaResponse} que representa la receta con sus datos actualizados.
     * @throws RecursoNoEncontradoExcepcion si la receta, historia clínica o alguno de los medicamentos no existen.
     * @throws DatosInvalidosException si no hay suficiente stock para algún medicamento nuevo.
     */
    @Transactional
    public RecetaResponse actualizarReceta(CreateRecetaRequest recetaRequest, Long recetaId) {

        // 1. Validar que la receta exista
        Receta recetaExistente = recetaRepository.findById(recetaId)
                .orElseThrow(() -> new RecursoNoEncontradoExcepcion(
                        "La receta no existe con el ID " + recetaId));

        // 2. Reponer stock de los detalles actuales
        for (DetalleReceta detalleOriginal : recetaExistente.getDetalles()) {
            inventarioService.reponerStock(
                    detalleOriginal.getInventario().getId(),
                    detalleOriginal.getCantidad());
        }

        // 3. Limpiar detalles anteriores
        recetaExistente.getDetalles().clear();

        // 4. Validar historia clínica
        HistoriaClinica historiaClinica = historiaClinicaRepository
                .findById(recetaRequest.getHistoriaClinicaId())
                .orElseThrow(() -> new RecursoNoEncontradoExcepcion(
                        "La historia clínica no existe con el ID " + recetaRequest.getHistoriaClinicaId()));

        recetaExistente.setHistoriaClinica(historiaClinica);

        // 5. Procesar nuevos detalles
        List<DetalleReceta> nuevosDetalles = new ArrayList<>();

        for (CreateDetalleRecetaRequest detalleRequest : recetaRequest.getDetalles()) {

            // Validar inventario real
            Inventario inventarioReal = inventarioRepository.findById(detalleRequest.getInventarioId())
                    .orElseThrow(() -> new RecursoNoEncontradoExcepcion(
                            "Inventario no encontrado con ID " + detalleRequest.getInventarioId()));

            // Descontar stock
            inventarioService.descontarStock(detalleRequest.getInventarioId(), detalleRequest.getCantidad());

            // Crear detalle
            DetalleReceta nuevoDetalle = new DetalleReceta();
            nuevoDetalle.setReceta(recetaExistente);
            nuevoDetalle.setInventario(inventarioReal);
            nuevoDetalle.setCantidad(detalleRequest.getCantidad());
            nuevoDetalle.setActiva(true);

            nuevosDetalles.add(nuevoDetalle);
        }

        // 6. Agregar nuevos detalles
        recetaExistente.getDetalles().addAll(nuevosDetalles);

        // 7. Guardar receta
        Receta recetaActualizada = recetaRepository.save(recetaExistente);

        // 8. Respuesta
        return recetaMapper.toResponse(recetaActualizada);
    }

    /**
     * Obtiene una lista de todas las recetas registradas en el sistema.
     *
     * @return Una lista de DTOs {@link RecetaResponse}.
     * @throws RecursoNoEncontradoExcepcion si no hay recetas registradas.
     */
    @Transactional(readOnly = true)
    public List<RecetaResponse> listarRecetas(){
        List<Receta> recetas = recetaRepository.findAll();
        if (recetas.isEmpty()){
            throw new RecursoNoEncontradoExcepcion
                    ("No se encontraron recetas en el sistema.");
        }
        return recetas.stream().map(recetaMapper::toResponse)
                .collect(Collectors.toList());
    }

    /**
     * Anula una receta existente.
     * <p>
     * Esta operación marca todos los detalles de la receta como inactivos y repone el stock
     * de los medicamentos correspondientes. La operación es idempotente: si una receta ya
     * fue anulada, lanzará una excepción para evitar duplicar la reposición de stock.
     *
     * @param recetaId El ID de la receta a anular.
     * @throws RecursoNoEncontradoExcepcion si no se encuentra ninguna receta con el ID proporcionado.
     * @throws DatosInvalidosException si la receta ya ha sido anulada previamente.
     */
    @Transactional
    public void anularReceta(Long recetaId) {

        Receta receta = recetaRepository.findById(recetaId)
                .orElseThrow(() -> new RecursoNoEncontradoExcepcion(
                        "La receta no existe con el ID " + recetaId));

        // Si todos los detalles ya están inactivos, no se puede anular de nuevo
        boolean yaAnulada = receta.getDetalles().stream()
                .noneMatch(DetalleReceta::getActiva);

        if (yaAnulada) {
            throw new DatosInvalidosException("La receta ya fue anulada previamente.");
        }

        // Reponer stock y marcar detalles como inactivos
        for (DetalleReceta detalle : receta.getDetalles()) {
            if (detalle.getActiva()) {
                inventarioService.reponerStock(detalle.getInventario().getId(), detalle.getCantidad());
                detalle.setActiva(false);
            }
        }

        recetaRepository.save(receta);
    }

    /**
     * Busca y obtiene una receta por su ID.
     *
     * @param recetaId El ID de la receta a buscar.
     * @return Un DTO {@link RecetaResponse} con los datos de la receta encontrada.
     * @throws RecursoNoEncontradoExcepcion si no se encuentra ninguna receta con el ID proporcionado.
     */
    @Transactional(readOnly = true)
    public RecetaResponse buscarRecetaPorId(Long recetaId){
        Receta recetaBuscada = recetaRepository.findById(recetaId)
                .orElseThrow(() -> new RecursoNoEncontradoExcepcion
                        ("La receta no existe con el ID " + recetaId));
        return recetaMapper.toResponse(recetaBuscada);
    }
}
