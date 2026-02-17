package com.samir.ClinicacartagenaAPI1.controller;

import com.samir.ClinicacartagenaAPI1.service.PagoService;
import com.stripe.exception.StripeException;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/pagos")
@RequiredArgsConstructor
public class PagoController {

    private final PagoService pagoService;

    @GetMapping("/{ordenId}")
    public ResponseEntity<String> generarLinkDePago(@PathVariable Long ordenId) throws StripeException {
        String linkDePago = pagoService.generarLinkDePago(ordenId);
        return ResponseEntity.ok(linkDePago);
    }
}
