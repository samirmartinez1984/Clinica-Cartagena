package com.samir.ClinicacartagenaAPI1.config;

import com.samir.ClinicacartagenaAPI1.exceptiones.RecursoNoEncontradoExcepcion;
import com.samir.ClinicacartagenaAPI1.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

/**
 * Clase de configuración para los beans de la aplicación, especialmente para Spring Security.
 */
@Configuration
@RequiredArgsConstructor
public class AppConfig {

    private final UsuarioRepository usuarioRepository;

    /**
     * Define el bean UserDetailsService que carga los detalles de un usuario por su email.
     * Es el puente entre el modelo de datos de Usuario y Spring Security.
     *
     * @return una implementación de UserDetailsService.
     */
    @Bean
    public UserDetailsService userDetailsService() {
        return username -> usuarioRepository.findByEmail(username)
                .orElseThrow(() -> new RecursoNoEncontradoExcepcion("Usuario no encontrado con email: " + username));
    }

    /**
     * Define el proveedor de autenticación (AuthenticationProvider).
     * Este bean une el UserDetailsService (para encontrar al usuario) y el PasswordEncoder (para verificar la contraseña).
     *
     * @return una instancia de DaoAuthenticationProvider configurada.
     */
    @Bean
    public AuthenticationProvider authenticationProvider() {
        DaoAuthenticationProvider authProvider = new DaoAuthenticationProvider();
        authProvider.setUserDetailsService(userDetailsService());
        authProvider.setPasswordEncoder(passwordEncoder());
        return authProvider;
    }

    /**
     * Define el bean PasswordEncoder, que especifica el algoritmo de hasheo de contraseñas.
     * Se utiliza BCrypt, el estándar recomendado.
     *
     * @return una instancia de BCryptPasswordEncoder.
     */
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    /**
     * Expone el AuthenticationManager de Spring Security como un bean.
     * Este gestor es el componente principal que procesa las solicitudes de autenticación.
     *
     * @param config la configuración de autenticación autoinyectada por Spring.
     * @return el AuthenticationManager configurado.
     * @throws Exception si no se puede obtener el AuthenticationManager.
     */
    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
        return config.getAuthenticationManager();
    }
}
