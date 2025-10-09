package org.freelance.backend.web.mapper;

import org.freelance.backend.dominio.dto.ModPagoDto;
import org.freelance.backend.dominio.dto.PagoDto;
import org.freelance.backend.persistence.entity.PagoEntity;
import org.mapstruct.InheritInverseConfiguration;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import java.util.List;

@Mapper(componentModel = "spring", uses = {PaymentStatusMapper.class})
public interface PagoMapper {

    @Mapping(source = "proyecto.id", target = "projectId")
    @Mapping(source = "proyecto.titulo", target = "projectTitle")
    @Mapping(source = "cliente.id", target = "clientId")
    @Mapping(source = "cliente.nombre", target = "clientName")
    @Mapping(source = "factura.id", target = "invoiceId")
    @Mapping(source = "estado", target = "status", qualifiedByName = "paymentStatusToString")
    PagoDto toDto(PagoEntity entity);

    List<PagoDto> toDto(List<PagoEntity> entities);

    @InheritInverseConfiguration
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "proyecto", ignore = true)
    @Mapping(target = "cliente", ignore = true)
    @Mapping(target = "factura", ignore = true)
    @Mapping(source = "status", target = "estado", qualifiedByName = "stringToPaymentStatus")
    PagoEntity toEntity(PagoDto dto);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "proyecto", ignore = true)
    @Mapping(target = "cliente", ignore = true)
    @Mapping(target = "factura", ignore = true)
    @Mapping(source = "status", target = "estado", qualifiedByName = "stringToPaymentStatus")
    void updateEntityFromModDto(ModPagoDto dto, @MappingTarget PagoEntity entity);
}