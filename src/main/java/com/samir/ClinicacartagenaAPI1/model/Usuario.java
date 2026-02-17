package com.samir.ClinicacartagenaAPI1.model;

import com.samir.ClinicacartagenaAPI1.enums.Rol;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import lombok.*;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.List;

/**
 * Entidad que representa a un usuario con acceso al sistema.
 * Contiene credenciales de autenticación, rol para autorización y la relación con un Paciente si aplica.
 */
@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Schema(description = "Representa un usuario del sistema con credenciales de acceso.")
@Table(name = "usuario")
public class Usuario implements UserDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Schema(description = "ID único autoincremental del usuario.", example = "1")
    private Long id;

    @Schema(description = "Correo electrónico del usuario, usado como nombre de usuario para el login.", example = "juan.perez@clinicacg.com")
    @Column(unique = true, nullable = false)
    private String email;

    @Schema(description = "Contraseña hasheada del usuario. Este campo es sensible y nunca debe ser expuesto en respuestas de la API.")
    @Column(nullable = false)
    private String password;

    @Schema(description = "Indica si la cuenta de usuario está activa y puede iniciar sesión.", defaultValue = "true")
    private Boolean activo;

    @Enumerated(EnumType.STRING)
    @Schema(description = "Rol del usuario, que define sus permisos en el sistema (ADMIN, MEDICO, PACIENTE).", example = "PACIENTE")
    @Column(nullable = false)
    private Rol rol;

    /**
     * Relación uno a uno con la entidad Paciente.
     * Este es el lado inverso de la relación, 'mappedBy' indica que la clave foránea está en la tabla 'paciente'.
     */
    @OneToOne(mappedBy = "usuario", cascade = CascadeType.ALL)
    private Paciente paciente;

    @OneToOne(mappedBy = "usuario", cascade = CascadeType.ALL)
    private Medico medico;

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of(new SimpleGrantedAuthority(rol.name()));
    }

    @Override
    public String getUsername() {
        return email;
    }

    @Override
    public String getPassword() {
        return password;
    }

    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    @Override
    public boolean isEnabled() {
        return this.activo;
    }
}
