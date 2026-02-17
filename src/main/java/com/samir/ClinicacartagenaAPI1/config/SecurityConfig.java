package com.samir.ClinicacartagenaAPI1.config;

import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

/**
 * Clase de configuración principal para Spring Security.
 * Define la cadena de filtros de seguridad, las reglas de autorización HTTP y la integración del filtro JWT.
 */
@Configuration
@RequiredArgsConstructor
@EnableWebSecurity
public class SecurityConfig {

    private final JwtFilter jwtFilter;
    private final AuthenticationProvider authenticationProvider;

    /**
     * Define la cadena de filtros de seguridad que se aplicará a todas las peticiones HTTP.
     *
     * @param http el objeto HttpSecurity para configurar la seguridad web.
     * @return la SecurityFilterChain construida.
     * @throws Exception sí ocurre un error durante la configuración.
     */
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                // Deshabilita la protección CSRF para API REST sin estado.
                .csrf(csrf -> csrf.disable())

                // Define las reglas de autorización para las peticiones HTTP.
                .authorizeHttpRequests(auth -> auth
                        // ================= RUTAS PÚBLICAS =================
                        .requestMatchers(HttpMethod.OPTIONS, "/**").permitAll()
                        .requestMatchers("/api/authentication/**").permitAll()
                        .requestMatchers("/api/auth/**").permitAll()
                        .requestMatchers("/swagger-ui/**", "/v3/api-docs/**").permitAll()
                        .requestMatchers("/api/pago").permitAll()
                        .requestMatchers(HttpMethod.POST, "/api/pacientes").permitAll()
                        .requestMatchers(HttpMethod.GET, "/api/servicios").permitAll()
                        .requestMatchers(HttpMethod.GET, "/pagos/**").permitAll()   // generar link de pago
                        .requestMatchers(HttpMethod.POST, "/api/pago").permitAll() // webhook Stripe
                        .requestMatchers(HttpMethod.GET, "/success", "/cancel").permitAll() // redirecciones Stripe

                        // =================  RUTAS DE PACIENTE  =================
                        .requestMatchers(HttpMethod.GET, "/api/pacientes/me", "/api/citas/mis-citas").hasAuthority("PACIENTE")
                        .requestMatchers(HttpMethod.POST, "/api/citas").hasAuthority("PACIENTE")
                        .requestMatchers(HttpMethod.PUT, "/api/citas/{id}").hasAuthority("PACIENTE")
                        .requestMatchers(HttpMethod.DELETE, "/api/citas/{id}").hasAuthority("PACIENTE")

                        // ================= RUTAS DE MÉDICO =================
                        .requestMatchers("/api/hc/**", "/api/recetas/**").hasAuthority("MEDICO")
                        .requestMatchers(HttpMethod.GET, "/api/pacientes/**", "/api/citas/**").hasAnyAuthority("MEDICO", "ADMIN")

                        // =================  RUTAS DE ADMIN  =================
                        .requestMatchers("/api/admin/**").hasAuthority("ADMIN")


                        // =================  REGLA FINAL  =================
                        .anyRequest().authenticated()
                )

                // Configura la gestión de sesiones para que sea sin estado (stateless).
                .sessionManagement(sess -> sess.sessionCreationPolicy(SessionCreationPolicy.STATELESS))

                // Establece el proveedor de autenticación personalizado.
                .authenticationProvider(authenticationProvider)

                // Añade el filtro JWT antes del filtro de autenticación de usuario y contraseña.
                .addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }
}
