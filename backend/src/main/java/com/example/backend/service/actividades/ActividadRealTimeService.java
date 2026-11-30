package com.example.backend.service.actividades;

import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;

import com.example.backend.dtos.actividades.ActividadEvento;
import com.example.backend.dtos.actividades.PlanificacionSemanaSocketRequest;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ActividadRealTimeService {

    private final SimpMessagingTemplate simpMessagingTemplate;

    public void publicarEvento(ActividadEvento actividadEvento) {
        String destino = "/topic/actividades/" + actividadEvento.idEspacio();
        this.simpMessagingTemplate.convertAndSend(destino, actividadEvento);
    }

    public void publicarEventoPlanificacionSemana(PlanificacionSemanaSocketRequest request) {
        String destino = "/topic/planificacion/" + request.idEspacio();
        this.simpMessagingTemplate.convertAndSend(destino, request);
    }

}
