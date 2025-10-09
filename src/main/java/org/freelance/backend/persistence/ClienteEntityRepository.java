package org.freelance.backend.persistence;

import org.freelance.backend.dominio.dto.ClienteDto;
import org.freelance.backend.dominio.dto.ModClienteDto;
import org.freelance.backend.dominio.exception.ClienteNoExisteException;
import org.freelance.backend.dominio.exception.ClienteYaExisteException;
import org.freelance.backend.dominio.repository.ClienteRepository;
import org.freelance.backend.persistence.crud.CrudClienteEntity;
import org.freelance.backend.persistence.entity.ClienteEntity;
import org.freelance.backend.web.mapper.ClienteMapper;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class ClienteEntityRepository implements ClienteRepository {

    private final CrudClienteEntity crudCliente;
    private final ClienteMapper clienteMapper;

    public ClienteEntityRepository(CrudClienteEntity crudCliente, ClienteMapper clienteMapper) {
        this.crudCliente = crudCliente;
        this.clienteMapper = clienteMapper;
    }

    @Override
    public List<ClienteDto> obtenerTodoClientes() {
        return this.clienteMapper.toDto((List<ClienteEntity>) this.crudCliente.findAll());
    }

    @Override
    public ClienteDto obtenerClientePorCodigo(Long codigo) {
        ClienteEntity clienteEntity = this.crudCliente.findById(codigo)
                .orElseThrow(() -> new ClienteNoExisteException(codigo.toString()));
        return this.clienteMapper.toDto(clienteEntity);
    }

    @Override
    public ClienteDto guardarCliente(ClienteDto clienteDto) {
        if (this.crudCliente.findByEmail(clienteDto.email()).isPresent()) {
            throw new ClienteYaExisteException(clienteDto.email());
        }
        ClienteEntity clienteEntity = this.clienteMapper.toEntity(clienteDto);
        this.crudCliente.save(clienteEntity);
        return this.clienteMapper.toDto(clienteEntity);
    }

    @Override
    public ClienteDto modificarCliente(Long codigo, ModClienteDto modClienteDto) {
        ClienteEntity clienteEntity = this.crudCliente.findById(codigo)
                .orElseThrow(() -> new ClienteNoExisteException(codigo.toString()));

        this.clienteMapper.updateEntityFromModDto(modClienteDto, clienteEntity);
        this.crudCliente.save(clienteEntity);
        return this.clienteMapper.toDto(clienteEntity);
    }

    @Override
    public void eliminarCliente(Long codigo) {
        ClienteEntity clienteEntity = this.crudCliente.findById(codigo)
                .orElseThrow(() -> new ClienteNoExisteException(codigo.toString()));
        this.crudCliente.deleteById(clienteEntity.getId());
    }
}

