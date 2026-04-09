package com.example.ms_tareas.service;

import com.example.ms_tareas.model.Tarea;
import com.example.ms_tareas.model.dto.TareaRequest;
import com.example.ms_tareas.repository.TareaRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class TareaService {

    private final TareaRepository tareaRepository;

    public TareaService(TareaRepository tareaRepository) {
        this.tareaRepository = tareaRepository;
    }

    // ✅ Crear tarea (sin cambios)
    public Tarea crearTarea(TareaRequest request, String username) {
        Tarea tarea = new Tarea();
        tarea.setTitulo(request.getTitulo());
        tarea.setDescripcion(request.getDescripcion());
        tarea.setEstado(request.getEstado() != null ? request.getEstado() : "PENDIENTE");
        tarea.setUsername(username);
        tarea.setFechaCreacion(LocalDateTime.now());
        tarea.setFechaActualizacion(LocalDateTime.now());

        return tareaRepository.save(tarea);
    }

    // ✅ Listar tareas por usuario (sin cambios)
    public List<Tarea> listarTareasPorUsuario(String username) {
        return tareaRepository.findByUsername(username);
    }

    // ✅ Listar tareas por usuario y estado (sin cambios)
    public List<Tarea> listarTareasPorUsuarioYEstado(String username, String estado) {
        return tareaRepository.findByUsernameAndEstado(username, estado);
    }

    // ✅ NUEVO: Listar tareas ordenadas por fecha (más recientes primero)
    public List<Tarea> listarTareasOrdenadasPorFecha(String username) {
        return tareaRepository.findByUsernameOrderByFechaCreacionDesc(username);
    }

    // ✅ NUEVO: Obtener contador de tareas por estado
    public long contarTareasPorEstado(String username, String estado) {
        return tareaRepository.countByUsernameAndEstado(username, estado);
    }

    // ✅ NUEVO: Eliminar todas las tareas de un usuario
    public void eliminarTareasPorUsuario(String username) {
        tareaRepository.deleteByUsername(username);
    }

    // ✅ Actualizar tarea (sin cambios)
    public Tarea actualizarTarea(Long id, TareaRequest request, String username) {
        Tarea tarea = tareaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Tarea no encontrada"));

        if (!tarea.getUsername().equals(username)) {
            throw new RuntimeException("No tienes permiso para modificar esta tarea");
        }

        tarea.setTitulo(request.getTitulo());
        tarea.setDescripcion(request.getDescripcion());
        tarea.setEstado(request.getEstado());
        tarea.setFechaActualizacion(LocalDateTime.now());

        return tareaRepository.save(tarea);
    }

    // ✅ Eliminar tarea (sin cambios)
    public void eliminarTarea(Long id, String username) {
        Tarea tarea = tareaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Tarea no encontrada"));

        if (!tarea.getUsername().equals(username)) {
            throw new RuntimeException("No tienes permiso para eliminar esta tarea");
        }

        tareaRepository.deleteById(id);
    }

    // ✅ Obtener tarea por ID (sin cambios)
    public Tarea obtenerTareaPorId(Long id, String username) {
        Tarea tarea = tareaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Tarea no encontrada"));

        if (!tarea.getUsername().equals(username)) {
            throw new RuntimeException("No tienes permiso para ver esta tarea");
        }

        return tarea;
    }
}