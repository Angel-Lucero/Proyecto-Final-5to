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
    @Mapping(source = "titulo", target = "title")
    @Mapping(source = "descripcion", target = "description")
    @Mapping(source = "fechaInicio", target = "startDate")
    @Mapping(source = "fechaLimite", target = "deadline")
    @Mapping(source = "presupuesto", target = "budget")
    ProyectoDto toDto(ProyectoEntity entity);

    List<ProyectoDto> toDto(List<ProyectoEntity> entities);

    @InheritInverseConfiguration
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "cliente", ignore = true)
    @Mapping(target = "tareas", ignore = true)
    @Mapping(target = "contratos", ignore = true)
    @Mapping(target = "pagos", ignore = true)
    @Mapping(target = "facturas", ignore = true)
    @Mapping(target = "progreso", ignore = true)
    @Mapping(target = "ultimoCalculoProgreso", ignore = true)
    @Mapping(target = "tieneAlertas", ignore = true)
    @Mapping(target = "alertasActivas", ignore = true)
    @Mapping(source = "status", target = "estado", qualifiedByName = "stringToProjectStatus")
    @Mapping(source = "title", target = "titulo")
    @Mapping(source = "description", target = "descripcion")
    @Mapping(source = "startDate", target = "fechaInicio")
    @Mapping(source = "deadline", target = "fechaLimite")
    @Mapping(source = "budget", target = "presupuesto")
    ProyectoEntity toEntity(ProyectoDto dto);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "cliente", ignore = true)
    @Mapping(target = "tareas", ignore = true)
    @Mapping(target = "contratos", ignore = true)
    @Mapping(target = "pagos", ignore = true)
    @Mapping(target = "facturas", ignore = true)
    @Mapping(target = "progreso", ignore = true)
    @Mapping(target = "ultimoCalculoProgreso", ignore = true)
    @Mapping(target = "tieneAlertas", ignore = true)
    @Mapping(target = "alertasActivas", ignore = true)
    @Mapping(source = "status", target = "estado", qualifiedByName = "stringToProjectStatus")
    @Mapping(source = "title", target = "titulo")
    @Mapping(source = "description", target = "descripcion")
    @Mapping(source = "startDate", target = "fechaInicio")
    @Mapping(source = "deadline", target = "fechaLimite")
    @Mapping(source = "budget", target = "presupuesto")
    void updateEntityFromModDto(ModProyectoDto dto, @MappingTarget ProyectoEntity entity);
}