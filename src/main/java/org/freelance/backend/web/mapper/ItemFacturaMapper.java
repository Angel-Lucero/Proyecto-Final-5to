package org.freelance.backend.web.mapper;

import org.freelance.backend.dominio.dto.ItemFacturaDto;
import org.freelance.backend.dominio.dto.ModItemFacturaDto;
import org.freelance.backend.persistence.entity.ItemFacturaEntity;
import org.mapstruct.InheritInverseConfiguration;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ItemFacturaMapper {

    @Mapping(source = "descripcion", target = "description")
    @Mapping(source = "cantidad", target = "quantity")
    @Mapping(source = "precioUnitario", target = "unitPrice")
    @Mapping(source = "precioTotal", target = "totalPrice")
    @Mapping(source = "factura.id", target = "invoiceId")
    @Mapping(source = "tarea.id", target = "taskId")
    @Mapping(source = "tarea.titulo", target = "taskTitle")
    ItemFacturaDto toDto(ItemFacturaEntity entity);

    List<ItemFacturaDto> toDto(List<ItemFacturaEntity> entities);

    @InheritInverseConfiguration
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "factura", ignore = true)
    @Mapping(target = "tarea", ignore = true)
    ItemFacturaEntity toEntity(ItemFacturaDto dto);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "factura", ignore = true)
    @Mapping(target = "tarea", ignore = true)
    @Mapping(target = "precioTotal", ignore = true) // Se calcula en el servicio
    @Mapping(source = "description", target = "descripcion")
    @Mapping(source = "quantity", target = "cantidad")
    @Mapping(source = "unitPrice", target = "precioUnitario")
    void updateEntityFromModDto(ModItemFacturaDto dto, @MappingTarget ItemFacturaEntity entity);
}