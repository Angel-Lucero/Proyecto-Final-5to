package org.freelance.backend.web.mapper;


import org.freelance.backend.dominio.dto.ModProyectoDto;
import org.freelance.backend.dominio.dto.ProyectoDto;
import org.freelance.backend.persistence.entity.ProyectoEntity;
import org.mapstruct.InheritInverseConfiguration;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import java.util.List;

@Mapper(componentModel = "spring", uses = {ProjectStatusMapper.class})
public interface ProyectoMapper {

    @Mapping(source = "cliente.id", target = "clientId")
    @Mapping(source = "cliente.nombre", target = "clientName")
    @Mapping(source = "estado", target = "status", qualifiedByName = "projectStatusToString")
    ProyectoDto toDto(ProyectoEntity entity);

    List<ProyectoDto> toDto(List<ProyectoEntity> entities);

    @InheritInverseConfiguration
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "cliente", ignore = true)
    @Mapping(target = "tareas", ignore = true)
    @Mapping(target = "contratos", ignore = true)
    @Mapping(target = "pagos", ignore = true)
    @Mapping(target = "facturas", ignore = true)
    @Mapping(source = "status", target = "estado", qualifiedByName = "stringToProjectStatus")
    ProyectoEntity toEntity(ProyectoDto dto);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "cliente", ignore = true)
    @Mapping(target = "tareas", ignore = true)
    @Mapping(target = "contratos", ignore = true)
    @Mapping(target = "pagos", ignore = true)
    @Mapping(target = "facturas", ignore = true)
    @Mapping(source = "status", target = "estado", qualifiedByName = "stringToProjectStatus")
    void updateEntityFromModDto(ModProyectoDto dto, @MappingTarget ProyectoEntity entity);
}