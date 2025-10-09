package org.freelance.backend.web.mapper;


import org.freelance.backend.dominio.dto.FacturaDto;
import org.freelance.backend.dominio.dto.ModFacturaDto;
import org.freelance.backend.persistence.entity.FacturaEntity;
import org.mapstruct.InheritInverseConfiguration;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import java.util.List;

@Mapper(componentModel = "spring", uses = {InvoiceStatusMapper.class})
public interface FacturaMapper {

    @Mapping(source = "proyecto.id", target = "projectId")
    @Mapping(source = "proyecto.titulo", target = "projectTitle")
    @Mapping(source = "cliente.id", target = "clientId")
    @Mapping(source = "cliente.nombre", target = "clientName")
    @Mapping(source = "estado", target = "status", qualifiedByName = "invoiceStatusToString")
    FacturaDto toDto(FacturaEntity entity);

    List<FacturaDto> toDto(List<FacturaEntity> entities);

    @InheritInverseConfiguration
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "proyecto", ignore = true)
    @Mapping(target = "cliente", ignore = true)
    @Mapping(target = "pagos", ignore = true)
    @Mapping(target = "items", ignore = true)
    @Mapping(source = "status", target = "estado", qualifiedByName = "stringToInvoiceStatus")
    FacturaEntity toEntity(FacturaDto dto);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "proyecto", ignore = true)
    @Mapping(target = "cliente", ignore = true)
    @Mapping(target = "pagos", ignore = true)
    @Mapping(target = "items", ignore = true)
    @Mapping(source = "status", target = "estado", qualifiedByName = "stringToInvoiceStatus")
    void updateEntityFromModDto(ModFacturaDto dto, @MappingTarget FacturaEntity entity);
}