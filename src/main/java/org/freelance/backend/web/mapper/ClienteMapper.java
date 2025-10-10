package org.freelance.backend.web.mapper;


import org.freelance.backend.dominio.dto.ClienteDto;
import org.freelance.backend.dominio.dto.ModClienteDto;
import org.freelance.backend.persistence.entity.ClienteEntity;
import org.mapstruct.InheritInverseConfiguration;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import java.util.List;
@Mapper(componentModel = "spring")
public interface ClienteMapper {

    @Mapping(source = "nombre", target = "name")
    @Mapping(source = "telefono", target = "phone")
    @Mapping(source = "empresa", target = "company")
    @Mapping(source = "direccion", target = "address")
    ClienteDto toDto(ClienteEntity entity);

    List<ClienteDto> toDto(List<ClienteEntity> entities);

    @InheritInverseConfiguration
    @Mapping(source = "name", target = "nombre")
    @Mapping(source = "phone", target = "telefono")
    @Mapping(source = "company", target = "empresa")
    @Mapping(source = "address", target = "direccion")
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "proyectos", ignore = true)
    @Mapping(target = "pagos", ignore = true)
    @Mapping(target = "facturas", ignore = true)
    ClienteEntity toEntity(ClienteDto dto);

    @Mapping(source = "name", target = "nombre")
    @Mapping(source = "phone", target = "telefono")
    @Mapping(source = "company", target = "empresa")
    @Mapping(source = "address", target = "direccion")
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "proyectos", ignore = true)
    @Mapping(target = "pagos", ignore = true)
    @Mapping(target = "facturas", ignore = true)
    void updateEntityFromModDto(ModClienteDto dto, @MappingTarget ClienteEntity entity);
}