package com.samir.ClinicacartagenaAPI1.service;

import com.samir.ClinicacartagenaAPI1.dtos.OrdenCompra.CreateOrdenCompraRequest;
import com.samir.ClinicacartagenaAPI1.dtos.OrdenCompra.OrdenCompraResponse;
import com.samir.ClinicacartagenaAPI1.dtos.OrdenCompra.UpdateOrdenCompraRequest;
import com.samir.ClinicacartagenaAPI1.exceptiones.DatosInvalidosException;
import com.samir.ClinicacartagenaAPI1.exceptiones.RecursoNoEncontradoExcepcion;
import com.samir.ClinicacartagenaAPI1.mappers.OrdenCompraMapper;
import com.samir.ClinicacartagenaAPI1.model.OrdenCompra;
import com.samir.ClinicacartagenaAPI1.model.Paciente;
import com.samir.ClinicacartagenaAPI1.model.Servicio;
import com.samir.ClinicacartagenaAPI1.repository.OrdenCompraRepository;
import com.samir.ClinicacartagenaAPI1.repository.PacienteRepository;
import com.samir.ClinicacartagenaAPI1.repository.ServicioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

import static java.math.BigDecimal.valueOf;

/**
 * Servicio encargado de gestionar las transacciones de compra de servicios médicos.
 * Permite crear órdenes, confirmar pagos, listar historial y actualizar información financiera.
 */
@Service
@RequiredArgsConstructor
public class OrdenCompraService {

    private final PacienteRepository pacienteRepository;
    private final ServicioRepository servicioRepository;
    private final OrdenCompraRepository ordenCompraRepository;
    private final OrdenCompraMapper ordenCompraMapper;

    /**
     * Crea una nueva orden de compra para un paciente y un servicio específico.
     * <p>
     * Válida que tanto el paciente como el servicio existan y que el servicio esté activo.
     * El precio se toma automáticamente del servicio, ignorando lo que envíe el cliente para evitar fraudes,
     * a menos que la lógica de negocio permita precios personalizados (aquí se toma del servicio).
     *
     * @param compraRequest DTO con los ID del paciente y servicio.
     * @return DTO con la información de la orden creada.
     * @throws RecursoNoEncontradoExcepcion Si el paciente o el servicio no existen.
     * @throws DatosInvalidosException Si el servicio está inactivo.
     */
    @Transactional
    public OrdenCompraResponse crearOrdenCompra(CreateOrdenCompraRequest compraRequest) {

        // 1. Buscar y validar servicio
        Servicio servicioExistente = servicioRepository.findById(compraRequest.getServicioId())
                .orElseThrow(()-> new RecursoNoEncontradoExcepcion(
                        "El servicio no se encuentra con el ID " + compraRequest.getServicioId()));

        if (!servicioExistente.getActivo()){
            throw new DatosInvalidosException("El servicio seleccionado está inactivo y no puede ser comprado.");
        }

        // 2. Buscar y validar paciente
        Paciente pacienteExistente = pacienteRepository.findById(compraRequest.getPacienteId())
                .orElseThrow(()-> new RecursoNoEncontradoExcepcion(
                        "El paciente no se encuentra con el ID " + compraRequest.getPacienteId()));

        // Crear la orden de compra.
        OrdenCompra ordenCompra = new OrdenCompra();
        ordenCompra.setFechaCompra(LocalDateTime.now());
        ordenCompra.setEstadoPago(false);
        ordenCompra.setTotal(valueOf(servicioExistente.getPrecio()));
        ordenCompra.setServicio(servicioExistente);
        ordenCompra.setPaciente(pacienteExistente);

        // Guardar en BD y retornar.
        OrdenCompra ordenCompraCreada = ordenCompraRepository.save(ordenCompra);
        return ordenCompraMapper.toOrdenCompraResponse(ordenCompraCreada);
    }

    /**
     * Confirma el pago de una orden de compra existente.
     * Si la orden ya estaba pagada, no realiza cambios.
     *
     * @param ordenId El ID de la orden a confirmar.
     * @return DTO con la orden actualizada.
     * @throws RecursoNoEncontradoExcepcion Si la orden no existe.
     */
    @Transactional
    public OrdenCompraResponse confirmarOrden(Long ordenId){

        OrdenCompra ordenCompraExistente = ordenCompraRepository.findById(ordenId)
                .orElseThrow(()-> new RecursoNoEncontradoExcepcion(
                        "Orden de compra no existe con el ID " + ordenId));

        // Idempotencia: Si ya está pagada, no hacemos nada.
        if (Boolean.TRUE.equals(ordenCompraExistente.getEstadoPago())){
            return ordenCompraMapper.toOrdenCompraResponse(ordenCompraExistente);
        }

        ordenCompraExistente.setEstadoPago(true);
        System.out.println("Orden " + ordenId + " marcada como pagada: " + ordenCompraExistente.getEstadoPago());

        OrdenCompra ordenCompraActualizada = ordenCompraRepository.saveAndFlush(ordenCompraExistente);

        return ordenCompraMapper.toOrdenCompraResponse(ordenCompraActualizada);
    }

