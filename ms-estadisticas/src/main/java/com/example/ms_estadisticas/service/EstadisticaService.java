package com.example.ms_estadisticas.service;

import com.example.ms_estadisticas.model.Estadisticas;
import com.example.ms_estadisticas.repository.EstadisticasRepository;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;

@Service
public class EstadisticaService {

    private final EstadisticasRepository estadisticasRepository;

    public EstadisticaService(EstadisticasRepository estadisticasRepository) {
        this.estadisticasRepository = estadisticasRepository;
    }

    public Estadisticas actualizarEstadisticas(String username, int total, int completadas, int pendientes, int progreso) {
        Estadisticas estadisticas = estadisticasRepository.findByUsername(username)
                .orElse(new Estadisticas());

        estadisticas.setUsername(username);
        estadisticas.setTotalTareas(total);
        estadisticas.setTareasCompletadas(completadas);
        estadisticas.setTareasPendientes(pendientes);
        estadisticas.setTareasProgreso(progreso);
        estadisticas.setFechaActualizacion(LocalDateTime.now());

        return estadisticasRepository.save(estadisticas);
    }

    public Estadisticas obtenerEstadisticas(String username) {
        return estadisticasRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("No hay estadísticas para el usuario: " + username));
    }
}