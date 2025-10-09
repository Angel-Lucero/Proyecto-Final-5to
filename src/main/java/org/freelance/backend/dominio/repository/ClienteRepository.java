package org.freelance.backend.dominio.repository;

import org.freelance.backend.dominio.dto.ClienteDto;
import org.freelance.backend.dominio.dto.ModClienteDto;

import java.util.List;

public interface ClienteRepository {
    List<ClienteDto> obtenerTodoClientes();
    ClienteDto obtenerClientePorCodigo(Long codigo);
    ClienteDto guardarCliente(ClienteDto clienteDto);
    ClienteDto modificarCliente(Long codigo, ModClienteDto clienteDto);
    void eliminarCliente(Long codigo);
}