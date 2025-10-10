package org.freelance.backend.web.mapper;

import org.freelance.backend.dominio.dto.ModTareaDto;
import org.freelance.backend.dominio.dto.TareaDto;
import org.freelance.backend.persistence.entity.TareaEntity;
import org.mapstruct.InheritInverseConfiguration;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import java.util.List;

@Mapper(componentModel = "spring", uses = {TaskStatusMapper.class})
public interface TareaMapper {

    @Mapping(source = "proyecto.id", target = "projectId")
    @Mapping(source = "proyecto.titulo", target = "projectTitle")
    @Mapping(source = "freelancer.id", target = "freelancerId")
    @Mapping(source = "freelancer.nombre", target = "freelancerName")
    @Mapping(source = "estado", target = "status", qualifiedByName = "taskStatusToString")
    @Mapping(source = "titulo", target = "title")
    @Mapping(source = "descripcion", target = "description")
    @Mapping(source = "horasEstimadas", target = "estimatedHours")
    @Mapping(source = "horasReales", target = "actualHours")
    @Mapping(source = "fechaInicio", target = "startDate")
    @Mapping(source = "fechaFin", target = "endDate")
    TareaDto toDto(TareaEntity entity);

    List<TareaDto> toDto(List<TareaEntity> entities);

    @InheritInverseConfiguration
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "proyecto", ignore = true)
    @Mapping(target = "freelancer", ignore = true)
    @Mapping(target = "itemsFactura", ignore = true) // ← AGREGAR ESTO
    @Mapping(target = "ultimaActualizacionHoras", ignore = true)
    @Mapping(target = "sobrepasoHoras", ignore = true)
    @Mapping(source = "status", target = "estado", qualifiedByName = "stringToTaskStatus")
    @Mapping(source = "title", target = "titulo")
    @Mapping(source = "description", target = "descripcion")
    @Mapping(source = "estimatedHours", target = "horasEstimadas")
    @Mapping(source = "actualHours", target = "horasReales")
    @Mapping(source = "startDate", target = "fechaInicio")
    @Mapping(source = "endDate", target = "fechaFin")
    TareaEntity toEntity(TareaDto dto);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "proyecto", ignore = true)
    @Mapping(target = "freelancer", ignore = true)
    @Mapping(target = "itemsFactura", ignore = true)
    @Mapping(target = "horasReales", ignore = true)
    @Mapping(target = "fechaFin", ignore = true)
    @Mapping(target = "ultimaActualizacionHoras", ignore = true)
    @Mapping(target = "sobrepasoHoras", ignore = true)
    @Mapping(source = "status", target = "estado", qualifiedByName = "stringToTaskStatus")
    @Mapping(source = "title", target = "titulo")
    @Mapping(source = "description", target = "descripcion")
    @Mapping(source = "estimatedHours", target = "horasEstimadas")
    @Mapping(source = "startDate", target = "fechaInicio")
    void updateEntityFromModDto(ModTareaDto dto, @MappingTarget TareaEntity entity);
}