package com.example.backend.mapper.actividad;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import com.example.backend.dtos.actividades.EspacioCompartidoRequestDTO;
import com.example.backend.dtos.actividades.EspacioCompartidoResponseDTO;
import com.example.backend.entity.EspacioCompartido;

@Mapper(componentModel = "spring", nullValuePropertyMappingStrategy = org.mapstruct.NullValuePropertyMappingStrategy.IGNORE)
public interface EspacioCompartidoMapper {
    @Mapping(target = "idEspacioCompartido", source = "idEspacioCompartido")
    @Mapping(target = "nombre", source = "nombre")
    @Mapping(target = "createAt", source = "createAt")
    @Mapping(target = "updateAt", source = "updateAt")
    EspacioCompartidoResponseDTO toResponse(EspacioCompartido entity);

    @Mapping(target = "idEspacioCompartido", ignore = true)
    @Mapping(target = "nombre", source = "nombre")
    @Mapping(target = "createAt", ignore = true)
    @Mapping(target = "updateAt", ignore = true)
    EspacioCompartido toSave(EspacioCompartidoRequestDTO requestDTO);

    @Mapping(target = "idEspacioCompartido", ignore = true)
    @Mapping(target = "nombre", source = "nombre")
    @Mapping(target = "createAt", ignore = true)
    @Mapping(target = "updateAt", ignore = true)

    EspacioCompartido toUpdate(EspacioCompartidoRequestDTO requestDTO, @MappingTarget EspacioCompartido entity);
}
