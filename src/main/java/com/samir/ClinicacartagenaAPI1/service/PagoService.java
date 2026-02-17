package com.samir.ClinicacartagenaAPI1.service;

import com.samir.ClinicacartagenaAPI1.exceptiones.DatosInvalidosException;
import com.samir.ClinicacartagenaAPI1.exceptiones.RecursoNoEncontradoExcepcion;
import com.samir.ClinicacartagenaAPI1.model.OrdenCompra;
import com.samir.ClinicacartagenaAPI1.repository.OrdenCompraRepository;
import com.stripe.exception.StripeException;
import com.stripe.model.checkout.Session;
import com.stripe.param.checkout.SessionCreateParams;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

/**
 * Servicio encargado de la integración con la pasarela de pagos Stripe.
 * Genera los enlaces de pago seguros para que los usuarios completen sus transacciones.
 */
@Service
@RequiredArgsConstructor
public class PagoService {

    private final OrdenCompraRepository ordenCompraRepository;

    /**
     * Genera un enlace de pago (Checkout Session) de Stripe para una orden de compra específica.
     * <p>
     * Válida que la orden exista y que no haya sido pagada previamente.
     * Configura la sesión de Stripe con el monto, moneda y descripción del servicio.
     *
     * @param ordenId El ID de la orden de compra a pagar.
     * @return La URL pública de Stripe donde el usuario debe ser redirigido para pagar.
     * @throws StripeException Si ocurre un error al comunicarse con la API de Stripe.
     * @throws RecursoNoEncontradoExcepcion Si la orden no existe.
     * @throws DatosInvalidosException Si la orden ya se encuentra pagada.
     */
    public String generarLinkDePago(Long ordenId) throws StripeException {
        // 1. Buscar la orden en la base de datos
        OrdenCompra orden = ordenCompraRepository.findById(ordenId)
                .orElseThrow(() -> new RecursoNoEncontradoExcepcion("Orden de compra no encontrada con ID: " + ordenId));

        // 2. VALIDACIÓN CRÍTICA: Verificar si ya está pagada
        if (Boolean.TRUE.equals(orden.getEstadoPago())) {
            throw new DatosInvalidosException("Esta orden ya ha sido pagada previamente. No se puede generar un nuevo cobro.");
        }

        // 3. Configurar los parámetros de la sesión de pago de Stripe
        SessionCreateParams params = SessionCreateParams.builder()
                .setMode(SessionCreateParams.Mode.PAYMENT)
                .setClientReferenceId(String.valueOf(orden.getId())) // 🔑 Vinculamos el ID de la orden para el Webhook
                .setSuccessUrl("https://audria-matroclinous-probably.ngrok-free.dev/success") // URL de éxito (frontend)
                .setCancelUrl("https://audria-matroclinous-probably.ngrok-free.dev/cancel")   // URL de cancelación (frontend)
                .addLineItem(
                        SessionCreateParams.LineItem.builder()
                                .setQuantity(1L)
                                .setPriceData(
                                        SessionCreateParams.LineItem.PriceData.builder()
                                                .setCurrency("cop") // Moneda: Pesos Colombianos
                                                // Stripe espera el monto en la unidad menor (centavos).
                                                // Multiplicamos por 100 para convertir de pesos a centavos.
                                                .setUnitAmount(orden.getTotal().multiply(BigDecimal.valueOf(100)).longValue())
                                                .setProductData(
                                                        SessionCreateParams.LineItem.PriceData.ProductData.builder()
                                                                .setName(orden.getServicio().getNombreServicio()) // Nombre del producto en el checkout
                                                                .build())
                                                .build())
                                .build())
                .build();

        // 4. Crear la sesión en Stripe y obtener la URL
        Session session = Session.create(params);
        return session.getUrl();
    }
}
