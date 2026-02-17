package com.samir.ClinicacartagenaAPI1.controller;

import com.samir.ClinicacartagenaAPI1.dtos.medico.RegisterMedicoRequest;
import com.samir.ClinicacartagenaAPI1.dtos.usuario.LoginRequest;
import com.samir.ClinicacartagenaAPI1.dtos.usuario.LoginResponse;
import com.samir.ClinicacartagenaAPI1.dtos.usuario.RegisterRequest;
import com.samir.ClinicacartagenaAPI1.service.AuthenticationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/authentication")
@RequiredArgsConstructor
public class AuthenticationController {

    private final AuthenticationService authenticationService;

    // Endpoint para registro de usuario + paciente
    @PostMapping("/registrar")
    public ResponseEntity<LoginResponse> registrarPaciente(@RequestBody RegisterRequest registerRequest) {
        return ResponseEntity.ok(authenticationService.registerPaciente(registerRequest));
    }

    // Endpoint para loguear un usuario paciente.
    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@RequestBody LoginRequest loginRequest) {
        return ResponseEntity.ok(authenticationService.login(loginRequest));
    }

    // Endpoint para eliminar un usuario por email.
    @DeleteMapping("/{email}")
    public ResponseEntity<Void> eliminarUsuarioPorEmail(@PathVariable String email) {
        authenticationService.eliminarUsuarioPorEmail(email);
        return ResponseEntity.noContent().build();
    }

    // Endpoint para registro de usuario administrador
    @PostMapping("/registrar-admin")
    public ResponseEntity<LoginResponse> registrarAdmin(@RequestBody RegisterRequest registerRequest) {
        return ResponseEntity.ok(authenticationService.registerUsuarioAdmin(registerRequest));
    }

    // Endpoint para registro de usuario medico
    @PostMapping("/registrar-medico")
    public ResponseEntity<LoginResponse> registrarMedico(@RequestBody RegisterMedicoRequest medicoRequest) {
        return ResponseEntity.ok(authenticationService.registrarMedicoAdmin(medicoRequest));
    }
}
