package com.example.backend.security;

import org.springframework.context.event.EventListener;
import org.springframework.messaging.simp.stomp.StompHeaderAccessor;
import org.springframework.stereotype.Component;
import org.springframework.web.socket.messaging.SessionConnectEvent;

import lombok.extern.slf4j.Slf4j;

@Component
@Slf4j
public class WebSocketPresenceListener {


    @EventListener
    public  void handleSessionConnect(SessionConnectEvent event){
        StompHeaderAccessor accessor= StompHeaderAccessor.wrap(event.getMessage());

        if (accessor.getUser()==null) {
            log.warn("conexion stomp malisima");
            return  ;
        }
        String usuarioId = accessor.getUser().getName();
        String sessionId = accessor.getSessionId();

        log.info("============ usuario conectado =============");
        log.info("============ usuario id : " + usuarioId);
        log.info("============ session id : " + sessionId);
    }
    
}