    /**
     * Lista todas las órdenes de compra registradas en el sistema.
     *
     * @return Lista de DTOs de órdenes de compra.
     * @throws RecursoNoEncontradoExcepcion Si no hay órdenes registradas.
     */
    @Transactional(readOnly = true)
    public List<OrdenCompraResponse> listarOrdenes() {
        List<OrdenCompra> ordenCompras = ordenCompraRepository.findAll();
        if (ordenCompras.isEmpty()) {
            throw new RecursoNoEncontradoExcepcion("No se encontraron órdenes de compra registradas en el sistema.");
        }
        return ordenCompras.stream()
                .map(ordenCompraMapper::toOrdenCompraResponse)
                .collect(Collectors.toList());
    }

    /**
     * Lista el historial de compras de un paciente específico.
     *
     * @param pacienteId El ID del paciente.
     * @return Lista de órdenes de compra asociadas al paciente.
     * @throws RecursoNoEncontradoExcepcion Si el paciente no tiene compras registradas.
     */
    @Transactional(readOnly = true)
    public List<OrdenCompraResponse> listarOrdenesPorPaciente(Long pacienteId){
        List<OrdenCompra> ordenCompras = ordenCompraRepository.findByPacienteId(pacienteId);
        if (ordenCompras.isEmpty()){
            throw new RecursoNoEncontradoExcepcion(
                    "No se encontraron órdenes de compra asociadas al paciente con ID " + pacienteId);
        }
        return ordenCompras.stream()
                .map(ordenCompraMapper::toOrdenCompraResponse)
                .collect(Collectors.toList());
    }

    /**
     * Busca una orden de compra por su ID.
     *
     * @param ordenId El ID de la orden.
     * @return DTO con la información de la orden.
     * @throws RecursoNoEncontradoExcepcion Si la orden no existe.
     */
    @Transactional(readOnly = true)
    public OrdenCompraResponse buscarOrdenPorId(Long ordenId){
        OrdenCompra ordenCompraBuscada = ordenCompraRepository.findById(ordenId)
                .orElseThrow(() -> new RecursoNoEncontradoExcepcion(
                        "La orden de compra no existe con el ID " + ordenId));
        return ordenCompraMapper.toOrdenCompraResponse(ordenCompraBuscada);
    }

    /**
     * Actualiza manualmente los datos de una orden de compra.
     * Útil para correcciones administrativas (ej: corregir fecha o monto).
     *
     * @param ordenId El ID de la orden a actualizar.
     * @param updateOrdenCompraRequest DTO con los datos a modificar (los nulos se ignoran).
     * @return DTO con la orden actualizada.
     * @throws RecursoNoEncontradoExcepcion Si la orden no existe.
     * @throws DatosInvalidosException Si el nuevo total es menor o igual a cero.
     */
    @Transactional
    public OrdenCompraResponse actualizarOrdenCompra(Long ordenId, UpdateOrdenCompraRequest updateOrdenCompraRequest){

        OrdenCompra ordenCompraExistente = ordenCompraRepository.findById(ordenId)
                .orElseThrow(() -> new RecursoNoEncontradoExcepcion(
                        "La orden de compra no existe con el ID " + ordenId));

        if (updateOrdenCompraRequest.getFechaCompra() != null){
            ordenCompraExistente.setFechaCompra(updateOrdenCompraRequest.getFechaCompra());
        }
        if (updateOrdenCompraRequest.getEstadoPago() != null){
            ordenCompraExistente.setEstadoPago(updateOrdenCompraRequest.getEstadoPago());
        }
       
        if (updateOrdenCompraRequest.getTotal() != null) {
            if (updateOrdenCompraRequest.getTotal().compareTo(BigDecimal.ZERO) <= 0) {
                throw new DatosInvalidosException("El total debe ser mayor que cero.");
            }
            ordenCompraExistente.setTotal(updateOrdenCompraRequest.getTotal());
        }

        OrdenCompra ordenCompraActualizada = ordenCompraRepository.save(ordenCompraExistente);
        return ordenCompraMapper.toOrdenCompraResponse(ordenCompraActualizada);
    }
}
