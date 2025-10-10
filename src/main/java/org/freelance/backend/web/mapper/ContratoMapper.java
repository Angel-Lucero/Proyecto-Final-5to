package org.freelance.backend.web.mapper;

import org.freelance.backend.dominio.dto.ContratoDto;
import org.freelance.backend.dominio.dto.ModContratoDto;
import org.freelance.backend.persistence.entity.ContratoEntity;
import org.mapstruct.InheritInverseConfiguration;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ContratoMapper {

    @Mapping(source = "numeroContrato", target = "contractNumber")
    @Mapping(source = "terminos", target = "terms")
    @Mapping(source = "tipo", target = "type")
    @Mapping(source = "estado", target = "status")
    @Mapping(source = "montoAcordado", target = "agreedAmount")
    @Mapping(source = "fechaFirma", target = "signedDate")
    @Mapping(source = "fechaFin", target = "endDate")
    @Mapping(source = "proyecto.id", target = "projectId")
    @Mapping(source = "proyecto.titulo", target = "projectTitle")
    @Mapping(source = "freelancer.id", target = "freelancerId")
    @Mapping(source = "freelancer.nombre", target = "freelancerName")
    ContratoDto toDto(ContratoEntity entity);

    List<ContratoDto> toDto(List<ContratoEntity> entities);

    @InheritInverseConfiguration
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "proyecto", ignore = true)
    @Mapping(target = "freelancer", ignore = true)
    ContratoEntity toEntity(ContratoDto dto);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "proyecto", ignore = true)
    @Mapping(target = "freelancer", ignore = true)
    @Mapping(target = "fechaFin", ignore = true)
    @Mapping(source = "contractNumber", target = "numeroContrato")
    @Mapping(source = "terms", target = "terminos")
    @Mapping(source = "type", target = "tipo")
    @Mapping(source = "agreedAmount", target = "montoAcordado")
    @Mapping(source = "signedDate", target = "fechaFirma")
    @Mapping(source = "status", target = "estado")
    void updateEntityFromModDto(ModContratoDto dto, @MappingTarget ContratoEntity entity);
}