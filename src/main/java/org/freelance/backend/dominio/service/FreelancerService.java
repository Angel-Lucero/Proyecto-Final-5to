package org.freelance.backend.dominio.service;

import org.freelance.backend.dominio.dto.FreelancerDto;
import org.freelance.backend.dominio.dto.ModFreelancerDto;
import org.freelance.backend.dominio.repository.FreelancerRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FreelancerService {
    private final FreelancerRepository freelancerRepository;

    public FreelancerService(FreelancerRepository freelancerRepository) {
        this.freelancerRepository = freelancerRepository;
    }

    public List<FreelancerDto> obtenerTodoFreelancers() {
        return this.freelancerRepository.obtenerTodoFreelancers();
    }

    public FreelancerDto obtenerFreelancersPorCodigo(Long codigo) {
        return this.freelancerRepository.obtenerFreelancersPorCodigo(codigo);
    }

    public FreelancerDto guardarFreelancers(FreelancerDto freelancerDto) {
        return this.freelancerRepository.guardarFreelancers(freelancerDto);
    }

    public FreelancerDto modificarFreelancers(Long codigo, ModFreelancerDto modFreelancerDto) {
        return this.freelancerRepository.modificarFreelancers(codigo, modFreelancerDto);
    }

    public void eliminarFreelancers(Long codigo) {
        this.freelancerRepository.eliminarFreelancers(codigo);
    }
}

