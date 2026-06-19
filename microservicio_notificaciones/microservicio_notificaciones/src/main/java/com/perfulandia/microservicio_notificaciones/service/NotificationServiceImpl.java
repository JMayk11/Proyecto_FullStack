package com.perfulandia.microservicio_notificaciones.service;

import com.perfulandia.microservicio_notificaciones.dto.NotificationRequest;
import org.springframework.stereotype.Service;

@Service
public class NotificationServiceImpl implements NotificationService {

    @Override
    public String enviarCorreoElectronico(NotificationRequest request) {
        if (request == null || request.getDestinatario() == null || request.getDestinatario().isEmpty()) {
            throw new IllegalArgumentException("Error: El destinatario no puede estar vacío.");
        }

        System.out.println("=========================================================");
        System.out.println("[SMTP MAIL SERVER] DESPACHANDO CORREO ELECTRÓNICO...");
        System.out.println("Para: " + request.getDestinatario());
        System.out.println("Asunto: " + request.getAsunto());
        System.out.println("Cuerpo: " + request.getMensaje());
        System.out.println("[STATUS] ¡Correo enviado con éxito!");
        System.out.println("=========================================================");

        return "Notificación enviada exitosamente al usuario.";
    }
}