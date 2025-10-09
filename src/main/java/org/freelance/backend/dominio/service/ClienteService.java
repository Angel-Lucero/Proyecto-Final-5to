package org.freelance.backend.dominio.service;

import org.freelance.backend.dominio.dto.ClienteDto;
import org.freelance.backend.dominio.dto.ModClienteDto;
import org.freelance.backend.dominio.repository.ClienteRepository;

import java.util.List;

public class ClienteService {
    private final ClienteRepository clienteRepository;

    public ClienteService(ClienteRepository clienteRepository) {
        this.clienteRepository = clienteRepository;
    }

    public List<ClienteDto> obtenerTodoClientes() {
        return this.clienteRepository.obtenerTodoClientes();
    }

    public ClienteDto obtenerClientePorCodigo(Long codigo) {
        return this.clienteRepository.obtenerClientePorCodigo(codigo);
    }

    public ClienteDto guardarCliente(ClienteDto clienteDto) {
        return this.clienteRepository.guardarCliente(clienteDto);
    }

    public ClienteDto modificarCliente(Long codigo, ModClienteDto modClienteDto) {
        return this.clienteRepository.modificarCliente(codigo, modClienteDto);
    }

    public void eliminarCliente(Long codigo) {
        this.clienteRepository.eliminarCliente(codigo);
    }
}
