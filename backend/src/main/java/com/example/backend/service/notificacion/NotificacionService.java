package com.example.backend.service.notificacion;


import java.util.Map;
import java.util.UUID;

import org.springframework.context.ApplicationEventPublisher;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.backend.dtos.notificacion.MarcarLeidoAllDTO;
import com.example.backend.dtos.notificacion.NotificacionEventoEliminar;
import com.example.backend.dtos.notificacion.NotificacionRequestDTO;
import com.example.backend.dtos.notificacion.NotificacionResponseDTO;
import com.example.backend.dtos.websockets.NotificacionEventoCreate;
import com.example.backend.entity.Notificacion;
import com.example.backend.entity.Usuario;
import com.example.backend.exception.ErrorGlobal;
import com.example.backend.mapper.notificacion.NotificacionMapper;
import com.example.backend.repository.auth.AuthRepository;
import com.example.backend.repository.notificacion.NotificacionRepository;
import com.example.backend.service.auth.CurrentUserService;


import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class NotificacionService {

    private final NotificacionRepository notificacionRepository;
    private final CurrentUserService currentUserService;
    private final NotificacionMapper notificacionMapper;
    private final ApplicationEventPublisher applicationEventPublisher;
    private final AuthRepository authRepository;

    public Page<NotificacionResponseDTO> getAll(Pageable page) {
        if (this.notificacionRepository.countByUsuario_idUsuario(this.currentUserService.getCurrentUserId()) < 0) {
            throw new ErrorGlobal("no existe ningund recordatorio", 404, false);
        }
        return this.notificacionRepository.findByUsuario_idUsuario(this.currentUserService.getCurrentUserId(), page)
                .map((n) -> this.notificacionMapper.toResponse(n));

    }

    public Page<NotificacionResponseDTO> obtenerNotificacionesNoLeidos(Pageable page) {
        if (this.notificacionRepository.countByUsuario_idUsuario(this.currentUserService.getCurrentUserId()) < 0) {
            throw new ErrorGlobal("no existe ninguna notificacion leida", 40, false);
        }
        return this.notificacionRepository
                .findByLeidaAndUsuario_idUsuarioIs(false, this.currentUserService.getCurrentUserId(), page)
                .map((n) -> this.notificacionMapper.toResponse(n));
    }

    public Map<String, Object> contarCantidadLeidos() {

        int res = this.notificacionRepository.countByLeidaAndUsuario_idUsuario(true,
                this.currentUserService.getCurrentUserId());
        if (res < 0) {
            throw new ErrorGlobal("ninguna notificacion leida", res, false);
        } else {
            return Map.of("succes", true, "cantidad leidos", res);
        }

    }

    @Transactional
    public Map<String, Object> marcarLeido(UUID id) {
        Notificacion notificacion = this.notificacionRepository
                .findByIdAndUsuario_idUsuario(id, this.currentUserService.getCurrentUserId())
                .orElseThrow(() -> new ErrorGlobal("ERROR NO EXISTE USUARIO", 404, false));
        if (Boolean.TRUE.equals(notificacion.isLeida())) {
            throw new ErrorGlobal("notificacion  ya mancado como leido", 404, false);
        }
        
        notificacion.marcarComoLeido();

        this.applicationEventPublisher.publishEvent(
                new NotificacionEventoCreate(this.currentUserService.getCurrentUserId(),
                        this.notificacionMapper.toResponse(notificacion)));
        return Map.of("succes", true, "message", "notificacion marcado como leido");
    }

    @Transactional
    public NotificacionResponseDTO createNotificacion(NotificacionRequestDTO requestDTO) {
        Notificacion notificacion = this.notificacionMapper.toSave(requestDTO);
        Usuario usuario = this.authRepository.findById(this.currentUserService.getCurrentUserId()).orElseThrow(
                () -> new ErrorGlobal("usuario no encontrado", 404, false));
        notificacion.setUsuario(usuario);

        NotificacionResponseDTO responseDTO = this.notificacionMapper
                .toResponse(this.notificacionRepository.save(notificacion));

        System.out.println("========== ANTES DE PUBLICAR EVENTO ==========");
        this.applicationEventPublisher.publishEvent(
                new NotificacionEventoCreate(this.currentUserService.getCurrentUserId(), responseDTO));
        System.out.println("========== EVENTO PUBLICADO ==========");
        return responseDTO;
    }

    @Transactional(readOnly = true)
    public  Map<String,Object> countByNoLeidos(){
        int res = this.notificacionRepository.countByLeidaFalseAndUsuario_idUsuario(this.currentUserService.getCurrentUserId());
        if (res > 0 ) {
            return  Map.of(
                "sucses", true, "no leidos", res);
        }else{
            throw new ErrorGlobal("no existe ningun nuevo mensaje ", 404,false);
        }
    }

    @Transactional 

    public Map<String,Object> marcarTodosLeido(){
        int cantidadModificados = this.notificacionRepository.marcarLedioAll(this.currentUserService.getCurrentUserId());
        if (cantidadModificados >0 && cantidadModificados!=0) {
            this.applicationEventPublisher.publishEvent(
                new MarcarLeidoAllDTO(this.currentUserService.getCurrentUserId())
            );
            return Map.of("succes", true, "cantidad afectados", cantidadModificados);
        }else{
            throw new ErrorGlobal("no existe ninguna notificacion nueva sin leer ", 404, false);
        }
    }

    @Transactional
    public Map<String , Object> eliminarNotificacion(UUID idNotificacion){
        Notificacion notificacion = this.notificacionRepository.findByIdAndUsuario_idUsuario(idNotificacion, this.currentUserService.getCurrentUserId())
                                        .orElseThrow(()-> new ErrorGlobal("error notificacion no encotrada", 404, false));
                                        this.notificacionRepository.delete(notificacion);
                                        this.applicationEventPublisher.publishEvent(
                                            new NotificacionEventoEliminar(this.currentUserService.getCurrentUserId(), idNotificacion)
                                        );
        return  Map.of("succes", true, "message", "notificacion eliminada");
    }

}
