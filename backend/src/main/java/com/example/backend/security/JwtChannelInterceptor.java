package com.example.backend.security;

import org.springframework.messaging.Message;
import org.springframework.messaging.MessageChannel;
import org.springframework.messaging.simp.stomp.StompCommand;
import org.springframework.messaging.simp.stomp.StompHeaderAccessor;
import org.springframework.messaging.support.ChannelInterceptor;
import org.springframework.messaging.support.MessageHeaderAccessor;
import org.springframework.stereotype.Component;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class JwtChannelInterceptor implements ChannelInterceptor {

    private final JwtService jwtService;

    @Override
    public Message<?> preSend(Message<?> message, MessageChannel channel) {

        StompHeaderAccessor accessor = MessageHeaderAccessor.getAccessor(message, StompHeaderAccessor.class);

        if (accessor != null && StompCommand.CONNECT.equals(accessor.getCommand())) {

            System.out.println("========== STOMP CONNECT ==========");

            try {
                String authHeader = accessor.getFirstNativeHeader("Authorization");

                if (authHeader == null || !authHeader.startsWith("Bearer ")) {
                    throw new IllegalArgumentException("JWT no proporcionado");
                }

                String token = authHeader.substring(7);

                String usuarioId = jwtService.getIdUsuarioFromToken(token);

                System.out.println("Usuario autenticado: " + usuarioId);

                accessor.setUser(() -> usuarioId);

            } catch (Exception e) {
                System.err.println("ERROR AUTENTICANDO STOMP: " + e.getMessage());
                throw e;
            }
        }

        return message;
    }
}