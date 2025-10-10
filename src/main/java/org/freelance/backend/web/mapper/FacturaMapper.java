package org.freelance.backend.web.mapper;


import org.freelance.backend.dominio.dto.FacturaDto;
import org.freelance.backend.dominio.dto.ModFacturaDto;
import org.freelance.backend.persistence.entity.FacturaEntity;
import org.mapstruct.InheritInverseConfiguration;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import java.util.List;

@Mapper(componentModel = "spring", uses = {ItemFacturaMapper.class})
public interface FacturaMapper {

    @Mapping(source = "numeroFactura", target = "invoiceNumber")
    @Mapping(source = "fechaEmision", target = "issueDate")
    @Mapping(source = "fechaVencimiento", target = "dueDate")
    @Mapping(source = "subtotal", target = "subtotal")
    @Mapping(source = "impuestos", target = "tax")
    @Mapping(source = "total", target = "total")
    @Mapping(source = "notas", target = "notes")
    @Mapping(source = "estado", target = "status")
    @Mapping(source = "tipo", target = "type")
    @Mapping(source = "proyecto.id", target = "projectId")
    @Mapping(source = "proyecto.titulo", target = "projectTitle")
    @Mapping(source = "cliente.id", target = "clientId")
    @Mapping(source = "cliente.nombre", target = "clientName")
    @Mapping(source = "items", target = "items")
    FacturaDto toDto(FacturaEntity entity);

    List<FacturaDto> toDto(List<FacturaEntity> entities);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "proyecto", ignore = true) 
    @Mapping(target = "cliente", ignore = true)
    @Mapping(target = "pagos", ignore = true)
    @Mapping(target = "items", ignore = true)
    @Mapping(source = "invoiceNumber", target = "numeroFactura")
    @Mapping(source = "issueDate", target = "fechaEmision")
    @Mapping(source = "dueDate", target = "fechaVencimiento")
    @Mapping(source = "subtotal", target = "subtotal")
    @Mapping(source = "tax", target = "impuestos")
    @Mapping(source = "total", target = "total")
    @Mapping(source = "notes", target = "notas")
    @Mapping(source = "status", target = "estado")
    @Mapping(source = "type", target = "tipo")
    FacturaEntity toEntity(FacturaDto dto);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "proyecto", ignore = true)
    @Mapping(target = "cliente", ignore = true)
    @Mapping(target = "pagos", ignore = true)
    @Mapping(target = "items", ignore = true)
    @Mapping(target = "total", ignore = true)
    @Mapping(target = "tipo", ignore = true)
    @Mapping(source = "invoiceNumber", target = "numeroFactura")
    @Mapping(source = "issueDate", target = "fechaEmision")
    @Mapping(source = "dueDate", target = "fechaVencimiento")
    @Mapping(source = "subtotal", target = "subtotal")
    @Mapping(source = "tax", target = "impuestos")
    @Mapping(source = "notes", target = "notas")
    @Mapping(source = "status", target = "estado")
    void updateEntityFromModDto(ModFacturaDto dto, @MappingTarget FacturaEntity entity);
}