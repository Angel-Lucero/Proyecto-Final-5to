package org.freelance.backend.persistence;

import org.freelance.backend.dominio.dto.FreelancerDto;
import org.freelance.backend.dominio.dto.ModFreelancerDto;
import org.freelance.backend.dominio.exception.FreelancerNoExisteException;
import org.freelance.backend.dominio.exception.FreelancerYaExisteException;
import org.freelance.backend.dominio.repository.FreelancerRepository;
import org.freelance.backend.persistence.crud.CrudFreelancerEntity;
import org.freelance.backend.persistence.entity.FreelancerEntity;
import org.freelance.backend.web.mapper.FreelancerMapper;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class FreelancerEntityRepository implements FreelancerRepository {

    private final CrudFreelancerEntity crudFreelancer;
    private final FreelancerMapper freelancerMapper;

    public FreelancerEntityRepository(CrudFreelancerEntity crudFreelancer, FreelancerMapper freelancerMapper) {
        this.crudFreelancer = crudFreelancer;
        this.freelancerMapper = freelancerMapper;
    }

    @Override
    public List<FreelancerDto> obtenerTodoFreelancers() {
        return this.freelancerMapper.toDto((List<FreelancerEntity>) this.crudFreelancer.findAll());
    }

    @Override
    public FreelancerDto obtenerFreelancersPorCodigo(Long codigo) {
        FreelancerEntity freelancerEntity = this.crudFreelancer.findById(codigo)
                .orElseThrow(() -> new FreelancerNoExisteException(codigo.toString()));
        return this.freelancerMapper.toDto(freelancerEntity);
    }

    @Override
    public FreelancerDto guardarFreelancers(FreelancerDto freelancerDto) {
        if (this.crudFreelancer.findByEmail(freelancerDto.email()).isPresent()) {
            throw new FreelancerYaExisteException(freelancerDto.email());
        }
        FreelancerEntity freelancerEntity = this.freelancerMapper.toEntity(freelancerDto);
        this.crudFreelancer.save(freelancerEntity);
        return this.freelancerMapper.toDto(freelancerEntity);
    }

    @Override
    public FreelancerDto modificarFreelancers(Long codigo, ModFreelancerDto modFreelancerDto) {
        FreelancerEntity freelancerEntity = this.crudFreelancer.findById(codigo)
                .orElseThrow(() -> new FreelancerNoExisteException(codigo.toString()));

        this.freelancerMapper.updateEntityFromModDto(modFreelancerDto, freelancerEntity);
        this.crudFreelancer.save(freelancerEntity);
        return this.freelancerMapper.toDto(freelancerEntity);
    }

    @Override
    public void eliminarFreelancers(Long codigo) {
        FreelancerEntity freelancerEntity = this.crudFreelancer.findById(codigo)
                .orElseThrow(() -> new FreelancerNoExisteException(codigo.toString()));
        this.crudFreelancer.deleteById(freelancerEntity.getId());
    }
}
