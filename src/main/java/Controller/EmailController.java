package com.example.demo.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.demo.service.EmailService;

@RestController
@RequestMapping("/email")
public class EmailController {

    private final EmailService emailService;

    public EmailController(final EmailService emailService) {
        this.emailService = emailService;
    }

    @PostMapping("/registro")
    public String registrarAsistente(
            @RequestParam String nombre,
            @RequestParam String correo,
            @RequestParam String evento
    ){
        emailService.enviarConfirmacion(nombre, correo, evento);
        return "Registro exitoso para " + nombre;
    }
}