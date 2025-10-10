package org.freelance.backend.dominio.service;

import jakarta.transaction.Transactional;
import org.freelance.backend.persistence.crud.CrudTareaEntity;
import org.freelance.backend.persistence.entity.TareaEntity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@Transactional
public class TiempoService {

    @Autowired
    private CrudTareaEntity tareaRepository;

    public TareaEntity registrarHorasReales(Long tareaId, Integer horasReales, String notas) {
        TareaEntity tarea = tareaRepository.findById(tareaId)
                .orElseThrow(() -> new RuntimeException("Tarea no encontrada"));

        tarea.setHorasReales(horasReales);
        tarea.setUltimaActualizacionHoras(LocalDateTime.now());
        tarea.setSobrepasoHoras(horasReales > tarea.getHorasEstimadas());

        return tareaRepository.save(tarea);
    }

    public Map<String, Object> obtenerComparativaHoras(Long tareaId) {
        TareaEntity tarea = tareaRepository.findById(tareaId)
                .orElseThrow(() -> new RuntimeException("Tarea no encontrada"));

        Map<String, Object> comparativa = new HashMap<>();
        comparativa.put("id", tarea.getId());
        comparativa.put("titulo", tarea.getTitulo());
        comparativa.put("horasEstimadas", tarea.getHorasEstimadas());
        comparativa.put("horasReales", tarea.getHorasReales());

        int diferencia = tarea.getHorasReales() - tarea.getHorasEstimadas();
        comparativa.put("diferencia", diferencia);

        if (tarea.getHorasEstimadas() > 0) {
            double porcentaje = (double) diferencia / tarea.getHorasEstimadas() * 100;
            comparativa.put("porcentajeSobrepaso", Math.round(porcentaje * 100.0) / 100.0);
        } else {
            comparativa.put("porcentajeSobrepaso", 0);
        }

        comparativa.put("alertaSobrepaso", tarea.getSobrepasoHoras());
        comparativa.put("tieneSobrepaso", tarea.getSobrepasoHoras());

        return comparativa;
    }

    public List<Map<String, Object>> obtenerTareasConSobrepaso() {
        List<TareaEntity> tareas = tareaRepository.findBySobrepasoHoras(true);
        return tareas.stream().map(tarea -> {
            Map<String, Object> map = new HashMap<>();
            map.put("id", tarea.getId());
            map.put("titulo", tarea.getTitulo());
            map.put("horasEstimadas", tarea.getHorasEstimadas());
            map.put("horasReales", tarea.getHorasReales());
            map.put("proyecto", tarea.getProyecto().getTitulo());
            map.put("freelancer", tarea.getFreelancer().getNombre());
            return map;
        }).collect(Collectors.toList());
    }
}