package org.freelance.backend.dominio.repository;

import org.freelance.backend.dominio.dto.FreelancerDto;
import org.freelance.backend.dominio.dto.ModFreelancerDto;

import java.util.List;

public interface FreelancerRepository {
    List<FreelancerDto> obtenerTodoFreelancers();
    FreelancerDto obtenerFreelancersPorCodigo(Long codigo);
    FreelancerDto guardarFreelancers(FreelancerDto freelancerDto);
    FreelancerDto modificarFreelancers(Long codigo, ModFreelancerDto freelancerDto);
    void eliminarFreelancers(Long codigo);
}