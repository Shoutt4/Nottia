package com.example.backend.mapper.notificacion;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import com.example.backend.dtos.notificacion.NotificacionRequestDTO;
import com.example.backend.dtos.notificacion.NotificacionResponseDTO;
import com.example.backend.entity.Notificacion;

@Mapper(componentModel = "spring", nullValuePropertyMappingStrategy = org.mapstruct.NullValuePropertyMappingStrategy.IGNORE)
public interface NotificacionMapper {

    @Mapping(target = "id", source = "id")
    @Mapping(target = "usuario", source = "usuario.idUsuario")
    @Mapping(target = "titulo", source = "titulo")
    @Mapping(target = "tipo", source = "tipo")
    @Mapping(target = "leida", source = "leida")
    @Mapping(target = "createAt", source = "createAt")
    @Mapping(target = "updateAt", source = "updateAt")
    NotificacionResponseDTO toResponse(Notificacion Entity);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "usuario", ignore = true)
    @Mapping(target = "titulo", source = "titulo")
    @Mapping(target = "tipo", source = "tipo")
    @Mapping(target = "leida", source = "leida")
    @Mapping(target = "createAt", ignore = true)
    @Mapping(target = "updateAt", ignore = true)
    Notificacion toSave(NotificacionRequestDTO dto);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "usuario", ignore = true)
    @Mapping(target = "titulo", source = "titulo")
    @Mapping(target = "tipo", source = "tipo")
    @Mapping(target = "leida", ignore = true)
    @Mapping(target = "createAt", ignore = true)
    @Mapping(target = "updateAt", ignore = true)
    Notificacion toUpdate(NotificacionRequestDTO request, @MappingTarget Notificacion entity);
}
