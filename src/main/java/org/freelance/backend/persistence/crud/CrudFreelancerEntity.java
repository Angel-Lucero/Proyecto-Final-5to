package org.freelance.backend.persistence.crud;

import org.freelance.backend.persistence.entity.FreelancerEntity;
import org.springframework.data.repository.CrudRepository;

import java.util.Optional;

public interface CrudFreelancerEntity extends CrudRepository<FreelancerEntity, Long> {
    Optional<FreelancerEntity> findByEmail(String email);
}