package org.freelance.backend.dominio.service;

import jakarta.transaction.Transactional;
import org.freelance.backend.dominio.dto.ClienteDto;
import org.freelance.backend.dominio.dto.ModClienteDto;
import org.freelance.backend.dominio.repository.ClienteRepository;
import org.freelance.backend.persistence.crud.CrudClienteEntity;
import org.freelance.backend.persistence.entity.ClienteEntity;
import org.freelance.backend.web.mapper.ClienteMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Transactional
public class ClienteService {

    private final CrudClienteEntity crudClienteEntity;
    private final ClienteMapper clienteMapper;

    public ClienteService(CrudClienteEntity crudClienteEntity, ClienteMapper clienteMapper) {
        this.crudClienteEntity = crudClienteEntity;
        this.clienteMapper = clienteMapper;
    }

    public List<ClienteDto> obtenerTodoClientes() {
        List<ClienteEntity> clientes = (List<ClienteEntity>) crudClienteEntity.findAll();
        return clienteMapper.toDto(clientes);
    }

    public ClienteDto obtenerClientePorCodigo(Long codigo) {
        ClienteEntity cliente = crudClienteEntity.findById(codigo)
                .orElseThrow(() -> new RuntimeException("Cliente no encontrado con código: " + codigo));
        return clienteMapper.toDto(cliente);
    }

    public ClienteDto guardarCliente(ClienteDto clienteDto) {
        ClienteEntity cliente = clienteMapper.toEntity(clienteDto);
        ClienteEntity clienteGuardado = crudClienteEntity.save(cliente);
        return clienteMapper.toDto(clienteGuardado);
    }

    public ClienteDto modificarCliente(Long codigo, ModClienteDto modClienteDto) {
        ClienteEntity clienteExistente = crudClienteEntity.findById(codigo)
                .orElseThrow(() -> new RuntimeException("Cliente no encontrado"));

        clienteMapper.updateEntityFromModDto(modClienteDto, clienteExistente);
        ClienteEntity clienteActualizado = crudClienteEntity.save(clienteExistente);
        return clienteMapper.toDto(clienteActualizado);
    }

    public void eliminarCliente(Long codigo) {
        if (!crudClienteEntity.existsById(codigo)) {
            throw new RuntimeException("Cliente no encontrado");
        }
        crudClienteEntity.deleteById(codigo);
    }
}
