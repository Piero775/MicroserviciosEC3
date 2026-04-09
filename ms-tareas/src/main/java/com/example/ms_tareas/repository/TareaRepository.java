package com.example.ms_tareas.repository;

import com.example.ms_tareas.model.Tarea;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface TareaRepository extends JpaRepository<Tarea, Long> {

    // Buscar tareas por username
    List<Tarea> findByUsername(String username);

    // Buscar tareas por username y estado
    List<Tarea> findByUsernameAndEstado(String username, String estado);
    List<Tarea> findByEstado(String estado);

    // Tareas por username ordenadas por fecha
    List<Tarea> findByUsernameOrderByFechaCreacionDesc(String username);

    // Contar tareas por username y estado
    long countByUsernameAndEstado(String username, String estado);

    // Eliminar tareas por username
    void deleteByUsername(String username);
}