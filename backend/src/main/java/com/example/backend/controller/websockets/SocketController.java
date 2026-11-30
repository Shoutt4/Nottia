package com.example.backend.controller.websockets;

import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.stereotype.Controller;


@Controller

public class SocketController {

    @MessageMapping("/prueba")
    @SendTo("/topic/respuestas")

    public WeboscketResponse recibirMessage(MessageRequest request) {
        return new WeboscketResponse("RESPUESTA", "El servidor recibió: " + request.contenido(), true);
    }
}
