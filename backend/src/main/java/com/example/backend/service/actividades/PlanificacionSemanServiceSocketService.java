package com.example.backend.service.actividades;

import java.time.Instant;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.example.backend.dtos.actividades.PlanificacionSemanaRequestDTO;
import com.example.backend.dtos.actividades.PlanificacionSemanaResponseDTO;
import com.example.backend.dtos.actividades.PlanificacionSemanaSocketRequest;
import com.example.backend.entity.EspacioCompartido;
import com.example.backend.entity.PlanificacionSemana;
import com.example.backend.entity.Usuario;
import com.example.backend.exception.ErrorGlobal;
import com.example.backend.mapper.actividad.PlanificacionMapper;
import com.example.backend.repository.actividades.EspacioCompartidoRepository;
import com.example.backend.repository.actividades.PlanificacionSemanaRepository;
import com.example.backend.repository.auth.AuthRepository;
import com.example.backend.service.auth.CurrentUserService;

import jakarta.validation.constraints.Null;

import com.example.backend.dtos.actividades.TipoEvento;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PlanificacionSemanServiceSocketService {

        private final PlanificacionSemanaRepository planificacionSemanaRepository;
        private final PlanificacionMapper planificacionMapper;
        private final AuthRepository authRepository;
        private final CurrentUserService currentUserService;
        private final ActividadRealTimeService actividadRealTimeService;
        private final EspacioCompartidoRepository espacioCompartidoRepository;

        public List<PlanificacionSemanaResponseDTO> saveAll(List<PlanificacionSemanaRequestDTO> requestDTO,
                        String idEspacioCompartido) {
                EspacioCompartido espacioCompartido = this.espacioCompartidoRepository.findById(idEspacioCompartido)
                                .orElseThrow(() -> new ErrorGlobal("error no existe el espacio compartido ", 404,
                                                false));

                Usuario usuario = this.authRepository.findById(currentUserService.getCurrentUserId()).orElseThrow(
                                () -> new ErrorGlobal("usuario no encontrado", 404, false));
                List<PlanificacionSemana> planificacionSemanas = requestDTO.stream()
                                .map((r) -> {
                                        PlanificacionSemana planificacionSemana = this.planificacionMapper.toSave(r);
                                        planificacionSemana.setUsuario(usuario);
                                        planificacionSemana.setEspacioCompartido(espacioCompartido);
                                        return planificacionSemana;

                                }).toList();
                List<PlanificacionSemanaResponseDTO> responseList = this.planificacionSemanaRepository
                                .saveAll(planificacionSemanas).stream().map(
                                                (p) -> this.planificacionMapper.toResponse(p))
                                .toList();
                this.actividadRealTimeService.publicarEventoPlanificacionSemana(
                                new PlanificacionSemanaSocketRequest(UUID.randomUUID(),
                                                idEspacioCompartido,
                                                TipoEvento.ACTIVIDAD_CREADA,
                                                responseList, Instant.now()));
                return responseList;

        }

        public PlanificacionSemanaResponseDTO updatePlanificacion(String idPlanificacion,
                        PlanificacionSemanaRequestDTO requestDTO, String idEspacioCompartido) {
                PlanificacionSemana planificacionSemana = this.planificacionSemanaRepository
                                .findByIdPlanificacionSemana(idPlanificacion).orElseThrow(
                                                () -> new ErrorGlobal("error no existe la planificacion ", 404, false));
                planificacionSemana = this.planificacionMapper.toUpdate(requestDTO, planificacionSemana);
                List<PlanificacionSemanaResponseDTO> planificacionSemanaResponseDTOs = List
                                .of(planificacionMapper.toResponse(planificacionSemana));
                this.actividadRealTimeService.publicarEventoPlanificacionSemana(new PlanificacionSemanaSocketRequest(
                                UUID.randomUUID(), idEspacioCompartido,
                                TipoEvento.ACTIVIDAD_ACTUALZIADA,
                                planificacionSemanaResponseDTOs, Instant.now()));
                this.planificacionSemanaRepository.save(planificacionSemana);
                return planificacionMapper.toResponse(planificacionSemana);
        }

        public Map<String, Object> deletePlanificacion(String idPlanificacion, String idEspacioCompartido) {
                if (this.planificacionSemanaRepository.existsById(idPlanificacion)) {
                        this.planificacionSemanaRepository.deleteById(idPlanificacion);
                        this.actividadRealTimeService.publicarEventoPlanificacionSemana(
                                        new PlanificacionSemanaSocketRequest(
                                                        UUID.randomUUID(), idEspacioCompartido,
                                                        TipoEvento.ACTIVIDAD_ELIMINADA, null, Instant.now()));
                        return Map.of("succes", true, "message", "planificacion eliminada correctamente");
                } else {
                        throw new ErrorGlobal("error no existe la planificacion ", 404, false);
                }
        }
}
