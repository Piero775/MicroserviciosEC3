package com.example.ms_tareas.controller;

import com.example.ms_tareas.model.Tarea;
import com.example.ms_tareas.model.dto.TareaRequest;
import com.example.ms_tareas.service.TareaService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tareas")
public class TareaController {

    private final TareaService tareaService;

    public TareaController(TareaService tareaService) {
        this.tareaService = tareaService;
    }

    private String getCurrentUsername() {
        return SecurityContextHolder.getContext().getAuthentication().getName();
    }

    @PostMapping
    public ResponseEntity<Tarea> crearTarea(@RequestBody TareaRequest request) {
        String username = getCurrentUsername();
        Tarea tarea = tareaService.crearTarea(request, username);
        return ResponseEntity.ok(tarea);
    }

    @GetMapping
    public ResponseEntity<List<Tarea>> listarMisTareas() {
        String username = getCurrentUsername();
        List<Tarea> tareas = tareaService.listarTareasPorUsuario(username);
        return ResponseEntity.ok(tareas);
    }

    @GetMapping("/estado/{estado}")
    public ResponseEntity<List<Tarea>> listarTareasPorEstado(@PathVariable String estado) {
        String username = getCurrentUsername();
        List<Tarea> tareas = tareaService.listarTareasPorUsuarioYEstado(username, estado);
        return ResponseEntity.ok(tareas);
    }

    @GetMapping("/recientes")
    public ResponseEntity<List<Tarea>> listarTareasRecientes() {
        String username = getCurrentUsername();
        List<Tarea> tareas = tareaService.listarTareasOrdenadasPorFecha(username);
        return ResponseEntity.ok(tareas);
    }

    @GetMapping("/contar/{estado}")
    public ResponseEntity<Long> contarTareasPorEstado(@PathVariable String estado) {
        String username = getCurrentUsername();
        long cantidad = tareaService.contarTareasPorEstado(username, estado);
        return ResponseEntity.ok(cantidad);
    }

    @DeleteMapping("/eliminar-todas")
    public ResponseEntity<String> eliminarTodasMisTareas() {
        String username = getCurrentUsername();
        tareaService.eliminarTareasPorUsuario(username);
        return ResponseEntity.ok("Todas las tareas de " + username + " han sido eliminadas");
    }

    @GetMapping("/{id}")
    public ResponseEntity<Tarea> obtenerTarea(@PathVariable Long id) {
        String username = getCurrentUsername();
        Tarea tarea = tareaService.obtenerTareaPorId(id, username);
        return ResponseEntity.ok(tarea);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Tarea> actualizarTarea(@PathVariable Long id, @RequestBody TareaRequest request) {
        String username = getCurrentUsername();
        Tarea tarea = tareaService.actualizarTarea(id, request, username);
        return ResponseEntity.ok(tarea);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarTarea(@PathVariable Long id) {
        String username = getCurrentUsername();
        tareaService.eliminarTarea(id, username);
        return ResponseEntity.noContent().build();
    }
}