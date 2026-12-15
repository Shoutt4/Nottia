package com.example.backend.service.websocket;

import java.util.UUID;

import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import com.example.backend.dtos.notificacion.ContadorNotificacionResponseDTO;
import com.example.backend.dtos.notificacion.NotificacionResponseDTO;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Service
public class NotificacionWebSocketService {

    private final SimpMessagingTemplate simpMessagingTemplate;

    public void enviarNotificacion(NotificacionResponseDTO responseDTO) {

        simpMessagingTemplate.convertAndSendToUser(
                responseDTO.usuario(),
                "/queue/notificaciones",
                responseDTO);
    }

    public void enviarNotificacionTest(String usuario) {

        System.out.println("========= evento de prueba enviado ============");
        System.out.println("Usuario destiono " + usuario);
        simpMessagingTemplate.convertAndSendToUser(
                usuario,
                "/queue/notificaciones",
                "hola este es un test de notificacion");

        System.out.println("message enviado ");
    }

    public  void enviarContador(String idUsuari , int  notificacionCantidad){

        this.simpMessagingTemplate.convertAndSendToUser(
         idUsuari    , 
          "/queue/notificaciones/no-leidos", 
          new ContadorNotificacionResponseDTO("cantidad de no leidas",  notificacionCantidad)
        );
    }

    public  void  marcarTodosComoLeido(String idUsuario){
        this.simpMessagingTemplate.convertAndSendToUser
        (idUsuario,"/queue/notificaciones/marcar-all",true );
    }

    public  void eliminarNotificacionSocket(String idUsuario,UUID idNotificacion){
        this.simpMessagingTemplate.convertAndSendToUser(
            idUsuario, 
            "/queue/notificaciones", 
            idNotificacion);
    }

}
