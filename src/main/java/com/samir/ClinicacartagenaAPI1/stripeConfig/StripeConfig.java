package com.samir.ClinicacartagenaAPI1.stripeConfig;

import com.stripe.Stripe;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;

/**
 * Clase de configuración para la integración con la pasarela de pagos Stripe.
 * <p>
 * Se encarga de inicializar la API de Stripe con la clave secreta proporcionada
 * en el archivo de propiedades (application.properties) al iniciar la aplicación.
 */
@Configuration
public class StripeConfig {

    /**
     * Clave secreta de la API de Stripe, inyectada desde la configuración.
     * Esta clave es necesaria para autenticar todas las peticiones al servidor de Stripe.
     */
    @Value("${stripe.secret.key}")
    private String secretKey;

    /**
     * Método de inicialización que se ejecuta después de que el bean ha sido creado.
     * Establece la clave de API globalmente para la librería de Stripe.
     */
    @PostConstruct
    public void init() {
        Stripe.apiKey = secretKey;
    }
}
