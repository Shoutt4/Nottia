package com.example.backend.controller.websockets;

public record WeboscketResponse(
        String tipo,
        String contenido,
        boolean exitoso) {

}
