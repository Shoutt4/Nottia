package com.example.backend.service.actividades;

import java.time.Instant;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.example.backend.dtos.actividades.ActividadEvento;
import com.example.backend.dtos.actividades.ActividadResponseDTO;
import com.example.backend.dtos.actividades.ActividadSocketDTO;
import com.example.backend.dtos.actividades.ActividadSocketRequest;
import com.example.backend.dtos.actividades.TipoEvento;
import com.example.backend.entity.Actividades;
import com.example.backend.exception.ErrorGlobal;
import com.example.backend.mapper.actividad.ActividadMapper;
import com.example.backend.repository.actividades.ActividadSocketRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ActividadesSocketService {

        private final ActividadSocketRepository actividadSocketRepository;
        private final ActividadMapper actividadMapper;
        private final ActividadRealTimeService actividadRealTimeService;

        public ActividadSocketDTO registerActovodad(ActividadSocketRequest request) {
                Actividades actividad = this.actividadSocketRepository.save(actividadMapper.toCreateSocket(request));

                ActividadEvento actividadEvento = new ActividadEvento(UUID.randomUUID(),
                                "7c2b1e2a-1c50-4a42-9a23-31a05a912a01",
                                TipoEvento.ACTIVIDAD_CREADA, actividad.getIdActividad(),
                                this.actividadMapper.toResponseSocket(actividad), Instant.now());
                this.actividadRealTimeService.publicarEvento(actividadEvento);
                return actividadMapper
                                .toResponseSocket(actividad);

        }

        public ActividadSocketDTO updateActividad(String idActividad, ActividadSocketRequest request) {
                Actividades actividades = this.actividadSocketRepository.findByIdActividad(idActividad).orElseThrow(
                                () -> new ErrorGlobal("id actividad no existente ", 404, false));
                ActividadSocketDTO ActividadSocketDTO = this.actividadMapper
                                .toResponseSocket(this.actividadSocketRepository.save(
                                                this.actividadMapper.toUpdateSocket(request, actividades)));
                ActividadEvento evento = new ActividadEvento(UUID.randomUUID(), "7c2b1e2a-1c50-4a42-9a23-31a05a912a01",
                                TipoEvento.ACTIVIDAD_ACTUALZIADA, idActividad, ActividadSocketDTO,
                                Instant.now());
                this.actividadRealTimeService.publicarEvento(evento);
                return ActividadSocketDTO;
        }

        public Map<String, Object> deleteActividad(String actividad) {
                if (this.actividadSocketRepository.existsByIdActividad(actividad)) {
                        Map<String, Object> respones = new HashMap<>();
                        this.actividadSocketRepository.deleteById(actividad);
                        respones.put("suces", true);
                        respones.put("Message",
                                        "Actovodad eliminada");
                        ActividadEvento evento = new ActividadEvento(UUID.randomUUID(),
                                        "7c2b1e2a-1c50-4a42-9a23-31a05a912a01",
                                        TipoEvento.ACTIVIDAD_ELIMINADA, actividad, null, Instant.now());
                        this.actividadRealTimeService.publicarEvento(evento);
                        return respones;
                } else {
                        throw new ErrorGlobal("no se encuentro ninguna actividad con esa especificacion", 403, false);
                }
        }

}
