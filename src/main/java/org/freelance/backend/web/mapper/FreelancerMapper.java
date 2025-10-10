package org.freelance.backend.web.mapper;


import org.freelance.backend.dominio.dto.FreelancerDto;
import org.freelance.backend.dominio.dto.ModFreelancerDto;
import org.freelance.backend.persistence.entity.FreelancerEntity;
import org.mapstruct.InheritInverseConfiguration;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import java.util.List;

@Mapper(componentModel = "spring")
public interface FreelancerMapper {

    @Mapping(source = "nombre", target = "name")
    @Mapping(source = "email", target = "email")
    @Mapping(source = "telefono", target = "phone")
    @Mapping(source = "habilidades", target = "skills")
    @Mapping(source = "tarifaPorHora", target = "hourlyRate")
    FreelancerDto toDto(FreelancerEntity entity);

    List<FreelancerDto> toDto(List<FreelancerEntity> entities);

    @InheritInverseConfiguration
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "contratos", ignore = true)
    @Mapping(target = "tareas", ignore = true)
    @Mapping(source = "name", target = "nombre")
    @Mapping(source = "email", target = "email")
    @Mapping(source = "phone", target = "telefono")
    @Mapping(source = "skills", target = "habilidades")
    @Mapping(source = "hourlyRate", target = "tarifaPorHora")
    FreelancerEntity toEntity(FreelancerDto dto);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "contratos", ignore = true)
    @Mapping(target = "tareas", ignore = true)
    @Mapping(source = "name", target = "nombre")
    @Mapping(source = "email", target = "email")
    @Mapping(source = "phone", target = "telefono")
    @Mapping(source = "skills", target = "habilidades")
    @Mapping(source = "hourlyRate", target = "tarifaPorHora")
    void updateEntityFromModDto(ModFreelancerDto dto, @MappingTarget FreelancerEntity entity);
}