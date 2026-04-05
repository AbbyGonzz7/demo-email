package com.example.demo.service;

import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

import jakarta.mail.internet.MimeMessage;
import org.thymeleaf.TemplateEngine;
import org.thymeleaf.context.Context;

@Service
public class EmailService {

    private final JavaMailSender emailSender;
    private final TemplateEngine templateEngine;

    public EmailService(JavaMailSender emailSender, TemplateEngine templateEngine) {
        this.emailSender = emailSender;
        this.templateEngine = templateEngine;
    }

    public void enviarConfirmacion(String nombre, String correo, String evento) {
        try {
            Context context = new Context();
            context.setVariable("nombre", nombre);
            context.setVariable("evento", evento);

            String htmlContent = templateEngine.process("email", context);

            MimeMessage message = emailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(message, true, "UTF-8");

            helper.setTo(correo);
            helper.setSubject("Confirmación de registro al evento");
            helper.setText(htmlContent, true);
            helper.setFrom("abigailgonmen5@gmail.com");

            emailSender.send(message);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}