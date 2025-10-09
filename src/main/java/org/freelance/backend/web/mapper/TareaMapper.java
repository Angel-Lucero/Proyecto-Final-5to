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
    TareaDto toDto(TareaEntity entity);

    List<TareaDto> toDto(List<TareaEntity> entities);

    @InheritInverseConfiguration
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "proyecto", ignore = true)
    @Mapping(target = "freelancer", ignore = true)
    @Mapping(source = "status", target = "estado", qualifiedByName = "stringToTaskStatus")
    TareaEntity toEntity(TareaDto dto);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "proyecto", ignore = true)
    @Mapping(target = "freelancer", ignore = true)
    @Mapping(source = "status", target = "estado", qualifiedByName = "stringToTaskStatus")
    void updateEntityFromModDto(ModTareaDto dto, @MappingTarget TareaEntity entity);
}