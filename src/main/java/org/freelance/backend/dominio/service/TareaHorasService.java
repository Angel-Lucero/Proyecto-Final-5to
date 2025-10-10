package org.freelance.backend.dominio.service;

import lombok.RequiredArgsConstructor;
import org.freelance.backend.dominio.dto.TareaDto;
import org.freelance.backend.dominio.repository.TareaRepository;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class TareaHorasService {

    private final TareaRepository tareaRepository;

    public TareaDto registrarHoras(Long tareaId, Integer horasTrabajadas) {
        return tareaRepository.registrarHoras(tareaId, horasTrabajadas);
    }
}