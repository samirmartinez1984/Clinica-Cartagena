package com.samir.ClinicacartagenaAPI1.controller;

import com.samir.ClinicacartagenaAPI1.service.OrdenCompraService;
import com.stripe.exception.EventDataObjectDeserializationException;
import com.stripe.exception.SignatureVerificationException;
import com.stripe.model.Event;
import com.stripe.model.EventDataObjectDeserializer;
import com.stripe.model.checkout.Session;
import com.stripe.net.Webhook;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * Controlador encargado de recibir y procesar los Webhooks (notificaciones) de Stripe.
 * <p>
 * Este endpoint actúa como un "listener" que espera eventos enviados por los servidores de Stripe
 * cuando ocurre una acción importante, como la finalización exitosa de un pago.
 */
@RestController
@RequestMapping("/api/pago")
@RequiredArgsConstructor
@Tag(name = "Pagos (Webhook)", description = "Endpoint para recepción de notificaciones automáticas de Stripe")
public class StripeWebhookController {

    @Value("${stripe.webhook.secret}")
    private String endpointSecret;

    private final OrdenCompraService ordenCompraService;

    /**
     * Recibe y procesa eventos enviados por Stripe.
     * <p>
     * Verifica la firma digital del evento para asegurar que proviene legítimamente de Stripe.
     * Si el evento es de tipo 'checkout.session.completed', extrae el ID de la orden
     * y confirma el pago en el sistema.
     *
     * @param payload   El cuerpo JSON del evento enviado por Stripe.
     * @param sigHeader La cabecera 'Stripe-Signature' para verificar la autenticidad.
     * @return ResponseEntity indicando si el evento fue procesado o si hubo un error.
     */
    @Operation(summary = "Recibir notificación de pago", description = "Endpoint exclusivo para servidores de Stripe. Procesa la confirmación de pagos.")
    @PostMapping
    public ResponseEntity<String> handleStripeEvent(@RequestBody String payload,
                                                    @RequestHeader("Stripe-Signature") String sigHeader) throws EventDataObjectDeserializationException {
        Event event;
        try {
            // Verificar que la petición viene realmente de Stripe usando el secreto del webhook
            event = Webhook.constructEvent(payload, sigHeader, endpointSecret);
        } catch (SignatureVerificationException e) {
            return ResponseEntity.badRequest().body("Firma inválida");
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error procesando evento");
        }

        // Filtrar solo los eventos de pago completado exitosamente
        if ("checkout.session.completed".equals(event.getType())) {
            
            // Intentamos deserializar el objeto de forma segura primero
            EventDataObjectDeserializer dataObjectDeserializer = event.getDataObjectDeserializer();
            Session session = null;

            if (dataObjectDeserializer.getObject().isPresent()) {
                session = (Session) dataObjectDeserializer.getObject().get();
            } else {
                // Si falla por versiones de API, usamos el modo de compatibilidad (deserializeUnsafe)
                // Esto es crucial para evitar errores cuando la librería Java es más antigua que la API de Stripe
                session = (Session) dataObjectDeserializer.deserializeUnsafe();
            }

            // Si tenemos sesión y referencia de cliente (ID de orden), actualizamos la base de datos
            if (session != null && session.getClientReferenceId() != null) {
                Long ordenId = Long.valueOf(session.getClientReferenceId());
                ordenCompraService.confirmarOrden(ordenId);
            }
        }

        return ResponseEntity.ok("Evento procesado");
    }
}
