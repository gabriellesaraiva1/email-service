package com.gabi.email_service.controllers;

import com.gabi.email_service.adapters.EmailSenderGateway;
import com.gabi.email_service.core.dto.EmailRequest;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/email")
public class EmailController {

    private final EmailSenderGateway emailSenderGateway;

    public EmailController(EmailSenderGateway emailSenderGateway) {
        this.emailSenderGateway = emailSenderGateway;
    }

    @PostMapping("/enviar")
    public String enviar(@RequestBody EmailRequest request) {

        emailSenderGateway.sendEmail(
                request.getTo(),
                request.getSubject(),
                request.getBody()
        );

        return "Email enviado!";
    }
}


