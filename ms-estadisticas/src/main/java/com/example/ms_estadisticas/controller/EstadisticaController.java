package com.example.ms_estadisticas.controller;

import com.example.ms_estadisticas.model.Estadisticas;
import com.example.ms_estadisticas.model.TareaDTO;
import com.example.ms_estadisticas.service.EstadisticaService;
import com.example.ms_estadisticas.service.TareaConsultaService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/estadisticas")
public class EstadisticaController {

    private final EstadisticaService estadisticaService;
    private final TareaConsultaService tareaConsultaService;


    public EstadisticaController(EstadisticaService estadisticaService,
                                 TareaConsultaService tareaConsultaService) {
        this.estadisticaService = estadisticaService;
        this.tareaConsultaService = tareaConsultaService;
    }

    private String getCurrentUsername() {
        return SecurityContextHolder.getContext().getAuthentication().getName();
    }

    @GetMapping
    public ResponseEntity<Estadisticas> obtenerMisEstadisticas() {
        String username = getCurrentUsername();
        Estadisticas estadisticas = estadisticaService.obtenerEstadisticas(username);
        return ResponseEntity.ok(estadisticas);
    }

    @PostMapping("/actualizar")
    public ResponseEntity<Estadisticas> actualizarEstadisticas(
            @RequestParam int total,
            @RequestParam int completadas,
            @RequestParam int pendientes,
            @RequestParam int progreso) {
        String username = getCurrentUsername();
        Estadisticas estadisticas = estadisticaService.actualizarEstadisticas(username, total, completadas, pendientes, progreso);
        return ResponseEntity.ok(estadisticas);
    }

    @GetMapping("/mis-tareas")
    public ResponseEntity<List<TareaDTO>> obtenerMisTareas(
            @RequestHeader("Authorization") String token) {
        String username = getCurrentUsername();
        List<TareaDTO> tareas = tareaConsultaService.obtenerTareasDeUsuario(username, token);
        return ResponseEntity.ok(tareas);
    }
}