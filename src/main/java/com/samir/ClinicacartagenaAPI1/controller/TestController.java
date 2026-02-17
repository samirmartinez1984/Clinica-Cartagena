package com.samir.ClinicacartagenaAPI1.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestController {

    @RequestMapping("/success")
    public String success() {
        return "Pago exitoso!";
    }

    @RequestMapping("/cancel")
    public String cancel() {
        return "Pago cancelado.";
    }

}
