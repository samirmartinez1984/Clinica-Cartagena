package com.samir.ClinicacartagenaAPI1.config;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.lang.NonNull;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

/**
 * Filtro de seguridad que intercepta cada petición HTTP para validar el token JWT.
 * <p>
 * Este filtro se ejecuta una vez por cada petición (OncePerRequestFilter).
 * Su responsabilidad es verificar si la petición contiene un encabezado "Authorization"
 * con un token Bearer válido. Si el token es válido, extrae la identidad del usuario
 * y establece la autenticación en el contexto de seguridad de Spring Security.
 */
@Component
@RequiredArgsConstructor
public class JwtFilter extends OncePerRequestFilter {

    private final JwtService jwtService;
    private final UserDetailsService userDetailsService;

    /**
     * Lógica principal del filtro que procesa la autenticación JWT.
     *
     * <p>El flujo es el siguiente:
     * <ol>
     *     <li>Verifica si la ruta es pública (endpoints de autenticación). Si es así, deja pasar la petición sin validar token.</li>
     *     <li>Busca el encabezado "Authorization" y verifica que comience con "Bearer".</li>
     *     <li>Si no hay token, continúa la cadena de filtros (Spring Security denegará el acceso si la ruta está protegida).</li>
     *     <li>Extrae el token y el nombre de usuario (email) del mismo.</li>
     *     <li>Si hay un usuario y no hay autenticación previa en el contexto:
     *         <ul>
     *             <li>Carga los detalles del usuario desde la base de datos.</li>
     *             <li>Válida que el token sea correcto y corresponda al usuario.</li>
     *             <li>Crea un objeto de autenticación (UsernamePasswordAuthenticationToken) y lo establece en el SecurityContext.</li>
     *         </ul>
     *     </li>
     *     <li>Finalmente, continúa con el siguiente filtro en la cadena.</li>
     * </ol>
     *
     * @param request     La petición HTTP entrante.
     * @param response    La respuesta HTTP saliente.
     * @param filterChain La cadena de filtros para continuar el procesamiento.
     * @throws ServletException Si ocurre un error en el servlet.
     * @throws IOException      Sí ocurre un error de entrada/salida.
     */
    @Override
    protected void doFilterInternal(
            @NonNull HttpServletRequest request,
            @NonNull HttpServletResponse response,
            @NonNull FilterChain filterChain
    ) throws ServletException, IOException {

        String path = request.getServletPath();
        System.out.println("Ruta interceptada por JwtFilter: " + path);

        // Ignorar el webhook de Stripe
        if (path.startsWith("/api/pago")) {
            filterChain.doFilter(request, response);
            return;
        }

        // Permite el acceso directo a los endpoints de autenticación sin procesar el token
        if (path.startsWith("/api/authentication") || path.startsWith("/api/auth")) {
            filterChain.doFilter(request, response);
            return;
        }
        final String authHeader = request.getHeader("Authorization");
        final String jwt;
        final String userEmail;

        // Verifica si el header Authorization está presente y tiene el formato correcto
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            filterChain.doFilter(request, response);
            return;
        }

        jwt = authHeader.substring(7); // Extrae el token quitando "Bearer"
        userEmail = jwtService.extractUsername(jwt);

        // Si se extrajo el email y el usuario no está autenticado todavía en el contexto
        if (userEmail != null && SecurityContextHolder.getContext().getAuthentication() == null) {
            UserDetails userDetails = this.userDetailsService.loadUserByUsername(userEmail);

            // Válida el token contra los detalles del usuario
            if (jwtService.isTokenValid(jwt, userDetails)) {
                UsernamePasswordAuthenticationToken authToken = new UsernamePasswordAuthenticationToken(
                        userDetails,
                        null,
                        userDetails.getAuthorities()
                );
                authToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
                
                // Establece la autenticación en el contexto de seguridad
                SecurityContextHolder.getContext().setAuthentication(authToken);
            }
        }
        filterChain.doFilter(request, response);
    }
}
